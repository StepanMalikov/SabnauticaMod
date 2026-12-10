package net.stepan.behindyou.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public final class ModItems {
    public static final Item SUMMONING_STAFF = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.SUMMONING_STAFF,
            new Item(new Item.Properties().setId(ModItemIds.SUMMONING_STAFF).stacksTo(1).rarity(Rarity.EPIC))
    );

    private ModItems() {}

    public static void initialize() {
        // Static initialization registers the staff.
    }
}
