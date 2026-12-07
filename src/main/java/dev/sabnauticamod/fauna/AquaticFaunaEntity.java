package dev.sabnauticamod.fauna;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

/** Shared aquatic movement plus species-specific combat and defensive abilities. */
public final class AquaticFaunaEntity extends WaterAnimal {
    private final FaunaSpecies species;
    private int abilityCooldown;

    public AquaticFaunaEntity(EntityType<? extends WaterAnimal> type, Level level, FaunaSpecies species) {
        super(type, level);
        this.species = species;
    }

    public FaunaSpecies species() {
        return species;
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        if (species.aggressive()) {
            goalSelector.addGoal(1, new MeleeAttackGoal(this, species.movementSpeed(), true));
            targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
        }
        goalSelector.addGoal(2, new RandomSwimmingGoal(this, species.movementSpeed(), 45));
        goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(4, new RandomLookAroundGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;
        if (abilityCooldown > 0) abilityCooldown--;

        LivingEntity target = getTarget();
        if (target == null || !target.isAlive()) return;

        double distance = distanceToSqr(target);
        // Crashfish rush the threat and burst on contact.
        if (species == FaunaSpecies.CRASHFISH && distance < 3.2D) {
            level().explode(this, getX(), getY(), getZ(), 2.2F, Level.ExplosionInteraction.NONE);
            discard();
            return;
        }

        // Gasopods release a short-lived toxic cloud when a threat gets close.
        if (species == FaunaSpecies.GASOPOD && distance < 64.0D && abilityCooldown == 0) {
            AreaEffectCloud cloud = new AreaEffectCloud(level(), getX(), getY(), getZ());
            cloud.setOwner(this);
            cloud.setRadius(2.6F);
            cloud.setDuration(100);
            cloud.setWaitTime(0);
            cloud.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0));
            level().addFreshEntity(cloud);
            abilityCooldown = 220;
            return;
        }

        // Ampeels deliver a stronger electric strike at close range.
        if (species == FaunaSpecies.AMPEEL && distance < 6.25D && abilityCooldown == 0) {
            target.hurt(damageSources().mobAttack(this), 4.0F);
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 45, 1));
            abilityCooldown = 80;
            return;
        }

        // Bleeders stay close and drain health while attached to a nearby target.
        if (species == FaunaSpecies.BLEEDER && distance < 1.7D && abilityCooldown == 0) {
            target.hurt(damageSources().mobAttack(this), 1.0F);
            abilityCooldown = 25;
        }
    }

    public static AttributeSupplier.Builder createAttributes(FaunaSpecies species) {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, species.maxHealth())
                .add(Attributes.MOVEMENT_SPEED, species.movementSpeed())
                .add(Attributes.ATTACK_DAMAGE, Math.max(1.0F, species.damage()))
                .add(Attributes.FOLLOW_RANGE, 40.0D);
    }
}
