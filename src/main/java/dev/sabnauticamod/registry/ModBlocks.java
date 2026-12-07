package dev.sabnauticamod.registry;

import dev.sabnauticamod.SubnauticaMod;
import dev.sabnauticamod.block.WaterloggedPlantBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

/** Dedicated placeable blocks for the known flora of the 4546B crater. */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(SubnauticaMod.MOD_ID);
    public static final DeferredBlock<Block> CREEPVINE = plant("creepvine");
    public static final DeferredBlock<Block> CREEPVINE_FROND = plant("creepvine_frond");
    public static final DeferredBlock<Block> CREEPVINE_SEED_CLUSTER = plant("creepvine_seed_cluster");
    public static final DeferredBlock<Block> ACID_MUSHROOM = plant("acid_mushroom");
    public static final DeferredBlock<Block> JELLYSHROOM = plant("jellyshroom");
    public static final DeferredBlock<Block> BULB_BUSH = plant("bulb_bush");
    public static final DeferredBlock<Block> BLOODVINE = plant("bloodvine");
    public static final DeferredBlock<Block> GEL_SACK = plant("gel_sack");
    public static final DeferredBlock<Block> GHOST_WEED = plant("ghost_weed");
    public static final DeferredBlock<Block> SEA_CROWN = plant("sea_crown");
    public static final DeferredBlock<Block> PURPLE_PINECONE = plant("purple_pinecone");
    public static final DeferredBlock<Block> DEEP_SHROOM = plant("deep_shroom");
    public static final DeferredBlock<Block> BLOODROOT = plant("bloodroot");
    public static final DeferredBlock<Block> EYE_STALK = plant("eye_stalk");
    public static final DeferredBlock<Block> MEMBRAIN_TREE = plant("membrain_tree");
    public static final DeferredBlock<Block> WRITHING_WEED = plant("writhing_weed");
    public static final DeferredBlock<Block> PYGMY_FAN = plant("pygmy_fan");
    public static final DeferredBlock<Block> BLUE_PALM = plant("blue_palm");
    public static final DeferredBlock<Block> BULBO_TREE = plant("bulbo_tree");
    public static final DeferredBlock<Block> CAVE_BUSH = plant("cave_bush");
    public static final DeferredBlock<Block> CHINESE_POTATO_PLANT = plant("chinese_potato_plant");
    public static final DeferredBlock<Block> FERN_PALM = plant("fern_palm");
    public static final DeferredBlock<Block> FURLED_PAPYRUS = plant("furled_papyrus");
    public static final DeferredBlock<Block> GABES_FEATHER = plant("gabes_feather");
    public static final DeferredBlock<Block> GRUB_BASKET = plant("grub_basket");
    public static final DeferredBlock<Block> JAFFA_CUP = plant("jaffa_cup");
    public static final DeferredBlock<Block> LANTERN_TREE = plant("lantern_tree");
    public static final DeferredBlock<Block> MARBLEMELON_PLANT = plant("marblemelon_plant");
    public static final DeferredBlock<Block> MING_PLANT = plant("ming_plant");
    public static final DeferredBlock<Block> PINK_CAP = plant("pink_cap");
    public static final DeferredBlock<Block> REDWORT = plant("redwort");
    public static final DeferredBlock<Block> REGRESS_SHELL = plant("regress_shell");
    public static final DeferredBlock<Block> ROUGE_CRADLE = plant("rouge_cradle");
    public static final DeferredBlock<Block> SPECKLED_RATTLER = plant("speckled_rattler");
    public static final DeferredBlock<Block> SPIKED_HORN_GRASS = plant("spiked_horn_grass");
    public static final DeferredBlock<Block> SPOTTED_DOCKLEAF = plant("spotted_dockleaf");
    public static final DeferredBlock<Block> SULFUR_PLANT = plant("sulfur_plant");
    public static final DeferredBlock<Block> VEINED_NETTLE = plant("veined_nettle");
    public static final DeferredBlock<Block> VIOLET_BEAU = plant("violet_beau");
    public static final DeferredBlock<Block> VOXEL_SHRUB = plant("voxel_shrub");
    public static final DeferredBlock<Block> ANCHOR_PODS = plant("anchor_pods");
    public static final DeferredBlock<Block> BLOOD_GRASS = plant("blood_grass");
    public static final DeferredBlock<Block> BRINE_LILY = plant("brine_lily");
    public static final DeferredBlock<Block> CRAB_CLAW_KELP = plant("crab_claw_kelp");
    public static final DeferredBlock<Block> GIANT_COVE_TREE = plant("giant_cove_tree");
    public static final DeferredBlock<Block> TREE_LEECH = plant("tree_leech");
    public static final DeferredBlock<Block> DROOPING_STINGERS = plant("drooping_stingers");
    public static final DeferredBlock<Block> TIGER_PLANT = plant("tiger_plant");
    public static final DeferredBlock<Block> GRUE_CLUSTER = plant("grue_cluster");
    public static final DeferredBlock<Block> JORDIS_TUNG = plant("jordis_tung");
    public static final DeferredBlock<Block> SPOTTED_REEDS = plant("spotted_reeds");
    public static final DeferredBlock<Block> TREESPAWN = plant("treespawn");

    public static final DeferredBlock<Block> SAFE_SHALLOWS_FLOOR = substrate("safe_shallows_floor");
    public static final DeferredBlock<Block> KELP_FOREST_FLOOR = substrate("kelp_forest_floor");
    public static final DeferredBlock<Block> GRASSY_PLATEAUS_FLOOR = substrate("grassy_plateaus_floor");
    public static final DeferredBlock<Block> MUSHROOM_FOREST_FLOOR = substrate("mushroom_forest_floor");
    public static final DeferredBlock<Block> NORTHEASTERN_MUSHROOM_FOREST_FLOOR = substrate("northeastern_mushroom_forest_floor");
    public static final DeferredBlock<Block> SPARSE_REEF_FLOOR = substrate("sparse_reef_floor");
    public static final DeferredBlock<Block> GRAND_REEF_FLOOR = substrate("grand_reef_floor");
    public static final DeferredBlock<Block> DUNES_FLOOR = substrate("dunes_floor");
    public static final DeferredBlock<Block> CRASH_ZONE_FLOOR = substrate("crash_zone_floor");
    public static final DeferredBlock<Block> JELLYSHROOM_CAVES_FLOOR = substrate("jellyshroom_caves_floor");
    public static final DeferredBlock<Block> LOST_RIVER_FLOOR = substrate("lost_river_floor");
    public static final DeferredBlock<Block> INACTIVE_LAVA_ZONE_FLOOR = substrate("inactive_lava_zone_floor");
    public static final DeferredBlock<Block> BULB_ZONE_FLOOR = substrate("bulb_zone_floor");
    public static final DeferredBlock<Block> MOUNTAINS_FLOOR = substrate("mountains_floor");
    public static final DeferredBlock<Block> UNDERWATER_ISLANDS_FLOOR = substrate("underwater_islands_floor");
    public static final DeferredBlock<Block> SEA_TREADERS_PATH_FLOOR = substrate("sea_treaders_path_floor");
    public static final DeferredBlock<Block> CRAG_FIELD_FLOOR = substrate("crag_field_floor");
    public static final DeferredBlock<Block> DEEP_GRAND_REEF_FLOOR = substrate("deep_grand_reef_floor");
    public static final DeferredBlock<Block> NORTHERN_BLOOD_KELP_FLOOR = substrate("northern_blood_kelp_floor");
    public static final DeferredBlock<Block> BLOOD_KELP_TRENCH_FLOOR = substrate("blood_kelp_trench_floor");
    public static final DeferredBlock<Block> DEEP_SPARSE_REEF_FLOOR = substrate("deep_sparse_reef_floor");
    public static final DeferredBlock<Block> CRASH_ZONE_MESAS_FLOOR = substrate("crash_zone_mesas_floor");
    public static final DeferredBlock<Block> FLOATING_ISLAND_SOIL = substrate("floating_island_soil");
    public static final DeferredBlock<Block> MOUNTAIN_ISLAND_SOIL = substrate("mountain_island_soil");
    public static final DeferredBlock<Block> CRATER_EDGE_FLOOR = substrate("crater_edge_floor");
    public static final DeferredBlock<Block> KELP_FOREST_CAVES_FLOOR = substrate("kelp_forest_caves_floor");
    public static final DeferredBlock<Block> MUSHROOM_FOREST_CAVES_FLOOR = substrate("mushroom_forest_caves_floor");
    public static final DeferredBlock<Block> SAFE_SHALLOWS_CAVES_FLOOR = substrate("safe_shallows_caves_floor");
    public static final DeferredBlock<Block> GRASSY_PLATEAUS_CAVES_FLOOR = substrate("grassy_plateaus_caves_floor");
    public static final DeferredBlock<Block> SEA_TREADERS_TUNNEL_CAVES_FLOOR = substrate("sea_treaders_tunnel_caves_floor");
    public static final DeferredBlock<Block> UNDERWATER_ISLANDS_CAVES_FLOOR = substrate("underwater_islands_caves_floor");
    public static final DeferredBlock<Block> MOUNTAINS_CAVES_FLOOR = substrate("mountains_caves_floor");
    public static final DeferredBlock<Block> BULB_ZONE_CAVES_FLOOR = substrate("bulb_zone_caves_floor");
    public static final DeferredBlock<Block> GRAND_REEF_CAVES_FLOOR = substrate("grand_reef_caves_floor");
    public static final DeferredBlock<Block> DUNES_CAVES_FLOOR = substrate("dunes_caves_floor");
    public static final DeferredBlock<Block> BLOOD_KELP_CAVES_FLOOR = substrate("blood_kelp_caves_floor");
    public static final DeferredBlock<Block> LAVA_LAKES_FLOOR = substrate("lava_lakes_floor");

    private ModBlocks() {}
    private static DeferredBlock<Block> substrate(String name) {
        return BLOCKS.register(name, () -> new Block(BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE).strength(1.8F, 6.0F)
                .sound(SoundType.STONE).requiresCorrectToolForDrops()));
    }

    private static DeferredBlock<Block> plant(String name) {
        return BLOCKS.register(name, () -> new WaterloggedPlantBlock(BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT).noCollission().instabreak()
                .sound(SoundType.GRASS).noOcclusion()
                .lightLevel(state -> switch (name) {
                    case "creepvine_seed_cluster" -> 10;
                    case "bulb_bush" -> 5;
                    case "gel_sack", "sea_crown" -> 3;
                    default -> 0;
                })));
    }
    public static void register(IEventBus modEventBus) { BLOCKS.register(modEventBus); }
}
