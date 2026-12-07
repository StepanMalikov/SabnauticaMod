package dev.sabnauticamod;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import dev.sabnauticamod.worldgen.CraterBiomeSource;
import dev.sabnauticamod.worldgen.CraterChunkGenerator;
import dev.sabnauticamod.worldgen.CraterTerrain;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Main entry point for the Subnautica Mod.
 */
@Mod(SubnauticaMod.MOD_ID)
public final class SubnauticaMod {
    public static final String MOD_ID = "sabnauticamod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final ResourceKey<Level> SUBNAUTICA_LEVEL = ResourceKey.create(
            Registries.DIMENSION,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "4546b")
    );
    private static final ResourceLocation SAFE_SHALLOWS_ID =
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "safe_shallows");

    public static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(BuiltInRegistries.CHUNK_GENERATOR, MOD_ID);
    public static final DeferredRegister<MapCodec<? extends BiomeSource>> BIOME_SOURCES =
            DeferredRegister.create(BuiltInRegistries.BIOME_SOURCE, MOD_ID);

    static {
        CHUNK_GENERATORS.register("crater", () -> CraterChunkGenerator.CODEC);
        BIOME_SOURCES.register("crater", () -> CraterBiomeSource.CODEC);
    }

    public SubnauticaMod(IEventBus modEventBus) {
        CHUNK_GENERATORS.register(modEventBus);
        BIOME_SOURCES.register(modEventBus);
        NeoForge.EVENT_BUS.register(this);
        LOGGER.info("Subnautica Mod loaded: 4546B crater generator and radial biome source registered.");
    }

    /**
     * Optional headless integration check used by CI. It verifies that the
     * custom dimension and its Safe Shallows biome were loaded by Minecraft's
     * datapack registries and that the generated center column has seabed,
     * water and air at the expected heights.
     */
    @SubscribeEvent
    public void onServerStarted(ServerStartedEvent event) {
        if (!Boolean.getBoolean("sabnauticamod.smokeTest")) {
            return;
        }

        MinecraftServer server = event.getServer();
        String result;

        try {
            ServerLevel subnautica = server.getLevel(SUBNAUTICA_LEVEL);
            if (subnautica == null) {
                throw new IllegalStateException("Dimension sabnauticamod:4546b was not registered by the server.");
            }

            int floorY = CraterTerrain.floorHeight(0, 0);
            BlockPos floorPos = new BlockPos(0, floorY, 0);
            subnautica.getChunkAt(floorPos);

            if (!subnautica.getBlockState(floorPos).is(Blocks.SAND)) {
                throw new IllegalStateException("Expected sand at crater center floor Y=" + floorY
                        + ", found " + subnautica.getBlockState(floorPos));
            }

            BlockPos waterPos = new BlockPos(0, 40, 0);
            if (!subnautica.getBlockState(waterPos).is(Blocks.WATER)) {
                throw new IllegalStateException("Expected water at Y=40 in the central basin, found "
                        + subnautica.getBlockState(waterPos));
            }

            BlockPos airPos = new BlockPos(0, 70, 0);
            if (!subnautica.getBlockState(airPos).isAir()) {
                throw new IllegalStateException("Expected air above sea level at Y=70, found "
                        + subnautica.getBlockState(airPos));
            }

            ResourceLocation actualBiome = subnautica.registryAccess()
                    .registryOrThrow(Registries.BIOME)
                    .getKey(subnautica.getBiome(waterPos).value());
            if (!SAFE_SHALLOWS_ID.equals(actualBiome)) {
                throw new IllegalStateException("Expected biome " + SAFE_SHALLOWS_ID + " at the crater center, found "
                        + actualBiome);
            }

            result = "PASS: dimension loaded; center floor Y=" + floorY
                    + "; sand, water, air and Safe Shallows biome checks passed.";
            LOGGER.info("{}", result);
        } catch (Exception exception) {
            result = "FAIL: " + exception.getClass().getSimpleName() + ": " + exception.getMessage();
            LOGGER.error("4546B dedicated-server smoke test failed.", exception);
        }

        writeSmokeResult(result);
        server.halt(false);
    }

    private static void writeSmokeResult(String result) {
        String resultFile = System.getProperty("sabnauticamod.smokeResult");
        if (resultFile == null || resultFile.isBlank()) {
            LOGGER.error("Smoke-test result path was not configured; result: {}", result);
            return;
        }

        try {
            Path path = Path.of(resultFile);
            Path parent = path.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.writeString(path, result + System.lineSeparator(), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            LOGGER.error("Could not write dedicated-server smoke-test result.", exception);
        }
    }
}
