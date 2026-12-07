package dev.sabnauticamod.registry;

import dev.sabnauticamod.SubnauticaMod;
import dev.sabnauticamod.item.ScannerItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Deferred item registry for Subnautica technology and equipment.
 */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SubnauticaMod.MOD_ID);

    public static final DeferredItem<ScannerItem> SCANNER = ITEMS.register(
            "scanner",
            () -> new ScannerItem(new net.minecraft.world.item.Item.Properties())
    );

    public static final DeferredItem<BlockItem> CREEPVINE = ITEMS.registerSimpleBlockItem("creepvine", ModBlocks.CREEPVINE);
    public static final DeferredItem<BlockItem> ACID_MUSHROOM = ITEMS.registerSimpleBlockItem("acid_mushroom", ModBlocks.ACID_MUSHROOM);
    public static final DeferredItem<BlockItem> JELLYSHROOM = ITEMS.registerSimpleBlockItem("jellyshroom", ModBlocks.JELLYSHROOM);
    public static final DeferredItem<BlockItem> BULB_BUSH = ITEMS.registerSimpleBlockItem("bulb_bush", ModBlocks.BULB_BUSH);
    public static final DeferredItem<BlockItem> BLOODVINE = ITEMS.registerSimpleBlockItem("bloodvine", ModBlocks.BLOODVINE);
    public static final DeferredItem<BlockItem> GEL_SACK = ITEMS.registerSimpleBlockItem("gel_sack", ModBlocks.GEL_SACK);
    public static final DeferredItem<BlockItem> GHOST_WEED = ITEMS.registerSimpleBlockItem("ghost_weed", ModBlocks.GHOST_WEED);
    public static final DeferredItem<BlockItem> SEA_CROWN = ITEMS.registerSimpleBlockItem("sea_crown", ModBlocks.SEA_CROWN);
    public static final DeferredItem<BlockItem> PURPLE_PINECONE = ITEMS.registerSimpleBlockItem("purple_pinecone", ModBlocks.PURPLE_PINECONE);

    private ModItems() {
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        modEventBus.addListener(ModItems::addToCreativeTab);
    }

    private static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(SCANNER.get());
        }
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(CREEPVINE.get());
            event.accept(ACID_MUSHROOM.get());
            event.accept(JELLYSHROOM.get());
            event.accept(BULB_BUSH.get());
            event.accept(BLOODVINE.get());
            event.accept(GEL_SACK.get());
            event.accept(GHOST_WEED.get());
            event.accept(SEA_CROWN.get());
            event.accept(PURPLE_PINECONE.get());
        }
    }
}
