package net.stepan.behindyou.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import net.stepan.behindyou.BehindYouMod;

public final class ModItemIds {
    public static final ResourceKey<Item> SUMMONING_STAFF =
            ResourceKey.create(Registries.ITEM, BehindYouMod.id("summoning_staff"));

    private ModItemIds() {}
}
