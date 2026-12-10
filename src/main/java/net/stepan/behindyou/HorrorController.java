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
import net.minecraft.world.entity.item.ItemEntity;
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
    private static final long BUILD_RESET_AFTER_TICKS = 6_000L;
    private static final long WINDOW_CHECK_INTERVAL = 600L;
    private static final long SCREAMER_COOLDOWN_TICKS = 100L;
    private static final String CHARM_REWARD_TAG = "behindyou_charm_awarded";

    private static final Map<UUID, Set<Long>> BUILD_PLACEMENTS = new HashMap<>();
    private static final Map<UUID, Long> LAST_PLACEMENT_TICK = new HashMap<>();
    private static final Map<UUID, Long> LAST_BUILD_SCARE = new HashMap<>();
    private static final Map<UUID, Boolean> WAS_SLEEPING = new HashMap<>();
    private static final Map<UUID, Long> NEXT_WINDOW_CHECK = new HashMap<>();
    private static final Map<UUID, Long> NEXT_SCREAMER_TICK = new HashMap<>();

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

            UUID id = serverPlayer.getUUID();
            long now = level.getGameTime();
            if (now < LAST_BUILD_SCARE.getOrDefault(id, 0L)) {
                return InteractionResult.PASS;
            }

            if (now - LAST_PLACEMENT_TICK.getOrDefault(id, now) > BUILD_RESET_AFTER_TICKS) {
                BUILD_PLACEMENTS.remove(id);
            }
            LAST_PLACEMENT_TICK.put(id, now);

            BlockPos placed = hit.getBlockPos().relative(hit.getDirection());
            if (!level.getBlockState(placed).canBeReplaced()
                    || serverPlayer.blockPosition().distManhattan(placed) > 12) {
                return InteractionResult.PASS;
            }

            Set<Long> positions = BUILD_PLACEMENTS.computeIfAbsent(id, ignored -> new HashSet<>());
            positions.add(placed.asLong());

            if (positions.size() >= BUILD_THRESHOLD && looksLikeHouse(positions)
                    && !hasActiveShadow(level, serverPlayer)) {
                BUILD_PLACEMENTS.remove(id);
                LAST_BUILD_SCARE.put(id, now + BUILD_COOLDOWN_TICKS);
                spawnBehind(level, serverPlayer);
            } else if (positions.size() > 512) {
                BUILD_PLACEMENTS.remove(id);
            }

            return InteractionResult.PASS;
        });

        ServerPlayNetworking.registerGlobalReceiver(SummonBehindPayload.TYPE, (payload, context) -> {
            ServerPlayer user = context.player();
            if (!(user.level() instanceof ServerLevel level)) return;

            ItemStack held = user.getMainHandItem();
            if (!held.is(ModItems.SUMMONING_CHARM)) return;
            if (!(level.getEntity(payload.targetEntityId()) instanceof ServerPlayer target)) return;
            if (!target.isAlive() || target.isSpectator()
                    || target.distanceToSqr(user) > 64.0 || hasActiveShadow(level, target)) {
                return;
            }

            spawnBehind(level, target);
            held.shrink(1);
        });

        ServerTickEvents.END_LEVEL_TICK.register(HorrorController::tickWorld);
    }

    private static boolean looksLikeHouse(Set<Long> packedPositions) {
        if (packedPositions.size() < BUILD_THRESHOLD) return false;

        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE, minZ = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE, maxZ = Integer.MIN_VALUE;
        List<BlockPos> positions = new ArrayList<>(packedPositions.size());

        for (long packed : packedPositions) {
            BlockPos pos = BlockPos.of(packed);
            positions.add(pos);
            minX = Math.min(minX, pos.getX());
            minY = Math.min(minY, pos.getY());
            minZ = Math.min(minZ, pos.getZ());
            maxX = Math.max(maxX, pos.getX());
            maxY = Math.max(maxY, pos.getY());
            maxZ = Math.max(maxZ, pos.getZ());
        }

        if (maxX - minX < 3 || maxZ - minZ < 3 || maxY - minY < 2) return false;

        int[] sideCounts = new int[4];
        @SuppressWarnings("unchecked")
        Set<Integer>[] sideHeights = new Set[] {
                new HashSet<>(), new HashSet<>(), new HashSet<>(), new HashSet<>()
        };

        for (BlockPos pos : positions) {
            if (pos.getX() == minX) { sideCounts[0]++; sideHeights[0].add(pos.getY()); }
            if (pos.getX() == maxX) { sideCounts[1]++; sideHeights[1].add(pos.getY()); }
            if (pos.getZ() == minZ) { sideCounts[2]++; sideHeights[2].add(pos.getY()); }
            if (pos.getZ() == maxZ) { sideCounts[3]++; sideHeights[3].add(pos.getY()); }
        }

        int completedSides = 0;
        for (int i = 0; i < sideCounts.length; i++) {
            if (sideCounts[i] >= 4 && sideHeights[i].size() >= 2) completedSides++;
        }
        return completedSides >= 3;
    }

    private static void tickWorld(ServerLevel level) {
        long now = level.getGameTime();
        for (ServerPlayer player : level.players()) {
            UUID id = player.getUUID();
            boolean sleeping = player.isSleeping();
            boolean wasSleeping = WAS_SLEEPING.getOrDefault(id, false);

            if (sleeping && !wasSleeping && !hasActiveShadow(level, player)) {
                ShadowEntity shadow = createBedShadow(level, player);
                if (shadow != null) faceEntityToward(shadow, player);
            }
            WAS_SLEEPING.put(id, sleeping);

            if (now >= NEXT_WINDOW_CHECK.getOrDefault(id, 0L)) {
                NEXT_WINDOW_CHECK.put(id, now + WINDOW_CHECK_INTERVAL);
                if (level.getRandom().nextFloat() < 0.18F && !hasActiveShadow(level, player)) {
                    trySpawnAtWindow(level, player);
                }
            }
        }
    }

    private static ShadowEntity createBedShadow(ServerLevel level, ServerPlayer player) {
        ShadowEntity shadow = ModEntityTypes.SHADOW.create(level, EntitySpawnReason.TRIGGERED);
        if (shadow == null) return null;
        shadow.setTarget(player, ShadowEntity.Mode.BED);

        Vec3 view = player.getViewVector(1.0F);
        Vec3 forward = new Vec3(view.x, 0.0, view.z);
        if (forward.lengthSqr() < 0.001) forward = new Vec3(0.0, 0.0, 1.0);
        forward = forward.normalize();
        Vec3 right = new Vec3(-forward.z, 0.0, forward.x);
        Vec3 base = player.position().add(0.0, 0.05, 0.0);
        Vec3[] offsets = {
                forward.scale(1.6),
                forward.scale(-1.6),
                right.scale(1.6),
                right.scale(-1.6),
                forward.add(right).normalize().scale(1.8),
                forward.subtract(right).normalize().scale(1.8)
        };

        for (Vec3 offset : offsets) {
            Vec3 candidate = base.add(offset);
            shadow.setPos(candidate.x, candidate.y, candidate.z);
            if (level.noCollision(shadow)) {
                level.addFreshEntity(shadow);
                return shadow;
            }
        }

        Vec3 fallback = base.add(forward.scale(1.6));
        shadow.setPos(fallback.x, fallback.y, fallback.z);
        level.addFreshEntity(shadow);
        return shadow;
    }

    private static void trySpawnAtWindow(ServerLevel level, ServerPlayer player) {
        BlockPos origin = player.blockPosition();
        List<BlockPos> windows = new ArrayList<>();

        for (int x = -8; x <= 8; x++) {
            for (int y = -3; y <= 4; y++) {
                for (int z = -8; z <= 8; z++) {
                    BlockPos pos = origin.offset(x, y, z);
                    if (!level.hasChunkAt(pos)) continue;
                    BlockState state = level.getBlockState(pos);
                    if (state.is(Blocks.GLASS) || state.is(Blocks.GLASS_PANE)) {
                        windows.add(pos);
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
        if (shadow != null) faceEntityToward(shadow, player);
    }

    private static boolean hasActiveShadow(ServerLevel level, Player player) {
        return !level.getEntitiesOfClass(ShadowEntity.class, player.getBoundingBox().inflate(36.0),
                entity -> player.getUUID().equals(entity.getTargetUuid())).isEmpty();
    }

    private static void spawnBehind(ServerLevel level, Player target) {
        Vec3 behind = target.position().subtract(target.getViewVector(1.0F).scale(1.65));
        ShadowEntity shadow = createShadow(level, target, ShadowEntity.Mode.FOLLOW,
                behind.x, behind.y, behind.z);
        if (shadow != null) faceEntityToward(shadow, target);
    }

    private static ShadowEntity createShadow(ServerLevel level, Player target, ShadowEntity.Mode mode,
                                             double x, double y, double z) {
        ShadowEntity shadow = ModEntityTypes.SHADOW.create(level, EntitySpawnReason.TRIGGERED);
        if (shadow == null) return null;
        shadow.setTarget(target, mode);
        shadow.setPos(x, y, z);
        level.addFreshEntity(shadow);
        return shadow;
    }

    private static void faceEntityToward(ShadowEntity shadow, Player target) {
        double dx = target.getX() - shadow.getX();
        double dz = target.getZ() - shadow.getZ();
        shadow.setYRot((float) (Math.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0F);
    }

    public static void triggerScreamer(ServerPlayer player) {
        long now = player.level().getGameTime();
        UUID playerId = player.getUUID();
        if (now < NEXT_SCREAMER_TICK.getOrDefault(playerId, 0L)) return;
        NEXT_SCREAMER_TICK.put(playerId, now + SCREAMER_COOLDOWN_TICKS);

        ServerPlayNetworking.send(player, new ScreamerPayload());
        if (player.addTag(CHARM_REWARD_TAG)) {
            ItemStack charm = new ItemStack(ModItems.SUMMONING_CHARM);
            if (!player.getInventory().add(charm)) {
                ItemEntity dropped = new ItemEntity(player.level(), player.getX(), player.getY(), player.getZ(), charm);
                player.level().addFreshEntity(dropped);
            }
        }
    }
}
