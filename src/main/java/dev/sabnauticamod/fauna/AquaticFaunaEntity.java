package dev.sabnauticamod.fauna;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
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
    private final FaunaSpecies species;
    private int abilityCooldown;
    private int ambientActionCooldown;

    public AquaticFaunaEntity(EntityType<? extends WaterAnimal> type, Level level, FaunaSpecies species) {
        super(type, level);
        this.species = species;
        registerSpeciesGoals();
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
        if (isSkittish()) {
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
                .add(Attributes.FOLLOW_RANGE, 40.0D);
    }
}
