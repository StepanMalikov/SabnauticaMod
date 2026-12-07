package dev.sabnauticamod.registry;

import dev.sabnauticamod.SubnauticaMod;
import dev.sabnauticamod.item.ScannerItem;
import dev.sabnauticamod.item.SeamothItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Item registry for Subnautica equipment and the full crater flora catalogue. */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SubnauticaMod.MOD_ID);
    public static final DeferredItem<ScannerItem> SCANNER = ITEMS.register(
            "scanner", () -> new ScannerItem(new net.minecraft.world.item.Item.Properties()));
    public static final DeferredItem<SeamothItem> SEAMOTH = ITEMS.register(
            "seamoth", () -> new SeamothItem(new net.minecraft.world.item.Item.Properties().stacksTo(1)));
    public static final DeferredItem<BlockItem> CREEPVINE = ITEMS.registerSimpleBlockItem("creepvine", ModBlocks.CREEPVINE);
    public static final DeferredItem<BlockItem> ACID_MUSHROOM = ITEMS.registerSimpleBlockItem("acid_mushroom", ModBlocks.ACID_MUSHROOM);
    public static final DeferredItem<BlockItem> JELLYSHROOM = ITEMS.registerSimpleBlockItem("jellyshroom", ModBlocks.JELLYSHROOM);
    public static final DeferredItem<BlockItem> BULB_BUSH = ITEMS.registerSimpleBlockItem("bulb_bush", ModBlocks.BULB_BUSH);
    public static final DeferredItem<BlockItem> BLOODVINE = ITEMS.registerSimpleBlockItem("bloodvine", ModBlocks.BLOODVINE);
    public static final DeferredItem<BlockItem> GEL_SACK = ITEMS.registerSimpleBlockItem("gel_sack", ModBlocks.GEL_SACK);
    public static final DeferredItem<BlockItem> GHOST_WEED = ITEMS.registerSimpleBlockItem("ghost_weed", ModBlocks.GHOST_WEED);
    public static final DeferredItem<BlockItem> SEA_CROWN = ITEMS.registerSimpleBlockItem("sea_crown", ModBlocks.SEA_CROWN);
    public static final DeferredItem<BlockItem> PURPLE_PINECONE = ITEMS.registerSimpleBlockItem("purple_pinecone", ModBlocks.PURPLE_PINECONE);
    public static final DeferredItem<BlockItem> DEEP_SHROOM = ITEMS.registerSimpleBlockItem("deep_shroom", ModBlocks.DEEP_SHROOM);
    public static final DeferredItem<BlockItem> BLOODROOT = ITEMS.registerSimpleBlockItem("bloodroot", ModBlocks.BLOODROOT);
    public static final DeferredItem<BlockItem> EYE_STALK = ITEMS.registerSimpleBlockItem("eye_stalk", ModBlocks.EYE_STALK);
    public static final DeferredItem<BlockItem> MEMBRAIN_TREE = ITEMS.registerSimpleBlockItem("membrain_tree", ModBlocks.MEMBRAIN_TREE);
    public static final DeferredItem<BlockItem> WRITHING_WEED = ITEMS.registerSimpleBlockItem("writhing_weed", ModBlocks.WRITHING_WEED);
    public static final DeferredItem<BlockItem> PYGMY_FAN = ITEMS.registerSimpleBlockItem("pygmy_fan", ModBlocks.PYGMY_FAN);
    public static final DeferredItem<BlockItem> BLUE_PALM = ITEMS.registerSimpleBlockItem("blue_palm", ModBlocks.BLUE_PALM);
    public static final DeferredItem<BlockItem> BULBO_TREE = ITEMS.registerSimpleBlockItem("bulbo_tree", ModBlocks.BULBO_TREE);
    public static final DeferredItem<BlockItem> CAVE_BUSH = ITEMS.registerSimpleBlockItem("cave_bush", ModBlocks.CAVE_BUSH);
    public static final DeferredItem<BlockItem> CHINESE_POTATO_PLANT = ITEMS.registerSimpleBlockItem("chinese_potato_plant", ModBlocks.CHINESE_POTATO_PLANT);
    public static final DeferredItem<BlockItem> FERN_PALM = ITEMS.registerSimpleBlockItem("fern_palm", ModBlocks.FERN_PALM);
    public static final DeferredItem<BlockItem> FURLED_PAPYRUS = ITEMS.registerSimpleBlockItem("furled_papyrus", ModBlocks.FURLED_PAPYRUS);
    public static final DeferredItem<BlockItem> GABES_FEATHER = ITEMS.registerSimpleBlockItem("gabes_feather", ModBlocks.GABES_FEATHER);
    public static final DeferredItem<BlockItem> GRUB_BASKET = ITEMS.registerSimpleBlockItem("grub_basket", ModBlocks.GRUB_BASKET);
    public static final DeferredItem<BlockItem> JAFFA_CUP = ITEMS.registerSimpleBlockItem("jaffa_cup", ModBlocks.JAFFA_CUP);
    public static final DeferredItem<BlockItem> LANTERN_TREE = ITEMS.registerSimpleBlockItem("lantern_tree", ModBlocks.LANTERN_TREE);
    public static final DeferredItem<BlockItem> MARBLEMELON_PLANT = ITEMS.registerSimpleBlockItem("marblemelon_plant", ModBlocks.MARBLEMELON_PLANT);
    public static final DeferredItem<BlockItem> MING_PLANT = ITEMS.registerSimpleBlockItem("ming_plant", ModBlocks.MING_PLANT);
    public static final DeferredItem<BlockItem> PINK_CAP = ITEMS.registerSimpleBlockItem("pink_cap", ModBlocks.PINK_CAP);
    public static final DeferredItem<BlockItem> REDWORT = ITEMS.registerSimpleBlockItem("redwort", ModBlocks.REDWORT);
    public static final DeferredItem<BlockItem> REGRESS_SHELL = ITEMS.registerSimpleBlockItem("regress_shell", ModBlocks.REGRESS_SHELL);
    public static final DeferredItem<BlockItem> ROUGE_CRADLE = ITEMS.registerSimpleBlockItem("rouge_cradle", ModBlocks.ROUGE_CRADLE);
    public static final DeferredItem<BlockItem> SPECKLED_RATTLER = ITEMS.registerSimpleBlockItem("speckled_rattler", ModBlocks.SPECKLED_RATTLER);
    public static final DeferredItem<BlockItem> SPIKED_HORN_GRASS = ITEMS.registerSimpleBlockItem("spiked_horn_grass", ModBlocks.SPIKED_HORN_GRASS);
    public static final DeferredItem<BlockItem> SPOTTED_DOCKLEAF = ITEMS.registerSimpleBlockItem("spotted_dockleaf", ModBlocks.SPOTTED_DOCKLEAF);
    public static final DeferredItem<BlockItem> SULFUR_PLANT = ITEMS.registerSimpleBlockItem("sulfur_plant", ModBlocks.SULFUR_PLANT);
    public static final DeferredItem<BlockItem> VEINED_NETTLE = ITEMS.registerSimpleBlockItem("veined_nettle", ModBlocks.VEINED_NETTLE);
    public static final DeferredItem<BlockItem> VIOLET_BEAU = ITEMS.registerSimpleBlockItem("violet_beau", ModBlocks.VIOLET_BEAU);
    public static final DeferredItem<BlockItem> VOXEL_SHRUB = ITEMS.registerSimpleBlockItem("voxel_shrub", ModBlocks.VOXEL_SHRUB);
    public static final DeferredItem<BlockItem> ANCHOR_PODS = ITEMS.registerSimpleBlockItem("anchor_pods", ModBlocks.ANCHOR_PODS);
    public static final DeferredItem<BlockItem> BLOOD_GRASS = ITEMS.registerSimpleBlockItem("blood_grass", ModBlocks.BLOOD_GRASS);
    public static final DeferredItem<BlockItem> BRINE_LILY = ITEMS.registerSimpleBlockItem("brine_lily", ModBlocks.BRINE_LILY);
    public static final DeferredItem<BlockItem> CRAB_CLAW_KELP = ITEMS.registerSimpleBlockItem("crab_claw_kelp", ModBlocks.CRAB_CLAW_KELP);
    public static final DeferredItem<BlockItem> GIANT_COVE_TREE = ITEMS.registerSimpleBlockItem("giant_cove_tree", ModBlocks.GIANT_COVE_TREE);
    public static final DeferredItem<BlockItem> TREE_LEECH = ITEMS.registerSimpleBlockItem("tree_leech", ModBlocks.TREE_LEECH);
    public static final DeferredItem<BlockItem> DROOPING_STINGERS = ITEMS.registerSimpleBlockItem("drooping_stingers", ModBlocks.DROOPING_STINGERS);
    public static final DeferredItem<BlockItem> TIGER_PLANT = ITEMS.registerSimpleBlockItem("tiger_plant", ModBlocks.TIGER_PLANT);
    public static final DeferredItem<BlockItem> GRUE_CLUSTER = ITEMS.registerSimpleBlockItem("grue_cluster", ModBlocks.GRUE_CLUSTER);
    public static final DeferredItem<BlockItem> JORDIS_TUNG = ITEMS.registerSimpleBlockItem("jordis_tung", ModBlocks.JORDIS_TUNG);
    public static final DeferredItem<BlockItem> SPOTTED_REEDS = ITEMS.registerSimpleBlockItem("spotted_reeds", ModBlocks.SPOTTED_REEDS);
    public static final DeferredItem<BlockItem> TREESPAWN = ITEMS.registerSimpleBlockItem("treespawn", ModBlocks.TREESPAWN);

    public static final DeferredItem<BlockItem> SAFE_SHALLOWS_FLOOR = ITEMS.registerSimpleBlockItem("safe_shallows_floor", ModBlocks.SAFE_SHALLOWS_FLOOR);
    public static final DeferredItem<BlockItem> KELP_FOREST_FLOOR = ITEMS.registerSimpleBlockItem("kelp_forest_floor", ModBlocks.KELP_FOREST_FLOOR);
    public static final DeferredItem<BlockItem> GRASSY_PLATEAUS_FLOOR = ITEMS.registerSimpleBlockItem("grassy_plateaus_floor", ModBlocks.GRASSY_PLATEAUS_FLOOR);
    public static final DeferredItem<BlockItem> MUSHROOM_FOREST_FLOOR = ITEMS.registerSimpleBlockItem("mushroom_forest_floor", ModBlocks.MUSHROOM_FOREST_FLOOR);
    public static final DeferredItem<BlockItem> NORTHEASTERN_MUSHROOM_FOREST_FLOOR = ITEMS.registerSimpleBlockItem("northeastern_mushroom_forest_floor", ModBlocks.NORTHEASTERN_MUSHROOM_FOREST_FLOOR);
    public static final DeferredItem<BlockItem> SPARSE_REEF_FLOOR = ITEMS.registerSimpleBlockItem("sparse_reef_floor", ModBlocks.SPARSE_REEF_FLOOR);
    public static final DeferredItem<BlockItem> GRAND_REEF_FLOOR = ITEMS.registerSimpleBlockItem("grand_reef_floor", ModBlocks.GRAND_REEF_FLOOR);
    public static final DeferredItem<BlockItem> DUNES_FLOOR = ITEMS.registerSimpleBlockItem("dunes_floor", ModBlocks.DUNES_FLOOR);
    public static final DeferredItem<BlockItem> CRASH_ZONE_FLOOR = ITEMS.registerSimpleBlockItem("crash_zone_floor", ModBlocks.CRASH_ZONE_FLOOR);
    public static final DeferredItem<BlockItem> JELLYSHROOM_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("jellyshroom_caves_floor", ModBlocks.JELLYSHROOM_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> LOST_RIVER_FLOOR = ITEMS.registerSimpleBlockItem("lost_river_floor", ModBlocks.LOST_RIVER_FLOOR);
    public static final DeferredItem<BlockItem> INACTIVE_LAVA_ZONE_FLOOR = ITEMS.registerSimpleBlockItem("inactive_lava_zone_floor", ModBlocks.INACTIVE_LAVA_ZONE_FLOOR);
    public static final DeferredItem<BlockItem> BULB_ZONE_FLOOR = ITEMS.registerSimpleBlockItem("bulb_zone_floor", ModBlocks.BULB_ZONE_FLOOR);
    public static final DeferredItem<BlockItem> MOUNTAINS_FLOOR = ITEMS.registerSimpleBlockItem("mountains_floor", ModBlocks.MOUNTAINS_FLOOR);
    public static final DeferredItem<BlockItem> UNDERWATER_ISLANDS_FLOOR = ITEMS.registerSimpleBlockItem("underwater_islands_floor", ModBlocks.UNDERWATER_ISLANDS_FLOOR);
    public static final DeferredItem<BlockItem> SEA_TREADERS_PATH_FLOOR = ITEMS.registerSimpleBlockItem("sea_treaders_path_floor", ModBlocks.SEA_TREADERS_PATH_FLOOR);
    public static final DeferredItem<BlockItem> CRAG_FIELD_FLOOR = ITEMS.registerSimpleBlockItem("crag_field_floor", ModBlocks.CRAG_FIELD_FLOOR);
    public static final DeferredItem<BlockItem> DEEP_GRAND_REEF_FLOOR = ITEMS.registerSimpleBlockItem("deep_grand_reef_floor", ModBlocks.DEEP_GRAND_REEF_FLOOR);
    public static final DeferredItem<BlockItem> NORTHERN_BLOOD_KELP_FLOOR = ITEMS.registerSimpleBlockItem("northern_blood_kelp_floor", ModBlocks.NORTHERN_BLOOD_KELP_FLOOR);
    public static final DeferredItem<BlockItem> BLOOD_KELP_TRENCH_FLOOR = ITEMS.registerSimpleBlockItem("blood_kelp_trench_floor", ModBlocks.BLOOD_KELP_TRENCH_FLOOR);
    public static final DeferredItem<BlockItem> DEEP_SPARSE_REEF_FLOOR = ITEMS.registerSimpleBlockItem("deep_sparse_reef_floor", ModBlocks.DEEP_SPARSE_REEF_FLOOR);
    public static final DeferredItem<BlockItem> CRASH_ZONE_MESAS_FLOOR = ITEMS.registerSimpleBlockItem("crash_zone_mesas_floor", ModBlocks.CRASH_ZONE_MESAS_FLOOR);
    public static final DeferredItem<BlockItem> FLOATING_ISLAND_SOIL = ITEMS.registerSimpleBlockItem("floating_island_soil", ModBlocks.FLOATING_ISLAND_SOIL);
    public static final DeferredItem<BlockItem> MOUNTAIN_ISLAND_SOIL = ITEMS.registerSimpleBlockItem("mountain_island_soil", ModBlocks.MOUNTAIN_ISLAND_SOIL);
    public static final DeferredItem<BlockItem> CRATER_EDGE_FLOOR = ITEMS.registerSimpleBlockItem("crater_edge_floor", ModBlocks.CRATER_EDGE_FLOOR);
    public static final DeferredItem<BlockItem> KELP_FOREST_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("kelp_forest_caves_floor", ModBlocks.KELP_FOREST_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> MUSHROOM_FOREST_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("mushroom_forest_caves_floor", ModBlocks.MUSHROOM_FOREST_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> SAFE_SHALLOWS_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("safe_shallows_caves_floor", ModBlocks.SAFE_SHALLOWS_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> GRASSY_PLATEAUS_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("grassy_plateaus_caves_floor", ModBlocks.GRASSY_PLATEAUS_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> SEA_TREADERS_TUNNEL_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("sea_treaders_tunnel_caves_floor", ModBlocks.SEA_TREADERS_TUNNEL_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> UNDERWATER_ISLANDS_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("underwater_islands_caves_floor", ModBlocks.UNDERWATER_ISLANDS_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> MOUNTAINS_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("mountains_caves_floor", ModBlocks.MOUNTAINS_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> BULB_ZONE_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("bulb_zone_caves_floor", ModBlocks.BULB_ZONE_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> GRAND_REEF_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("grand_reef_caves_floor", ModBlocks.GRAND_REEF_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> DUNES_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("dunes_caves_floor", ModBlocks.DUNES_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> BLOOD_KELP_CAVES_FLOOR = ITEMS.registerSimpleBlockItem("blood_kelp_caves_floor", ModBlocks.BLOOD_KELP_CAVES_FLOOR);
    public static final DeferredItem<BlockItem> LAVA_LAKES_FLOOR = ITEMS.registerSimpleBlockItem("lava_lakes_floor", ModBlocks.LAVA_LAKES_FLOOR);

    private static final java.util.List<DeferredItem<BlockItem>> BIOME_SUBSTRATE_ITEMS = java.util.List.of(
            SAFE_SHALLOWS_FLOOR,
            KELP_FOREST_FLOOR,
            GRASSY_PLATEAUS_FLOOR,
            MUSHROOM_FOREST_FLOOR,
            NORTHEASTERN_MUSHROOM_FOREST_FLOOR,
            SPARSE_REEF_FLOOR,
            GRAND_REEF_FLOOR,
            DUNES_FLOOR,
            CRASH_ZONE_FLOOR,
            JELLYSHROOM_CAVES_FLOOR,
            LOST_RIVER_FLOOR,
            INACTIVE_LAVA_ZONE_FLOOR,
            BULB_ZONE_FLOOR,
            MOUNTAINS_FLOOR,
            UNDERWATER_ISLANDS_FLOOR,
            SEA_TREADERS_PATH_FLOOR,
            CRAG_FIELD_FLOOR,
            DEEP_GRAND_REEF_FLOOR,
            NORTHERN_BLOOD_KELP_FLOOR,
            BLOOD_KELP_TRENCH_FLOOR,
            DEEP_SPARSE_REEF_FLOOR,
            CRASH_ZONE_MESAS_FLOOR,
            FLOATING_ISLAND_SOIL,
            MOUNTAIN_ISLAND_SOIL,
            CRATER_EDGE_FLOOR,
            KELP_FOREST_CAVES_FLOOR,
            MUSHROOM_FOREST_CAVES_FLOOR,
            SAFE_SHALLOWS_CAVES_FLOOR,
            GRASSY_PLATEAUS_CAVES_FLOOR,
            SEA_TREADERS_TUNNEL_CAVES_FLOOR,
            UNDERWATER_ISLANDS_CAVES_FLOOR,
            MOUNTAINS_CAVES_FLOOR,
            BULB_ZONE_CAVES_FLOOR,
            GRAND_REEF_CAVES_FLOOR,
            DUNES_CAVES_FLOOR,
            BLOOD_KELP_CAVES_FLOOR,
            LAVA_LAKES_FLOOR
    );

    private ModItems() {}
    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        modEventBus.addListener(ModItems::addToCreativeTab);
    }
    private static void addToCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(SCANNER.get());
            event.accept(SEAMOTH.get());
        }
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            for (DeferredItem<BlockItem> item : BIOME_SUBSTRATE_ITEMS) event.accept(item.get());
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
            event.accept(DEEP_SHROOM.get());
            event.accept(BLOODROOT.get());
            event.accept(EYE_STALK.get());
            event.accept(MEMBRAIN_TREE.get());
            event.accept(WRITHING_WEED.get());
            event.accept(PYGMY_FAN.get());
            event.accept(BLUE_PALM.get());
            event.accept(BULBO_TREE.get());
            event.accept(CAVE_BUSH.get());
            event.accept(CHINESE_POTATO_PLANT.get());
            event.accept(FERN_PALM.get());
            event.accept(FURLED_PAPYRUS.get());
            event.accept(GABES_FEATHER.get());
            event.accept(GRUB_BASKET.get());
            event.accept(JAFFA_CUP.get());
            event.accept(LANTERN_TREE.get());
            event.accept(MARBLEMELON_PLANT.get());
            event.accept(MING_PLANT.get());
            event.accept(PINK_CAP.get());
            event.accept(REDWORT.get());
            event.accept(REGRESS_SHELL.get());
            event.accept(ROUGE_CRADLE.get());
            event.accept(SPECKLED_RATTLER.get());
            event.accept(SPIKED_HORN_GRASS.get());
            event.accept(SPOTTED_DOCKLEAF.get());
            event.accept(SULFUR_PLANT.get());
            event.accept(VEINED_NETTLE.get());
            event.accept(VIOLET_BEAU.get());
            event.accept(VOXEL_SHRUB.get());
            event.accept(ANCHOR_PODS.get());
            event.accept(BLOOD_GRASS.get());
            event.accept(BRINE_LILY.get());
            event.accept(CRAB_CLAW_KELP.get());
            event.accept(GIANT_COVE_TREE.get());
            event.accept(TREE_LEECH.get());
            event.accept(DROOPING_STINGERS.get());
            event.accept(TIGER_PLANT.get());
            event.accept(GRUE_CLUSTER.get());
            event.accept(JORDIS_TUNG.get());
            event.accept(SPOTTED_REEDS.get());
            event.accept(TREESPAWN.get());
        }
    }
}
