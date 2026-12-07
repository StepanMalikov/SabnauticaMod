package dev.sabnauticamod.fauna;

import dev.sabnauticamod.vehicle.SeamothEntity;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.Level;

/**
 * Server-authoritative fauna behaviour. Species share navigation primitives,
 * but flee, ambush, hypnotise, shock, teleport, spit fire or protect players
 * according to their PDA field profile.
 */
public final class AquaticFaunaEntity extends WaterAnimal {
    private static final EntityDataAccessor<Byte> REAPER_ANIMATION_STATE =
            SynchedEntityData.defineId(AquaticFaunaEntity.class, EntityDataSerializers.BYTE);

    private final FaunaSpecies species;
    private int abilityCooldown;
    private int ambientActionCooldown;
    private int reaperAttackTicks;
    private int reaperRoarCooldown;
    private int reaperWanderCooldown;
    private boolean reaperOrbitClockwise;

    public AquaticFaunaEntity(EntityType<? extends WaterAnimal> type, Level level, FaunaSpecies species) {
        super(type, level);
        this.species = species;
        this.reaperOrbitClockwise = random.nextBoolean();
        registerSpeciesGoals();
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(REAPER_ANIMATION_STATE, (byte) 0);
    }

    public byte reaperAnimationState() {
        return entityData.get(REAPER_ANIMATION_STATE);
    }

    public FaunaSpecies species() {
        return species;
    }

    /**
     * Mob invokes registerGoals() from its superclass constructor, before this
     * class's species field can be assigned. Only species-independent goals
     * belong here; species-aware goals are installed after the constructor
     * assigns the species profile.
     */
    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
    }

    private void registerSpeciesGoals() {
        if (species == FaunaSpecies.REAPER_LEVIATHAN) {
            // The Reaper uses its own circling/grab state machine instead of the
            // generic melee goal, which otherwise pulls it straight into targets.
            targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
        } else if (isSkittish()) {
            goalSelector.addGoal(1, new AvoidEntityGoal<>(this, Player.class, 7.0F, 1.25D, 1.55D));
        } else if (species.aggressive()) {
            goalSelector.addGoal(1, new MeleeAttackGoal(this, species.movementSpeed(), true));
            targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
        }
        goalSelector.addGoal(2, new RandomSwimmingGoal(this, species.movementSpeed(), 45));
    }

    private boolean isSkittish() {
        return switch (species) {
            case PEEPER, BLADDERFISH, BOOMERANG, GARRYFISH, HOLEFISH, RABBIT_RAY,
                    HOVERFISH, EYEYE, HOOPFISH, SPADEFISH, REGINALD, SPINEFISH,
                    GHOSTRAY, CRIMSON_RAY, RED_EYEYE, MAGMARANG, SHUTTLEBUG -> true;
            default -> false;
        };
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;
        if (abilityCooldown > 0) abilityCooldown--;
        if (ambientActionCooldown > 0) ambientActionCooldown--;

        if (species == FaunaSpecies.REAPER_LEVIATHAN) {
            tickReaperLeviathan();
            return;
        }

        Player nearby = level().getNearestPlayer(this, 12.0D);
        LivingEntity target = getTarget();

        // Defensive species react to proximity, even when they do not hunt the player.
        if (species == FaunaSpecies.GASOPOD && nearby != null && distanceToSqr(nearby) < 49.0D
                && abilityCooldown == 0) {
            releaseGasCloud();
            return;
        }

        // Crashfish rush from their hiding place and detonate at close range.
        if (species == FaunaSpecies.CRASHFISH && target != null && target.isAlive()) {
            if (distanceToSqr(target) < 3.5D) {
                level().explode(this, getX(), getY(), getZ(), 2.2F, Level.ExplosionInteraction.NONE);
                discard();
                return;
            }
            if (distanceToSqr(target) < 225.0D) getNavigation().moveTo(target, species.movementSpeed() * 1.65D);
        }

        // Gasopod releases a defensive poison cloud.
        if (target != null && target.isAlive() && species == FaunaSpecies.GASOPOD
                && distanceToSqr(target) < 64.0D && abilityCooldown == 0) {
            releaseGasCloud();
            return;
        }

        // Ampeel discharges electricity at close range.
        if (target != null && target.isAlive() && species == FaunaSpecies.AMPEEL
                && distanceToSqr(target) < 9.0D && abilityCooldown == 0) {
            target.hurt(damageSources().mobAttack(this), 4.0F);
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 55, 1));
            target.knockback(0.8D, getX() - target.getX(), getZ() - target.getZ());
            abilityCooldown = 90;
            return;
        }

        // The Mesmer's luminous petals disorient a nearby target before it closes in.
        if (species == FaunaSpecies.MESMER && nearby != null && distanceToSqr(nearby) < 64.0D
                && abilityCooldown == 0) {
            nearby.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 1));
            nearby.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 35, 0));
            getNavigation().moveTo(nearby, species.movementSpeed() * 1.15D);
            abilityCooldown = 150;
            return;
        }

        // Warper displaces a nearby intruder, echoing its short-range teleport ability.
        if (species == FaunaSpecies.WARPER && nearby != null && distanceToSqr(nearby) < 100.0D
                && abilityCooldown == 0) {
            double angle = random.nextDouble() * Math.PI * 2.0D;
            double radius = 4.0D + random.nextDouble() * 3.0D;
            boolean moved = nearby.randomTeleport(
                    nearby.getX() + Math.cos(angle) * radius,
                    nearby.getY() + (random.nextDouble() - 0.5D) * 2.0D,
                    nearby.getZ() + Math.sin(angle) * radius,
                    true
            );
            if (moved) nearby.playSound(SoundEvents.CHORUS_FRUIT_TELEPORT, 0.8F, 1.0F);
            abilityCooldown = 240;
            return;
        }

        // Crabsquid emits an EMP-like pulse that briefly disrupts nearby explorers.
        if (species == FaunaSpecies.CRABSQUID && nearby != null && distanceToSqr(nearby) < 100.0D
                && abilityCooldown == 0) {
            for (Player player : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(8.0D))) {
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 65, 1));
                player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 25, 0));
            }
            nearby.playSound(SoundEvents.GENERIC_EXPLODE.value(), 0.45F, 0.7F);
            abilityCooldown = 220;
            return;
        }

        // Lava Dragon and Lava Lizard use a hot ranged strike rather than ordinary melee only.
        if ((species == FaunaSpecies.SEA_DRAGON_LEVIATHAN || species == FaunaSpecies.LAVA_LIZARD)
                && target != null && target.isAlive() && distanceToSqr(target) < 64.0D
                && abilityCooldown == 0) {
            target.setRemainingFireTicks((species == FaunaSpecies.SEA_DRAGON_LEVIATHAN ? 5 : 3) * 20);
            target.hurt(damageSources().mobAttack(this), species == FaunaSpecies.SEA_DRAGON_LEVIATHAN ? 6.0F : 3.0F);
            abilityCooldown = species == FaunaSpecies.SEA_DRAGON_LEVIATHAN ? 120 : 170;
            return;
        }

        // Bleeders and Lava Larvae latch on and drain a little health over time.
        if ((species == FaunaSpecies.BLEEDER || species == FaunaSpecies.LAVA_LARVA)
                && target != null && target.isAlive() && distanceToSqr(target) < 2.2D
                && abilityCooldown == 0) {
            target.hurt(damageSources().mobAttack(this), species == FaunaSpecies.BLEEDER ? 1.0F : 1.5F);
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 30, 0));
            abilityCooldown = species == FaunaSpecies.BLEEDER ? 25 : 55;
            return;
        }

        // Large territorial leviathans build momentum and knock a target away on impact.
        if ((species == FaunaSpecies.REAPER_LEVIATHAN || species == FaunaSpecies.GHOST_LEVIATHAN
                || species == FaunaSpecies.GHOST_LEVIATHAN_JUVENILE || species == FaunaSpecies.RIVER_PROWLER)
                && target != null && target.isAlive() && distanceToSqr(target) < 12.0D
                && abilityCooldown == 0) {
            target.knockback(species == FaunaSpecies.REAPER_LEVIATHAN ? 1.8D : 1.25D,
                    getX() - target.getX(), getZ() - target.getZ());
            abilityCooldown = 55;
        }

        // Sea Treaders defend themselves with a heavy stomp but do not hunt players.
        if (species == FaunaSpecies.SEA_TREADER && nearby != null && distanceToSqr(nearby) < 5.0D
                && ambientActionCooldown == 0) {
            nearby.knockback(1.3D, getX() - nearby.getX(), getZ() - nearby.getZ());
            ambientActionCooldown = 90;
        }

        // Cuddlefish actively keeps company at a respectful distance.
        if (species == FaunaSpecies.CUDDLEFISH && nearby != null && distanceToSqr(nearby) > 16.0D
                && distanceToSqr(nearby) < 256.0D && ambientActionCooldown == 0) {
            getNavigation().moveTo(nearby, 0.9D);
            ambientActionCooldown = 45;
        }

        // The Sea Emperor is peaceful and periodically restores nearby explorers.
        if (species == FaunaSpecies.SEA_EMPEROR_LEVIATHAN && nearby != null
                && distanceToSqr(nearby) < 100.0D && ambientActionCooldown == 0) {
            nearby.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 80, 0));
            ambientActionCooldown = 260;
        }
    }

    /**
     * Reaper-specific hunt cycle: acquire at long range, circle behind the
     * target, then perform a short grab. A ridden Seamoth is restrained and
     * damaged through its hull system instead of damaging the passenger.
     */
    private void tickReaperLeviathan() {
        if (reaperRoarCooldown > 0) reaperRoarCooldown--;

        LivingEntity target = getTarget();
        if (target == null || !target.isAlive()) {
            Player visibleTarget = level().getNearestPlayer(this, 75.0D);
            if (visibleTarget == null) {
                // Keep patrolling even when no player is nearby.
                entityData.set(REAPER_ANIMATION_STATE, (byte) 0);
                reaperAttackTicks = 0;
                if (reaperWanderCooldown > 0) reaperWanderCooldown--;
                if (reaperWanderCooldown == 0
                        && (getNavigation().isDone() || tickCount % 30 == 0)) {
                    double angle = random.nextDouble() * Math.PI * 2.0D;
                    double radius = 8.0D + random.nextDouble() * 18.0D;
                    double x = getX() + Math.cos(angle) * radius;
                    double z = getZ() + Math.sin(angle) * radius;
                    double y = getY() + (random.nextDouble() - 0.5D) * 8.0D;
                    getNavigation().moveTo(x, y, z,
                            Math.max(1.0D, species.movementSpeed() * 1.8D));
                    reaperWanderCooldown = 80 + random.nextInt(100);
                }
                return;
            }
            setTarget(visibleTarget);
            target = visibleTarget;
        }

        Entity prey = target.getVehicle() != null ? target.getVehicle() : target;
        double distanceSqr = distanceToSqr(prey);
        if (distanceSqr > 75.0D * 75.0D) {
            setTarget(null);
            entityData.set(REAPER_ANIMATION_STATE, (byte) 0);
            reaperAttackTicks = 0;
            return;
        }

        if (reaperRoarCooldown == 0) {
            playSound(SoundEvents.ELDER_GUARDIAN_AMBIENT, 3.5F, 0.62F);
            reaperRoarCooldown = 180;
        }

        if (reaperAttackTicks > 0) {
            entityData.set(REAPER_ANIMATION_STATE, (byte) 2);
            getNavigation().stop();
            reaperAttackTicks--;

            if (prey instanceof SeamothEntity seamoth) {
                seamoth.grabForTicks(reaperAttackTicks + 1);
                if (reaperAttackTicks > 0 && reaperAttackTicks % 20 == 0) {
                    seamoth.hurt(damageSources().mobAttack(this), 24.0F);
                }
            }

            if (reaperAttackTicks == 0) {
                abilityCooldown = 100;
                entityData.set(REAPER_ANIMATION_STATE, (byte) 0);
            }
            return;
        }

        if (distanceSqr < 100.0D && abilityCooldown == 0) {
            reaperAttackTicks = 100;
            entityData.set(REAPER_ANIMATION_STATE, (byte) 2);
            getNavigation().stop();
            if (prey instanceof SeamothEntity seamoth) {
                seamoth.grabForTicks(reaperAttackTicks);
            } else {
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 45, 2));
                target.hurt(damageSources().mobAttack(this), 12.0F);
                target.knockback(0.7D, getX() - target.getX(), getZ() - target.getZ());
            }
            return;
        }

        entityData.set(REAPER_ANIMATION_STATE, (byte) 1);
        if (distanceSqr > 400.0D) {
            Vec3 forward = new Vec3(prey.getLookAngle().x, 0.0D, prey.getLookAngle().z);
            if (forward.lengthSqr() < 1.0E-4D) {
                forward = new Vec3(0.0D, 0.0D, 1.0D);
            } else {
                forward = forward.normalize();
            }
            Vec3 lateral = new Vec3(-forward.z, 0.0D, forward.x);
            double side = reaperOrbitClockwise ? 1.0D : -1.0D;
            if (tickCount % 100 == 0) reaperOrbitClockwise = !reaperOrbitClockwise;
            Vec3 orbitPoint = prey.position()
                    .add(forward.scale(-12.0D))
                    .add(lateral.scale(side * 8.0D));
            if (tickCount % 12 == 0 || getNavigation().isDone()) {
                getNavigation().moveTo(orbitPoint.x, prey.getY() + 2.0D, orbitPoint.z, 1.45D);
            }
        } else {
            getNavigation().moveTo(prey, 1.6D);
        }
    }

    private void releaseGasCloud() {
        AreaEffectCloud cloud = new AreaEffectCloud(level(), getX(), getY(), getZ());
        cloud.setOwner(this);
        cloud.setRadius(3.0F);
        cloud.setDuration(100);
        cloud.setWaitTime(0);
        cloud.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0));
        level().addFreshEntity(cloud);
        abilityCooldown = 220;
    }

    public static AttributeSupplier.Builder createAttributes(FaunaSpecies species) {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, species.maxHealth())
                .add(Attributes.MOVEMENT_SPEED, species.movementSpeed())
                .add(Attributes.ATTACK_DAMAGE, Math.max(1.0F, species.damage()))
                .add(Attributes.FOLLOW_RANGE, species == FaunaSpecies.REAPER_LEVIATHAN ? 75.0D : 40.0D);
    }
}
