package dev.sabnauticamod.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;

import java.util.List;

/**
 * Deterministic first-pass cave network for Jellyshroom, Lost River and Lava
 * regions. Cave volumes are fixed in world coordinates, so chunk borders
 * cannot produce mismatched tunnel geometry.
 *
 * <p>All cave cells below the seabed are filled with source water. Entrances
 * are narrow vertical tunnels that connect the chambers to the ocean floor.</p>
 */
public final class CraterCaveProfile {
    private static final BlockState WATER = Blocks.WATER.defaultBlockState();

    private static final List<CaveVolume> VOLUMES = List.of(
            // Jellyshroom cave: two connected chambers and a seabed entrance.
            new Ellipsoid(1_000, -100, 0, 170, 54, 135),
            new Ellipsoid(1_210, -115, 160, 112, 36, 96),
            new Tunnel(1_085, -105, 65, 1_145, -110, 110, 17),
            new Tunnel(1_000, -10, 0, 1_000, -82, 0, 9),
            new Tunnel(1_210, -26, 160, 1_210, -86, 160, 8),

            // Lost River: a broad lower cavern with a branching chamber.
            new Ellipsoid(2_050, -155, 400, 132, 23, 112),
            new Ellipsoid(2_080, -158, 600, 94, 19, 82),
            new Tunnel(2_060, -155, 485, 2_075, -158, 545, 15),
            new Tunnel(2_050, -82, 400, 2_050, -145, 400, 8),

            // Lava zone: deep inner chambers and a long access shaft.
            new Ellipsoid(350, -165, -350, 138, 23, 118),
            new Ellipsoid(520, -172, -420, 88, 16, 72),
            new Tunnel(435, -168, -382, 500, -171, -410, 13),
            new Tunnel(520, 7, -420, 520, -151, -420, 9)
    );

    private CraterCaveProfile() {
    }

    /** Returns true when the supplied block coordinate lies inside a cave volume. */
    public static boolean contains(int x, int y, int z) {
        for (CaveVolume volume : VOLUMES) {
            if (volume.contains(x, y, z)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Carves only the cave volumes intersecting this chunk. The floor-height
     * check prevents the cave pass from opening unrelated air above the seabed.
     */
    public static void carveChunk(ChunkAccess chunk, int minY, int generationDepth) {
        ChunkPos chunkPos = chunk.getPos();
        int chunkMinX = chunkPos.getMinBlockX();
        int chunkMinZ = chunkPos.getMinBlockZ();
        int chunkMaxX = chunkMinX + 15;
        int chunkMaxZ = chunkMinZ + 15;
        int generationMaxY = minY + generationDepth - 1;
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();

        for (CaveVolume volume : VOLUMES) {
            int fromX = Math.max(chunkMinX, volume.minX());
            int toX = Math.min(chunkMaxX, volume.maxX());
            int fromZ = Math.max(chunkMinZ, volume.minZ());
            int toZ = Math.min(chunkMaxZ, volume.maxZ());

            if (fromX > toX || fromZ > toZ) {
                continue;
            }

            int fromY = Math.max(minY + 1, volume.minY());
            int toY = Math.min(generationMaxY, volume.maxY());
            if (fromY > toY) {
                continue;
            }

            for (int x = fromX; x <= toX; x++) {
                for (int z = fromZ; z <= toZ; z++) {
                    int floorY = CraterTerrain.floorHeight(x, z);
                    int columnTop = Math.min(toY, floorY);

                    for (int y = fromY; y <= columnTop; y++) {
                        if (!volume.contains(x, y, z)) {
                            continue;
                        }

                        BlockPos position = cursor.set(x, y, z);
                        BlockState existing = chunk.getBlockState(position);
                        if (!existing.isAir() && !existing.is(Blocks.BEDROCK)) {
                            chunk.setBlockState(position, WATER, false);
                        }
                    }
                }
            }
        }
    }

    private sealed interface CaveVolume permits Ellipsoid, Tunnel {
        int minX();
        int maxX();
        int minY();
        int maxY();
        int minZ();
        int maxZ();
        boolean contains(int x, int y, int z);
    }

    private record Ellipsoid(
            int centerX, int centerY, int centerZ,
            int radiusX, int radiusY, int radiusZ
    ) implements CaveVolume {
        @Override public int minX() { return centerX - radiusX; }
        @Override public int maxX() { return centerX + radiusX; }
        @Override public int minY() { return centerY - radiusY; }
        @Override public int maxY() { return centerY + radiusY; }
        @Override public int minZ() { return centerZ - radiusZ; }
        @Override public int maxZ() { return centerZ + radiusZ; }

        @Override
        public boolean contains(int x, int y, int z) {
            double dx = (x - centerX) / (double) radiusX;
            double dy = (y - centerY) / (double) radiusY;
            double dz = (z - centerZ) / (double) radiusZ;
            return dx * dx + dy * dy + dz * dz <= 1.0;
        }
    }

    private record Tunnel(
            int startX, int startY, int startZ,
            int endX, int endY, int endZ,
            int radius
    ) implements CaveVolume {
        @Override public int minX() { return Math.min(startX, endX) - radius; }
        @Override public int maxX() { return Math.max(startX, endX) + radius; }
        @Override public int minY() { return Math.min(startY, endY) - radius; }
        @Override public int maxY() { return Math.max(startY, endY) + radius; }
        @Override public int minZ() { return Math.min(startZ, endZ) - radius; }
        @Override public int maxZ() { return Math.max(startZ, endZ) + radius; }

        @Override
        public boolean contains(int x, int y, int z) {
            double vx = endX - startX;
            double vy = endY - startY;
            double vz = endZ - startZ;
            double lengthSquared = vx * vx + vy * vy + vz * vz;

            double t = lengthSquared == 0.0 ? 0.0 :
                    ((x - startX) * vx + (y - startY) * vy + (z - startZ) * vz) / lengthSquared;
            t = Math.max(0.0, Math.min(1.0, t));

            double nearestX = startX + t * vx;
            double nearestY = startY + t * vy;
            double nearestZ = startZ + t * vz;
            double dx = x - nearestX;
            double dy = y - nearestY;
            double dz = z - nearestZ;
            return dx * dx + dy * dy + dz * dz <= radius * radius;
        }
    }
}
