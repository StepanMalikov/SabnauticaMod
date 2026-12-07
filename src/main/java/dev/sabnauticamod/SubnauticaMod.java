package dev.sabnauticamod;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import dev.sabnauticamod.worldgen.CraterChunkGenerator;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

/**
 * Main entry point for the Subnautica Mod.
 */
@Mod(SubnauticaMod.MOD_ID)
public final class SubnauticaMod {
    public static final String MOD_ID = "sabnauticamod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(BuiltInRegistries.CHUNK_GENERATOR, MOD_ID);

    static {
        CHUNK_GENERATORS.register("crater", () -> CraterChunkGenerator.CODEC);
    }

    public SubnauticaMod(IEventBus modEventBus) {
        CHUNK_GENERATORS.register(modEventBus);
        LOGGER.info("Subnautica Mod loaded: 4546B crater generator registered.");
    }
}
