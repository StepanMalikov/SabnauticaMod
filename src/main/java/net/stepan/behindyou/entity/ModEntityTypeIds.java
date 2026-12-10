package net.stepan.behindyou.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

import net.stepan.behindyou.BehindYouMod;

public final class ModEntityTypeIds {
    public static final ResourceKey<EntityType<?>> SHADOW =
            ResourceKey.create(Registries.ENTITY_TYPE, BehindYouMod.id("shadow"));

    private ModEntityTypeIds() {}
}
