package net.stepan.behindyou.entity;

import java.util.UUID;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import net.stepan.behindyou.BehindYouMod;
import net.stepan.behindyou.HorrorController;

public final class ShadowEntity extends PathfinderMob {
    public enum Mode {
        FOLLOW(0), BED(1), WINDOW(2);

        private final int id;
        Mode(int id) { this.id = id; }
        public int id() { return id; }
        public static Mode byId(int id) {
            for (Mode mode : values()) if (mode.id == id) return mode;
            return FOLLOW;
        }
    }

    private UUID targetUuid;
    private Mode mode = Mode.FOLLOW;

    public ShadowEntity(EntityType<? extends ShadowEntity> entityType, Level level) {
        super(entityType, level);
        setNoAi(true);
        setNoGravity(true);
        setPersistenceRequired();
    }

    @Override
    protected void registerGoals() {
        // The entity is scripted by the mod and deliberately has no autonomous combat AI.
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean isInvulnerableTo(ServerLevel level, DamageSource source) {
        return true;
    }

    public void setTarget(Player target, Mode mode) {
        this.targetUuid = target.getUUID();
        this.mode = mode;
    }

    public UUID getTargetUuid() {
        return targetUuid;
    }

    public Mode getMode() {
        return mode;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide()) return;

        Player target;
        if (targetUuid == null) {
            // Vanilla /summon creates the entity without its saved target.
            // Bind it to the nearest nearby player instead of deleting it immediately.
            if (!(level() instanceof ServerLevel serverLevel)) return;
            ServerPlayer nearest = null;
            double nearestDistance = 256.0;
            for (ServerPlayer candidate : serverLevel.players()) {
                if (!candidate.isAlive() || candidate.isSpectator()) continue;
                double distance = distanceToSqr(candidate);
                if (distance < nearestDistance) {
                    nearest = candidate;
                    nearestDistance = distance;
                }
            }
            if (nearest == null) return;
            setTarget(nearest, Mode.FOLLOW);
            target = nearest;
        } else {
            target = level().getPlayerByUUID(targetUuid);
            if (target == null || !target.isAlive()) {
                discard();
                return;
            }
        }

        switch (mode) {
            case FOLLOW -> tickFollowing(target);
            case BED -> {
                if (!target.isSleeping()) {
                    discard();
                } else if (tickCount % 60 == 0) {
                    playSound(BehindYouMod.BREATH, 0.45F, 0.72F + random.nextFloat() * 0.12F);
                }
            }
            case WINDOW -> {
                if (isInView(target, 0.955)) discard();
            }
        }
    }

    private void tickFollowing(Player target) {
        if (isInView(target, 0.90)) {
            if (target instanceof net.minecraft.server.level.ServerPlayer serverPlayer) {
                HorrorController.triggerScreamer(serverPlayer);
            }
            discard();
            return;
        }

        Vec3 behind = target.position().subtract(target.getViewVector(1.0F).scale(1.45));
        double dx = behind.x - getX();
        double dy = target.getY() - getY();
        double dz = behind.z - getZ();
        double distanceSqr = dx * dx + dy * dy + dz * dz;

        if (distanceSqr > 0.45) {
            double speed = distanceSqr > 16.0 ? 0.16 : 0.085;
            setPos(getX() + dx * speed, getY() + dy * speed, getZ() + dz * speed);
        }
        faceTarget(target);

        if (tickCount % 48 == 0) {
            playSound(BehindYouMod.BREATH, 0.8F, 0.82F + random.nextFloat() * 0.16F);
        }
    }

    private void faceTarget(Player target) {
        double dx = target.getX() - getX();
        double dz = target.getZ() - getZ();
        setYRot((float) (Math.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0F);
    }

    private boolean isInView(Player player, double dotThreshold) {
        Vec3 toShadow = position().add(0, getBbHeight() * 0.55, 0).subtract(player.getEyePosition());
        if (toShadow.lengthSqr() > 144.0 || toShadow.lengthSqr() < 0.01) return false;
        return player.getViewVector(1.0F).normalize().dot(toShadow.normalize()) >= dotThreshold;
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        if (targetUuid != null) output.putString("Target", targetUuid.toString());
        output.putInt("Mode", mode.id());
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        input.getString("Target").ifPresent(value -> {
            try { targetUuid = UUID.fromString(value); }
            catch (IllegalArgumentException ignored) { targetUuid = null; }
        });
        mode = Mode.byId(input.getInt("Mode").orElse(0));
    }
}
