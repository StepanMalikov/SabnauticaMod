package dev.sabnauticamod.fauna;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.Level;
/** Shared authoritative swimming and first-pass predator AI. */
public final class AquaticFaunaEntity extends WaterAnimal{
    private final FaunaSpecies species;
    public AquaticFaunaEntity(EntityType<? extends WaterAnimal> type,Level level,FaunaSpecies species){super(type,level);this.species=species;}
    public FaunaSpecies species(){return species;}
    @Override protected void registerGoals(){
        goalSelector.addGoal(0,new FloatGoal(this));
        if(species.aggressive()){goalSelector.addGoal(1,new MeleeAttackGoal(this,species.movementSpeed(),true));targetSelector.addGoal(1,new NearestAttackableTargetGoal<>(this,Player.class,true));}
        goalSelector.addGoal(2,new RandomSwimmingGoal(this,species.movementSpeed(),45));
        goalSelector.addGoal(3,new LookAtPlayerGoal(this,Player.class,8.0F));
        goalSelector.addGoal(4,new RandomLookAroundGoal(this));
    }
    public static AttributeSupplier.Builder createAttributes(FaunaSpecies s){return Mob.createMobAttributes().add(Attributes.MAX_HEALTH,s.maxHealth()).add(Attributes.MOVEMENT_SPEED,s.movementSpeed()).add(Attributes.ATTACK_DAMAGE,Math.max(1.0F,s.damage())).add(Attributes.FOLLOW_RANGE,40.0D);}
}
