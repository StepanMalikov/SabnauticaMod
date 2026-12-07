package dev.sabnauticamod.worldgen;

import java.util.List;

/**
 * Deterministic chamber and passage geometry, anchored to mapped 4546B
 * landmarks. This class has no Minecraft runtime dependencies.
 */
public final class CraterCaveGeometry {
    private static final List<CaveVolume> VOLUMES = List.of(
            // Jellyshroom Caves beneath the central-western plateaus.
            new Ellipsoid(110, -132, -370, 150, 28, 132),
            new Ellipsoid(265, -140, -455, 106, 23, 90),
            new Ellipsoid(-35, -126, -255, 78, 20, 72),
            new Tunnel(145, -135, -390, 225, -139, -440, 17),
            new Tunnel(110, 62, -370, 110, -112, -370, 9),
            new Tunnel(265, 55, -455, 265, -118, -455, 8),
            new Tunnel(-35, 38, -255, -35, -107, -255, 8),

            // Lost River: connected deep corridors from the northern junction
            // toward the western ghost canyon and the lower tree-cove branch.
            new Ellipsoid(-264, -138, 281, 112, 25, 100),
            new Ellipsoid(-610, -148, -165, 128, 23, 112),
            new Ellipsoid(-1_112, -155, -696, 150, 25, 128),
            new Ellipsoid(-900, -160, -1_020, 150, 23, 128),
            // Northern branches toward the Ghost Forest and Tree Cove.
            new Ellipsoid(243, -145, 744, 112, 23, 105),
            new Ellipsoid(-885, -142, 861, 100, 22, 105),
            new Tunnel(-264, -138, 281, 243, -145, 744, 17),
            new Tunnel(243, -145, 744, -885, -142, 861, 16),
            new Tunnel(-340, -140, 180, -560, -147, -85, 18),
            new Tunnel(-650, -150, -220, -900, -154, -480, 19),
            new Tunnel(-920, -154, -500, -1_080, -156, -660, 18),
            new Tunnel(-1_100, -157, -710, -980, -160, -920, 18),
            new Tunnel(-264, 48, 281, -264, -116, 281, 9),
            new Tunnel(-1_112, -76, -696, -1_112, -145, -696, 9),

            // Inactive Lava Zone beneath the central thermal-plant area.
            new Ellipsoid(-50, -164, 110, 170, 24, 145),
            new Ellipsoid(110, -170, -90, 100, 18, 88),
            new Tunnel(-10, -166, 80, 75, -169, 5, 15),
            new Tunnel(-50, 62, 110, -50, -148, 110, 10),
            new Tunnel(110, -130, -90, 110, -160, -90, 8),

            // Lava Lakes below the Inactive Lava Zone, with two broad halls.
            new Ellipsoid(190, -185, -386, 150, 10, 132),
            new Ellipsoid(-15, -184, -315, 88, 9, 75),
            new Tunnel(130, -184, -360, 45, -184, -330, 13),
            new Tunnel(190, -165, -386, 190, -181, -386, 8),
            // Primary Containment Facility aquarium and its Lava Lakes approach.
            new Ellipsoid(433, -183, -623, 95, 10, 90),
            new Tunnel(190, -184, -386, 433, -183, -623, 24),

            // Deep Grand Reef caverns and the approach beneath the Floating Island.
            new Ellipsoid(-680, -132, -950, 118, 24, 112),
            new Ellipsoid(-830, -145, -1_180, 95, 20, 88),
            new Tunnel(-720, -137, -1_020, -805, -143, -1_145, 15),
            new Tunnel(-680, -78, -950, -680, -118, -950, 9),

            // Deep Sparse Reef trenches.
            new Ellipsoid(-900, -126, -760, 105, 22, 98),
            new Ellipsoid(-1_020, -135, -865, 78, 18, 72),
            new Tunnel(-930, -129, -790, -995, -133, -845, 12),
            // Alien sanctuary chamber in the Sparse Reef.
            new Ellipsoid(-896, -128, -838, 48, 16, 44),
            new Tunnel(-896, -70, -838, -896, -119, -838, 8),

            // Blood Kelp trench and its lower side chambers.
            new Ellipsoid(-1_050, -135, -470, 86, 23, 175),
            new Ellipsoid(-1_145, -149, -620, 72, 18, 92),
            new Tunnel(-1_060, -139, -520, -1_130, -147, -600, 12),
            new Tunnel(-1_050, -55, -470, -1_050, -118, -470, 8),
            // Deep northern Blood Kelp alien sanctuary.
            new Ellipsoid(-643, -135, 1_486, 48, 16, 44),
            new Tunnel(-643, -78, 1_486, -643, -126, 1_486, 8),

            // Kelp Forest caves.
            new Ellipsoid(-300, -92, 250, 54, 17, 48),
            new Ellipsoid(-110, -98, 390, 42, 16, 38),
            new Tunnel(-300, 50, 250, -300, -78, 250, 7),

            // Grassy Plateau cave pockets.
            new Ellipsoid(330, -108, 40, 62, 18, 55),
            new Ellipsoid(-430, -112, -240, 58, 18, 52),
            new Tunnel(330, 52, 40, 330, -93, 40, 8),

            // Mushroom Forest caves around the giant tree and outer fissures.
            new Ellipsoid(-870, -112, 580, 92, 22, 85),
            new Ellipsoid(-990, -120, 710, 70, 18, 64),
            new Tunnel(-900, 45, 600, -900, -95, 600, 9),
            new Tunnel(-900, -113, 610, -980, -118, 690, 12),

            // Caves inside the Underwater Islands.
            new Ellipsoid(-120, -125, 850, 62, 20, 58),
            new Ellipsoid(-300, -132, 970, 48, 17, 44),
            new Tunnel(-120, 45, 850, -120, -111, 850, 8),

            // Mountain and Bulb Zone caverns.
            new Ellipsoid(1_050, -126, 1_240, 90, 23, 82),
            new Ellipsoid(1_270, -135, 1_390, 74, 20, 68),
            new Ellipsoid(1_150, -130, 750, 88, 22, 80),
            new Tunnel(1_050, 45, 1_240, 1_050, -105, 1_240, 9),
            new Tunnel(1_180, -130, 1_300, 1_250, -134, 1_375, 12),

            // Dunes sinkhole caves and Sea Treader's tunnel.
            new Ellipsoid(-1_400, -126, 100, 100, 22, 92),
            new Tunnel(-1_400, 45, 100, -1_400, -105, 100, 9),
            // Dunes sanctuary chamber at the mapped Cappa site.
            new Ellipsoid(-1_224, -132, 1_058, 46, 16, 42),
            new Tunnel(-1_224, -58, 1_058, -1_224, -120, 1_058, 8),
            new Ellipsoid(-1_550, -145, -780, 120, 23, 105),
            new Tunnel(-1_550, -110, -780, -1_550, -137, -780, 11),

            // Grand Reef cave pockets and small Safe Shallows caverns.
            new Ellipsoid(-800, -132, -1_250, 76, 20, 70),
            new Tunnel(-800, -95, -1_250, -800, -121, -1_250, 8),
            new Ellipsoid(-50, -58, 10, 42, 13, 38),
            new Tunnel(-50, 48, 10, -50, -45, 10, 7)
    );

    private CraterCaveGeometry() {
    }

    /** Returns true when the supplied block coordinate lies inside any cave volume. */
    public static boolean contains(int x, int y, int z) {
        for (CaveVolume volume : VOLUMES) {
            if (volume.contains(x, y, z)) return true;
        }
        return false;
    }

    /** Visits only cave cells inside a chunk, clipped to its local seabed height. */
    public static void forEachCaveCellInChunk(
            int chunkMinX,
            int chunkMinZ,
            int minY,
            int generationDepth,
            CaveCellConsumer consumer
    ) {
        int chunkMaxX = chunkMinX + 15;
        int chunkMaxZ = chunkMinZ + 15;
        int generationMaxY = minY + generationDepth - 1;

        for (CaveVolume volume : VOLUMES) {
            int fromX = Math.max(chunkMinX, volume.minX());
            int toX = Math.min(chunkMaxX, volume.maxX());
            int fromZ = Math.max(chunkMinZ, volume.minZ());
            int toZ = Math.min(chunkMaxZ, volume.maxZ());
            if (fromX > toX || fromZ > toZ) continue;

            int fromY = Math.max(minY + 1, volume.minY());
            int toY = Math.min(generationMaxY, volume.maxY());
            if (fromY > toY) continue;

            for (int x = fromX; x <= toX; x++) {
                for (int z = fromZ; z <= toZ; z++) {
                    int floorY = CraterTerrain.floorHeight(x, z);
                    int columnTop = Math.min(toY, floorY);
                    for (int y = fromY; y <= columnTop; y++) {
                        if (volume.contains(x, y, z)) consumer.accept(x, y, z);
                    }
                }
            }
        }
    }

    @FunctionalInterface
    public interface CaveCellConsumer {
        void accept(int x, int y, int z);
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
            double dx = (double) (x - centerX) / radiusX;
            double dy = (double) (y - centerY) / radiusY;
            double dz = (double) (z - centerZ) / radiusZ;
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
            double t = lengthSquared == 0.0 ? 0.0
                    : ((x - startX) * vx + (y - startY) * vy + (z - startZ) * vz) / lengthSquared;
            t = Math.max(0.0, Math.min(1.0, t));
            double px = startX + t * vx;
            double py = startY + t * vy;
            double pz = startZ + t * vz;
            double dx = x - px;
            double dy = y - py;
            double dz = z - pz;
            return dx * dx + dy * dy + dz * dz <= radius * radius;
        }
    }
}
