package dev.sabnauticamod.registry;

import dev.sabnauticamod.SubnauticaMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import dev.sabnauticamod.block.WaterloggedPlantBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Original decorative flora blocks for the 4546B world.
 *
 * <p>These are simple, non-colliding crossed plants. Their art is supplied by
 * per-species block textures and models in the resource pack.</p>
 */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(SubnauticaMod.MOD_ID);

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

    private ModBlocks() {
    }

    private static DeferredBlock<Block> plant(String name) {
        return BLOCKS.register(name, () -> new WaterloggedPlantBlock(BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .noCollission()
                .instabreak()
                .sound(SoundType.GRASS)
                .noOcclusion()));
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}
