package net.stepan.behindyou;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

import net.stepan.behindyou.entity.ModEntityTypes;
import net.stepan.behindyou.entity.ShadowEntity;
import net.stepan.behindyou.item.ModItems;
import net.stepan.behindyou.network.ScreamerPayload;
import net.stepan.behindyou.network.SummonBehindPayload;

public final class HorrorController {
    private static final int BUILD_THRESHOLD = 24;
    private static final long BUILD_COOLDOWN_TICKS = 12_000L;
    private static final long WINDOW_CHECK_INTERVAL = 600L;
    private static final String STAFF_REWARD_TAG = "behindyou_staff_awarded";
    private static final Map<UUID, Set<Long>> BUILD_PLACEMENTS = new HashMap<>();
    private static final Map<UUID, Long> LAST_BUILD_SCARE = new HashMap<>();
    private static final Map<UUID, Boolean> WAS_SLEEPING = new HashMap<>();
    private static final Map<UUID, Long> NEXT_WINDOW_CHECK = new HashMap<>();

    private HorrorController() {}

    public static void initialize() {
        UseBlockCallback.EVENT.register((player, world, hand, hit) -> {
            if (!(world instanceof ServerLevel level) || !(player instanceof ServerPlayer serverPlayer)) {
                return InteractionResult.PASS;
            }
            if (serverPlayer.isCreative() || serverPlayer.isSpectator()
                    || !(serverPlayer.getItemInHand(hand).getItem() instanceof BlockItem)) {
                return InteractionResult.PASS;
            }

            long now = level.getGameTime();
            if (now < LAST_BUILD_SCARE.getOrDefault(serverPlayer.getUUID(), 0L)) {
                return InteractionResult.PASS;
            }

            BlockPos placed = hit.getBlockPos().relative(hit.getDirection());
            if (!level.getBlockState(placed).canBeReplaced()
                    || serverPlayer.blockPosition().distManhattan(placed) > 12) {
                return InteractionResult.PASS;
            }

            Set<Long> positions = BUILD_PLACEMENTS.computeIfAbsent(serverPlayer.getUUID(), ignored -> new HashSet<>());
            positions.add(placed.asLong());
            if (positions.size() >= BUILD_THRESHOLD && looksLikeHouse(positions)
                    && !hasActiveShadow(level, serverPlayer)) {
                BUILD_PLACEMENTS.remove(serverPlayer.getUUID());
                LAST_BUILD_SCARE.put(serverPlayer.getUUID(), now + BUILD_COOLDOWN_TICKS);
                spawnBehind(level, serverPlayer, ShadowEntity.Mode.FOLLOW);
            }
            return InteractionResult.PASS;
        });

        ServerPlayNetworking.registerGlobalReceiver(SummonBehindPayload.TYPE, (payload, context) -> {
            ServerPlayer user = context.player();
            if (!(user.level() instanceof ServerLevel level)) return;
            if (!user.getMainHandItem().is(ModItems.SUMMONING_STAFF)) return;
            if (!(level.getEntity(payload.targetEntityId()) instanceof ServerPlayer target)) return;
            if (target == user || !target.isAlive() || target.isSpectator()
                    || target.distanceToSqr(user) > 64.0 || hasActiveShadow(level, target)) return;

            summonForTarget(level, target);
            ItemStack held = user.getMainHandItem();
            held.shrink(1);
        });

        ServerTickEvents.END_WORLD_TICK.register(HorrorController::tickWorld);
    }

    private static boolean looksLikeHouse(Set<Long> packedPositions) {
        if (packedPositions.size() < BUILD_THRESHOLD) return false;

        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE, minZ = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE, maxZ = Integer.MIN_VALUE;
        Map<Long, Integer> columnHeights = new HashMap<>();
        int upperLayerBlocks = 0;

        for (long packed : packedPositions) {
            BlockPos pos = BlockPos.of(packed);
            minX = Math.min(minX, pos.getX());
            minY = Math.min(minY, pos.getY());
            minZ = Math.min(minZ, pos.getZ());
            maxX = Math.max(maxX, pos.getX());
            maxY = Math.max(maxY, pos.getY());
            maxZ = Math.max(maxZ, pos.getZ());
            if (pos.getY() > minY) upperLayerBlocks++;
            long column = ((long) pos.getX() << 32) ^ (pos.getZ() & 0xffffffffL);
            columnHeights.merge(column, 1, Integer::sum);
        }

        long tallColumns = columnHeights.values().stream().filter(height -> height >= 2).count();
        return maxY - minY >= 2
                && (maxX - minX >= 3 || maxZ - minZ >= 3)
                && tallColumns >= 4
                && upperLayerBlocks >= 8;
    }

    private static void tickWorld(ServerLevel level) {
        long now = level.getGameTime();
        for (ServerPlayer player : level.players()) {
            UUID id = player.getUUID();
            boolean sleeping = player.isSleeping();
            boolean wasSleeping = WAS_SLEEPING.getOrDefault(id, false);

            if (sleeping && !wasSleeping && level.getRandom().nextFloat() < 0.20F
                    && !hasActiveShadow(level, player)) {
                Vec3 frontOfBed = player.position().add(player.getViewVector(1.0F).scale(2.2));
                ShadowEntity shadow = createShadow(level, player, ShadowEntity.Mode.BED,
                        frontOfBed.x, frontOfBed.y, frontOfBed.z);
                if (shadow != null) shadow.playSound(BehindYouMod.BREATH, 0.45F, 0.72F);
            }
            WAS_SLEEPING.put(id, sleeping);

            if (now >= NEXT_WINDOW_CHECK.getOrDefault(id, 0L)) {
                NEXT_WINDOW_CHECK.put(id, now + WINDOW_CHECK_INTERVAL);
                if (level.getDayTime() % 24_000L > 13_000L && level.getRandom().nextFloat() < 0.28F
                        && !hasActiveShadow(level, player)) {
                    trySpawnAtWindow(level, player);
                }
            }
        }
    }

    private static void trySpawnAtWindow(ServerLevel level, ServerPlayer player) {
        BlockPos origin = player.blockPosition();
        List<BlockPos> windows = new ArrayList<>();
        for (int x = -8; x <= 8; x++) {
            for (int y = -3; y <= 4; y++) {
                for (int z = -8; z <= 8; z++) {
                    BlockPos pos = origin.offset(x, y, z);
                    BlockState state = level.getBlockState(pos);
                    if (state.is(Blocks.GLASS) || state.is(Blocks.GLASS_PANE)
                            || state.is(Blocks.TINTED_GLASS)) {
                        windows.add(pos.immutable());
                    }
                }
            }
        }
        if (windows.isEmpty()) return;

        BlockPos window = windows.get(level.getRandom().nextInt(windows.size()));
        Vec3 center = Vec3.atCenterOf(window);
        Vec3 towardPlayer = player.position().subtract(center).normalize();
        Vec3 outside = center.subtract(towardPlayer.scale(1.7)).add(0.0, -0.55, 0.0);
        ShadowEntity shadow = createShadow(level, player, ShadowEntity.Mode.WINDOW,
                outside.x, outside.y, outside.z);
        if (shadow != null) shadow.playSound(BehindYouMod.BREATH, 0.65F, 0.78F);
    }

    private static boolean hasActiveShadow(ServerLevel level, Player player) {
        return !level.getEntitiesOfClass(ShadowEntity.class, player.getBoundingBox().inflate(36.0),
                entity -> player.getUUID().equals(entity.getTargetUuid())).isEmpty();
    }

    private static void spawnBehind(ServerLevel level, Player target, ShadowEntity.Mode mode) {
        Vec3 behind = target.position().subtract(target.getViewVector(1.0F).scale(1.65));
        createShadow(level, target, mode, behind.x, behind.y, behind.z);
    }

    public static void summonForTarget(ServerLevel level, ServerPlayer target) {
        if (!hasActiveShadow(level, target)) {
            spawnBehind(level, target, ShadowEntity.Mode.FOLLOW);
        }
    }

    private static ShadowEntity createShadow(ServerLevel level, Player target, ShadowEntity.Mode mode,
                                             double x, double y, double z) {
        ShadowEntity shadow = ModEntityTypes.SHADOW.create(level, EntitySpawnReason.TRIGGERED);
        if (shadow == null) return null;
        shadow.setTarget(target, mode);
        shadow.setPos(x, y, z);
        shadow.setYRot(target.getYRot());
        level.addFreshEntity(shadow);
        return shadow;
    }

    public static void triggerScreamer(ServerPlayer player) {
        ServerPlayNetworking.send(player, new ScreamerPayload());
        if (player.addTag(STAFF_REWARD_TAG)) {
            ItemStack staff = new ItemStack(ModItems.SUMMONING_STAFF);
            if (!player.getInventory().add(staff)) {
                player.drop(staff, false);
            }
        }
    }
}
