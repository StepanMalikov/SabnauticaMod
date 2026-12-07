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

    private ModBlocks() {}
    private static DeferredBlock<Block> plant(String name) {
        return BLOCKS.register(name, () -> new WaterloggedPlantBlock(BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT).noCollission().instabreak()
                .sound(SoundType.GRASS).noOcclusion()));
    }
    public static void register(IEventBus modEventBus) { BLOCKS.register(modEventBus); }
}
