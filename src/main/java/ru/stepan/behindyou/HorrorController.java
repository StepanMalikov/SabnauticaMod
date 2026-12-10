package ru.stepan.behindyou;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;

public final class HorrorController {
    private static final long BUILD_WINDOW_TICKS = 20L * 60L * 10L;
    private static final int BUILD_BLOCK_THRESHOLD = 32;
    private static final double FOLLOW_DISTANCE = 2.35;

    private static final Map<UUID, Deque<PendingPlacement>> PENDING = new HashMap<>();
    private static final Map<UUID, BuildProgress> BUILD_PROGRESS = new HashMap<>();
    private static final Set<UUID> HOUSE_TRIGGERED = new HashSet<>();
    private static final Map<UUID, ShadowEncounter> ACTIVE = new HashMap<>();
    private static final Map<UUID, Long> NEXT_WINDOW_CHECK = new HashMap<>();

    private HorrorController() {
    }

    public static void register() {
        UseBlockCallback.EVENT.register(HorrorController::onUseBlock);

        EntitySleepEvents.START_SLEEPING.register((entity, sleepingPos) -> {
            if (!(entity instanceof ServerPlayer player) || !(entity.level() instanceof ServerLevel level)) {
                return;
            }

            // 20% chance each time the player starts sleeping.
            if (level.getRandom().nextInt(5) == 0) {
                removeShadow(player.getUUID(), null);
                Vec3 spawn = Vec3.atBottomCenterOf(sleepingPos.relative(player.getDirection().getOpposite()));
                spawnShadow(level, player, spawn, ShadowKind.BED, level.getGameTime() + 2400);
            }
        });

        EntitySleepEvents.STOP_SLEEPING.register((entity, sleepingPos) -> {
            if (entity instanceof ServerPlayer player) {
                removeShadow(player.getUUID(), ShadowKind.BED);
            }
        });

        ServerTickEvents.END_LEVEL_TICK.register(HorrorController::tick);
    }

    private static InteractionResult onUseBlock(Player player, Level level, InteractionHand hand, BlockHitResult hit) {
        if (level.isClientSide() || !(level instanceof ServerLevel serverLevel)
                || !(player instanceof ServerPlayer serverPlayer) || serverPlayer.isSpectator()) {
            return InteractionResult.PASS;
        }

        ItemStack held = player.getItemInHand(hand);
        if (!(held.getItem() instanceof BlockItem blockItem)) {
            return InteractionResult.PASS;
        }

        Block expectedBlock = blockItem.getBlock();
        BlockPos clicked = hit.getBlockPos();
        BlockPos adjacent = clicked.relative(hit.getDirection());

        PendingPlacement pending = new PendingPlacement(
                serverLevel,
                expectedBlock,
                clicked,
                level.getBlockState(clicked),
                adjacent,
                level.getBlockState(adjacent),
                serverLevel.getGameTime() + 1
        );

        PENDING.computeIfAbsent(serverPlayer.getUUID(), ignored -> new ArrayDeque<>()).addLast(pending);
        return InteractionResult.PASS;
    }

    private static void tick(ServerLevel level) {
        processPendingPlacements(level);

        long now = level.getGameTime();
        for (ServerPlayer player : level.players()) {
            UUID id = player.getUUID();
            ShadowEncounter encounter = ACTIVE.get(id);

            if (encounter != null) {
                if (encounter.level != level || !encounter.entity.isAlive()) {
                    ACTIVE.remove(id);
                } else {
                    switch (encounter.kind) {
                        case FOLLOW -> updateFollowingShadow(level, player, encounter, now);
                        case BED -> {
                            if (!player.isSleeping()) {
                                removeShadow(id, ShadowKind.BED);
                            }
                        }
                        case WINDOW -> updateWindowShadow(player, encounter, now);
                    }
                }
            }

            maybeSpawnWindowShadow(level, player, now);
        }
    }

    private static void processPendingPlacements(ServerLevel level) {
        long now = level.getGameTime();
        Iterator<Map.Entry<UUID, Deque<PendingPlacement>>> entries = PENDING.entrySet().iterator();

        while (entries.hasNext()) {
            Map.Entry<UUID, Deque<PendingPlacement>> entry = entries.next();
            Deque<PendingPlacement> queue = entry.getValue();
            Iterator<PendingPlacement> pendingIterator = queue.iterator();

            while (pendingIterator.hasNext()) {
                PendingPlacement pending = pendingIterator.next();
                if (pending.level != level || pending.dueTick > now) {
                    continue;
                }

                BlockPos placedAt = null;
                if (!pending.firstBefore.is(pending.block) && level.getBlockState(pending.first).is(pending.block)) {
                    placedAt = pending.first;
                } else if (!pending.secondBefore.is(pending.block) && level.getBlockState(pending.second).is(pending.block)) {
                    placedAt = pending.second;
                }

                if (placedAt != null) {
                    ServerPlayer player = level.getServer().getPlayerList().getPlayer(entry.getKey());
                    if (player != null && player.level() == level) {
                        recordPlacement(level, player, placedAt, now);
                    }
                }

                pendingIterator.remove();
            }

            if (queue.isEmpty()) {
                entries.remove();
            }
        }
    }

    private static void recordPlacement(ServerLevel level, ServerPlayer player, BlockPos position, long now) {
        UUID id = player.getUUID();
        if (HOUSE_TRIGGERED.contains(id)) {
            return;
        }

        BuildProgress progress = BUILD_PROGRESS.computeIfAbsent(id, ignored -> new BuildProgress());
        while (!progress.placements.isEmpty()
                && progress.placements.peekFirst().tick < now - BUILD_WINDOW_TICKS) {
            progress.placements.removeFirst();
        }

        progress.placements.addLast(new PlacedBlock(position.immutable(), now));
        while (progress.placements.size() > 100) {
            progress.placements.removeFirst();
        }

        if (looksLikeHouse(progress.placements, position)) {
            HOUSE_TRIGGERED.add(id);
            Vec3 behind = behindPosition(player, FOLLOW_DISTANCE + 0.7);
            spawnShadow(level, player, behind, ShadowKind.FOLLOW, now + 20L * 90L);
        }
    }

    private static boolean looksLikeHouse(Deque<PlacedBlock> placements, BlockPos latest) {
        int count = 0;
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int minZ = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        int maxZ = Integer.MIN_VALUE;

        for (PlacedBlock placed : placements) {
            BlockPos pos = placed.position;
            if (Math.abs(pos.getX() - latest.getX()) > 8
                    || Math.abs(pos.getY() - latest.getY()) > 6
                    || Math.abs(pos.getZ() - latest.getZ()) > 8) {
                continue;
            }

            count++;
            minX = Math.min(minX, pos.getX());
            minY = Math.min(minY, pos.getY());
            minZ = Math.min(minZ, pos.getZ());
            maxX = Math.max(maxX, pos.getX());
            maxY = Math.max(maxY, pos.getY());
            maxZ = Math.max(maxZ, pos.getZ());
        }

        if (count < BUILD_BLOCK_THRESHOLD) {
            return false;
        }

        int xSpan = maxX - minX;
        int ySpan = maxY - minY;
        int zSpan = maxZ - minZ;
        return ySpan >= 2 && Math.max(xSpan, zSpan) >= 5 && Math.min(xSpan, zSpan) >= 2;
    }

    private static void updateFollowingShadow(ServerLevel level, ServerPlayer player,
                                              ShadowEncounter encounter, long now) {
        if (now >= encounter.expiresAt) {
            removeShadow(player.getUUID(), ShadowKind.FOLLOW);
            return;
        }

        Vec3 desired = behindPosition(player, FOLLOW_DISTANCE);
        Vec3 next = encounter.entity.position().lerp(desired, 0.13);
        encounter.entity.setPos(next.x, player.getY(), next.z);
        encounter.entity.setYRot(player.getYRot() + 180.0F);

        if (now >= encounter.nextBreathAt && player.distanceTo(encounter.entity) <= 5.0F) {
            player.playNotifySound(SoundEvents.WITHER_AMBIENT, SoundSource.HOSTILE, 0.85F, 0.55F);
            encounter.nextBreathAt = now + 55 + level.getRandom().nextInt(35);
        }

        if (isLookingAt(player, encounter.entity, 5.8, 0.91)) {
            ServerPlayNetworking.send(player, new ScarePayload(36));
            player.playNotifySound(SoundEvents.WARDEN_ROAR, SoundSource.HOSTILE, 3.0F, 0.72F);
            removeShadow(player.getUUID(), ShadowKind.FOLLOW);
        }
    }

    private static void updateWindowShadow(ServerPlayer player, ShadowEncounter encounter, long now) {
        if (now >= encounter.expiresAt || isLookingAt(player, encounter.entity, 18.0, 0.86)) {
            removeShadow(player.getUUID(), ShadowKind.WINDOW);
        }
    }

    private static void maybeSpawnWindowShadow(ServerLevel level, ServerPlayer player, long now) {
        UUID id = player.getUUID();
        if (player.isSleeping() || !HOUSE_TRIGGERED.contains(id) || ACTIVE.containsKey(id)) {
            return;
        }

        long nextTry = NEXT_WINDOW_CHECK.getOrDefault(id, now + 1200);
        if (now < nextTry) {
            return;
        }

        NEXT_WINDOW_CHECK.put(id, now + 1200 + level.getRandom().nextInt(1200));
        long dayTime = level.getDayTime() % 24000L;
        boolean night = dayTime >= 13000L && dayTime <= 23000L;
        if (!night || level.getRandom().nextFloat() > 0.42F) {
            return;
        }

        Vec3 windowPosition = findWindowPosition(level, player.blockPosition());
        if (windowPosition == null) {
            return;
        }

        spawnShadow(level, player, windowPosition, ShadowKind.WINDOW, now + 20L * 45L);
        ShadowEncounter encounter = ACTIVE.get(id);
        if (encounter != null) {
            encounter.entity.setYRot(player.getYRot() + 180.0F);
        }
    }

    private static Vec3 findWindowPosition(ServerLevel level, BlockPos center) {
        for (int dx = -9; dx <= 9; dx++) {
            for (int dz = -9; dz <= 9; dz++) {
                for (int dy = 1; dy <= 4; dy++) {
                    BlockPos window = center.offset(dx, dy, dz);
                    String path = BuiltInRegistries.BLOCK.getKey(level.getBlockState(window).getBlock()).getPath();
                    if (!path.contains("glass") && !path.contains("pane")) {
                        continue;
                    }

                    Direction[] directions = {
                            Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST
                    };
                    for (Direction direction : directions) {
                        BlockPos outside = window.relative(direction);
                        BlockPos ground = outside.below();
                        if (level.isEmptyBlock(outside)
                                && level.getBlockState(ground).isSolidRender(level, ground)) {
                            return Vec3.atBottomCenterOf(outside).add(0.0, -1.0, 0.0);
                        }
                    }
                }
            }
        }
        return null;
    }

    private static Vec3 behindPosition(ServerPlayer player, double distance) {
        Vec3 look = player.getLookAngle();
        double horizontalLength = Math.sqrt(look.x * look.x + look.z * look.z);
        if (horizontalLength < 0.001) {
            double yaw = Math.toRadians(player.getYRot());
            return new Vec3(
                    player.getX() + Math.sin(yaw) * distance,
                    player.getY(),
                    player.getZ() - Math.cos(yaw) * distance
            );
        }

        return new Vec3(
                player.getX() - look.x / horizontalLength * distance,
                player.getY(),
                player.getZ() - look.z / horizontalLength * distance
        );
    }

    private static boolean isLookingAt(ServerPlayer player, ArmorStand entity, double maxDistance, double minDot) {
        Vec3 toEntity = entity.position().add(0.0, 1.25, 0.0).subtract(player.getEyePosition());
        double distance = toEntity.length();
        if (distance < 0.001 || distance > maxDistance) {
            return false;
        }
        return player.getLookAngle().dot(toEntity.scale(1.0 / distance)) >= minDot;
    }

    private static ItemStack blackLeatherArmor(Item item) {
        ItemStack stack = new ItemStack(item);
        stack.set(DataComponents.DYED_COLOR, new DyedItemColor(0x030303));
        return stack;
    }

    private static void spawnShadow(ServerLevel level, ServerPlayer owner, Vec3 position,
                                    ShadowKind kind, long expiresAt) {
        ArmorStand stand = new ArmorStand(level, position.x, position.y, position.z);
        stand.setShowArms(true);
        stand.setNoBasePlate(true);
        stand.setNoGravity(true);
        stand.setInvulnerable(true);
        stand.setSilent(true);
        stand.setCustomNameVisible(false);
        stand.setItemSlot(EquipmentSlot.HEAD, blackLeatherArmor(Items.LEATHER_HELMET));
        stand.setItemSlot(EquipmentSlot.CHEST, blackLeatherArmor(Items.LEATHER_CHESTPLATE));
        stand.setItemSlot(EquipmentSlot.LEGS, blackLeatherArmor(Items.LEATHER_LEGGINGS));
        stand.setItemSlot(EquipmentSlot.FEET, blackLeatherArmor(Items.LEATHER_BOOTS));
        stand.setYRot(owner.getYRot() + 180.0F);
        level.addFreshEntity(stand);

        ACTIVE.put(owner.getUUID(), new ShadowEncounter(
                level, stand, kind, expiresAt, level.getGameTime() + 35
        ));
    }

    private static void removeShadow(UUID playerId, ShadowKind expectedKind) {
        ShadowEncounter encounter = ACTIVE.get(playerId);
        if (encounter == null || (expectedKind != null && encounter.kind != expectedKind)) {
            return;
        }
        encounter.entity.discard();
        ACTIVE.remove(playerId);
    }

    private enum ShadowKind {
        FOLLOW,
        BED,
        WINDOW
    }

    private static final class ShadowEncounter {
        private final ServerLevel level;
        private final ArmorStand entity;
        private final ShadowKind kind;
        private final long expiresAt;
        private long nextBreathAt;

        private ShadowEncounter(ServerLevel level, ArmorStand entity, ShadowKind kind,
                                long expiresAt, long nextBreathAt) {
            this.level = level;
            this.entity = entity;
            this.kind = kind;
            this.expiresAt = expiresAt;
            this.nextBreathAt = nextBreathAt;
        }
    }

    private static final class BuildProgress {
        private final Deque<PlacedBlock> placements = new ArrayDeque<>();
    }

    private record PlacedBlock(BlockPos position, long tick) {
    }

    private record PendingPlacement(ServerLevel level, Block block,
                                    BlockPos first, BlockState firstBefore,
                                    BlockPos second, BlockState secondBefore,
                                    long dueTick) {
    }
}
