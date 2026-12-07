package dev.sabnauticamod.vehicle;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Rideable one-seat Seamoth. Server-authoritative hydrofoil movement is driven
 * by the pilot's camera direction; pitch controls ascent/descent.
 */
public final class SeamothEntity extends Entity {
    private static final EntityDataAccessor<Integer> POWER =
            SynchedEntityData.defineId(SeamothEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> HULL =
            SynchedEntityData.defineId(SeamothEntity.class, EntityDataSerializers.INT);

    private static final int MAX_POWER = 15_400;
    private static final int MAX_HULL = 300;
    private static final double MAX_SPEED = 0.65D;
    private static final double ACCELERATION = 0.0125D;
    private int reaperGrabTicks;

    public SeamothEntity(EntityType<? extends SeamothEntity> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(POWER, MAX_POWER);
        builder.define(HULL, MAX_HULL);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        entityData.set(POWER, Math.max(0, Math.min(MAX_POWER, tag.contains("Power") ? tag.getInt("Power") : MAX_POWER)));
        entityData.set(HULL, Math.max(0, Math.min(MAX_HULL, tag.contains("Hull") ? tag.getInt("Hull") : MAX_HULL)));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Power", getPower());
        tag.putInt("Hull", getHull());
    }

    @Override
    public void tick() {
        setNoGravity(true);
        super.tick();

        if (level().isClientSide) {
            return;
        }

        LivingEntity pilot = getControllingPassenger();
        Vec3 velocity = getDeltaMovement();

        if (reaperGrabTicks > 0) {
            reaperGrabTicks--;
            velocity = velocity.scale(0.58D);
            move(MoverType.SELF, velocity);
            setDeltaMovement(velocity);
            return;
        }

        if (pilot != null && getPower() > 0) {
            Vec3 look = pilot.getLookAngle().normalize();
            // Sprint requests reverse; sneak remains free for Minecraft's normal dismount action.
            double throttle = pilot.isSprinting() ? -1.0D : 1.0D;

            // Convert the in-game 13 m/s maximum to 0.65 blocks per tick.
            Vec3 acceleration = look.scale(ACCELERATION * throttle);
            velocity = velocity.scale(0.965D).add(acceleration);
            if (velocity.lengthSqr() > MAX_SPEED * MAX_SPEED) {
                velocity = velocity.normalize().scale(MAX_SPEED);
            }

            float yaw = pilot.getYRot();
            float pitch = pilot.getXRot();
            setRot(yaw, pitch);
            move(MoverType.SELF, velocity);
            setDeltaMovement(velocity);

            if (velocity.lengthSqr() > 0.015D) {
                entityData.set(POWER, Math.max(0, getPower() - 1));
            }
        } else {
            velocity = velocity.scale(0.82D);
            move(MoverType.SELF, velocity);
            setDeltaMovement(velocity);
        }
    }

    @Override
    public LivingEntity getControllingPassenger() {
        return getFirstPassenger() instanceof Player player ? player : null;
    }

    @Override
    public boolean canControlVehicle() {
        return true;
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return getPassengers().isEmpty() && passenger instanceof Player;
    }

    @Override
    public Vec3 getPassengerRidingPosition(Entity passenger) {
        return super.getPassengerRidingPosition(passenger).add(0.0D, 0.34D, 0.0D);
    }

    @Override
    public boolean canBeCollidedWith() {
        return isAlive();
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public boolean showVehicleHealth() {
        return true;
    }

    public void grabForTicks(int ticks) {
        reaperGrabTicks = Math.max(reaperGrabTicks, Math.max(0, ticks));
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide || isRemoved() || amount <= 0.0F) {
            return false;
        }
        setHull(getHull() - Math.max(1, (int) Math.ceil(amount)));
        return true;
    }

    public int getPower() {
        return entityData.get(POWER);
    }

    public int getHull() {
        return entityData.get(HULL);
    }

    public void setPower(int power) {
        entityData.set(POWER, Math.max(0, Math.min(MAX_POWER, power)));
    }

    public void setHull(int hull) {
        entityData.set(HULL, Math.max(0, Math.min(MAX_HULL, hull)));
        if (hull <= 0) {
            ejectPassengers();
            discard();
        }
    }
}
