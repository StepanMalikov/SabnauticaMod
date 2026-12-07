package dev.sabnauticamod.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.server.level.WorldGenRegion;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Server-safe generator for the 4546B crater, seabed, ocean fill and cave network.
 */
public final class CraterChunkGenerator extends ChunkGenerator {
    public static final MapCodec<CraterChunkGenerator> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    BiomeSource.CODEC.fieldOf("biome_source")
                            .forGetter(generator -> generator.biomeSource)
            ).apply(instance, CraterChunkGenerator::new)
    );

    private static final BlockState WATER = Blocks.WATER.defaultBlockState();
    private static final BlockState BEDROCK = Blocks.BEDROCK.defaultBlockState();
    private static final BlockState STONE = Blocks.STONE.defaultBlockState();
    private static final BlockState SANDSTONE = Blocks.SANDSTONE.defaultBlockState();
    private static final BlockState SAND = Blocks.SAND.defaultBlockState();
    private static final BlockState DIRT = Blocks.DIRT.defaultBlockState();
    private static final BlockState GRASS = Blocks.GRASS_BLOCK.defaultBlockState();

    public CraterChunkGenerator(BiomeSource biomeSource) {
        super(biomeSource);
    }

    @Override
    protected MapCodec<? extends ChunkGenerator> codec() {
        return CODEC;
    }

    @Override
    public CompletableFuture<ChunkAccess> fillFromNoise(
            Blender blender,
            RandomState randomState,
            StructureManager structureManager,
            ChunkAccess chunk
    ) {
        return CompletableFuture.supplyAsync(() -> generateChunk(chunk), Util.backgroundExecutor());
    }

    private ChunkAccess generateChunk(ChunkAccess chunk) {
        ChunkPos chunkPos = chunk.getPos();
        int minX = chunkPos.getMinBlockX();
        int minZ = chunkPos.getMinBlockZ();
        int minY = getMinY();
        int maxY = minY + getGenDepth();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();

        for (int localX = 0; localX < 16; localX++) {
            int worldX = minX + localX;
            for (int localZ = 0; localZ < 16; localZ++) {
                int worldZ = minZ + localZ;
                int floorY = CraterTerrain.floorHeight(worldX, worldZ);
                boolean island = CraterTerrain.isSurfaceIsland(worldX, worldZ);

                for (int y = minY; y < maxY; y++) {
                    BlockState state = blockAt(y, floorY, island);
                    if (!state.isAir()) {
                        chunk.setBlockState(cursor.set(worldX, y, worldZ), state, false);
                    }
                }
            }
        }

        return chunk;
    }

    private static BlockState blockAt(int y, int floorY, boolean island) {
        if (y == CraterTerrain.MIN_Y) {
            return BEDROCK;
        }
        if (y < floorY - 3) {
            return STONE;
        }
        if (y < floorY) {
            if (island && y >= floorY - 3) return DIRT;
            return floorY <= CraterTerrain.SEA_LEVEL ? SANDSTONE : DIRT;
        }
        if (y == floorY) {
            return island ? GRASS : SAND;
        }
        if (floorY < CraterTerrain.SEA_LEVEL && y <= CraterTerrain.SEA_LEVEL) {
            return WATER;
        }
        return Blocks.AIR.defaultBlockState();
    }

    @Override
    public NoiseColumn getBaseColumn(int x, int z, LevelHeightAccessor height, RandomState random) {
        int minY = height.getMinBuildHeight();
        int maxY = height.getMaxBuildHeight();
        int floorY = CraterTerrain.floorHeight(x, z);
        boolean island = CraterTerrain.isSurfaceIsland(x, z);
        BlockState[] states = new BlockState[maxY - minY];

        for (int y = minY; y < maxY; y++) {
            states[y - minY] = blockAt(y, floorY, island);
        }

        return new NoiseColumn(minY, states);
    }

    @Override
    public int getBaseHeight(int x, int z, Heightmap.Types type, LevelHeightAccessor height, RandomState random) {
        NoiseColumn column = getBaseColumn(x, z, height, random);
        for (int y = height.getMaxBuildHeight() - 1; y >= height.getMinBuildHeight(); y--) {
            if (type.isOpaque().test(column.getBlock(y))) {
                return y + 1;
            }
        }
        return height.getMinBuildHeight();
    }

    @Override
    public void buildSurface(
            WorldGenRegion level,
            StructureManager structureManager,
            RandomState random,
            ChunkAccess chunk
    ) {
        // The generator places its own sand/stone surface during fillFromNoise.
    }

    @Override
    public void applyCarvers(
            WorldGenRegion level,
            long seed,
            RandomState random,
            BiomeManager biomeManager,
            StructureManager structureManager,
            ChunkAccess chunk,
            GenerationStep.Carving step
    ) {
        if (step == GenerationStep.Carving.AIR) {
            CraterCaveProfile.carveChunk(chunk, getMinY(), getGenDepth());
            CraterWorldFeatures.populate(chunk);
        }
    }

    @Override
    public void spawnOriginalMobs(WorldGenRegion level) {
        // Subnautica fauna will be registered and spawned by the creature system.
    }

    @Override
    public int getGenDepth() {
        return CraterTerrain.MAX_Y - CraterTerrain.MIN_Y;
    }

    @Override
    public int getMinY() {
        return CraterTerrain.MIN_Y;
    }

    @Override
    public int getSeaLevel() {
        return CraterTerrain.SEA_LEVEL;
    }

    @Override
    public void addDebugScreenInfo(List<String> info, RandomState random, BlockPos pos) {
        info.add("Subnautica 4546B crater generator");
        info.add("Seabed Y: " + CraterTerrain.floorHeight(pos.getX(), pos.getZ()));
    }
}
