package dev.sabnauticamod.registry;

import dev.sabnauticamod.SubnauticaMod;
import dev.sabnauticamod.item.ScannerItem;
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
    }
}
