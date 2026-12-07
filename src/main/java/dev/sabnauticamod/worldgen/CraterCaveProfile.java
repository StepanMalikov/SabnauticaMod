package dev.sabnauticamod.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;

/**
 * Minecraft chunk adapter for the pure deterministic cave geometry.
 * Carved underwater blocks are replaced by source water.
 */
public final class CraterCaveProfile {
    private static final BlockState WATER = Blocks.WATER.defaultBlockState();

    private CraterCaveProfile() {
    }

    public static void carveChunk(ChunkAccess chunk, int minY, int generationDepth) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();

        CraterCaveGeometry.forEachCaveCellInChunk(
                chunk.getPos().getMinBlockX(),
                chunk.getPos().getMinBlockZ(),
                minY,
                generationDepth,
                (x, y, z) -> {
                    BlockPos position = cursor.set(x, y, z);
                    BlockState existing = chunk.getBlockState(position);
                    if (!existing.isAir() && !existing.is(Blocks.BEDROCK)) {
                        chunk.setBlockState(position, WATER, false);
                    }
                }
        );
    }
}
