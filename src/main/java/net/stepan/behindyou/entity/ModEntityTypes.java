package net.stepan.behindyou.entity;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public final class ModEntityTypes {
    public static final EntityType<ShadowEntity> SHADOW = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ModEntityTypeIds.SHADOW,
            EntityType.Builder.<ShadowEntity>of(ShadowEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(12)
                    .updateInterval(2)
                    .build(ModEntityTypeIds.SHADOW)
    );

    private ModEntityTypes() {}

    public static AttributeSupplier.Builder createShadowAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 1.0)
                .add(Attributes.MOVEMENT_SPEED, 0.0);
    }

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(SHADOW, createShadowAttributes());
    }
}
