package dev.sabnauticamod.worldgen;

import java.util.List;

/**
 * Pure deterministic cave geometry for the 4546B world.
 *
 * <p>This class deliberately has no Minecraft runtime dependencies, allowing
 * the cave shapes and their chunk intersections to be tested with plain Java.</p>
 */
public final class CraterCaveGeometry {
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
            new Tunnel(520, 7, -420, 520, -151, -420, 9),

            // Additional Jellyshroom branches and side chambers.
            new Ellipsoid(1_095, -118, -72, 58, 24, 64),
            new Ellipsoid(1_275, -126, 238, 66, 27, 58),
            new Tunnel(1_120, -113, 24, 1_230, -122, 205, 13),
            new Tunnel(1_205, -120, 176, 1_275, -126, 238, 11),

            // Lost River branches, side caverns and a longer river corridor.
            new Ellipsoid(1_920, -150, 300, 82, 20, 74),
            new Ellipsoid(2_210, -160, 530, 105, 22, 96),
            new Ellipsoid(2_250, -158, 690, 70, 18, 68),
            new Tunnel(1_980, -151, 340, 2_040, -154, 410, 13),
            new Tunnel(2_120, -157, 465, 2_205, -160, 565, 14),
            new Tunnel(2_210, -160, 610, 2_250, -158, 690, 12),

            // Lava Castle perimeter caverns and connecting magma galleries.
            new Ellipsoid(250, -166, -470, 76, 20, 68),
            new Ellipsoid(650, -174, -500, 94, 17, 82),
            new Ellipsoid(455, -170, -620, 66, 15, 72),
            new Tunnel(310, -167, -455, 390, -169, -390, 12),
            new Tunnel(520, -172, -440, 625, -174, -490, 14),
            new Tunnel(490, -170, -500, 460, -170, -605, 11),

            // Deep Grand Reef cave pockets and blood-kelp trench chambers.
            new Ellipsoid(-760, -132, -1_030, 92, 26, 88),
            new Ellipsoid(-900, -145, -1_260, 74, 22, 78),
            new Tunnel(-800, -136, -1_090, -875, -143, -1_205, 13),
            new Ellipsoid(-1_260, -145, 760, 82, 24, 70),
            new Ellipsoid(-1_390, -154, 930, 68, 20, 62),
            new Tunnel(-1_290, -148, 805, -1_370, -153, 900, 12),

            // Smaller sub-biome caves distributed around the crater.
            // Kelp Forest cave pockets.
            new Ellipsoid(690, -92, 80, 46, 17, 42),
            new Ellipsoid(745, -98, -65, 34, 15, 31),
            new Tunnel(690, -30, 80, 690, -82, 80, 7),

            // Grassy Plateaus cave pocket and entrance.
            new Ellipsoid(1_080, -105, 620, 52, 18, 46),
            new Tunnel(1_080, -34, 620, 1_080, -91, 620, 8),

            // Mushroom Forest caves.
            new Ellipsoid(-1_150, -108, -820, 58, 19, 51),
            new Ellipsoid(-1_270, -114, -900, 42, 16, 39),
            new Tunnel(-1_160, -35, -820, -1_160, -92, -820, 8),
            new Tunnel(-1_190, -109, -840, -1_250, -112, -885, 10),

            // Bulb Zone and Underwater Islands cave pockets.
            new Ellipsoid(1_260, -122, 930, 62, 20, 55),
            new Ellipsoid(-205, -105, 930, 48, 18, 43),
            new Tunnel(1_260, -42, 930, 1_260, -105, 930, 8),
            new Tunnel(-205, -34, 930, -205, -88, 930, 7),

            // Dunes and Mountains cave pockets.
            new Ellipsoid(1_900, -115, -250, 54, 18, 50),
            new Ellipsoid(700, -110, 1_300, 49, 18, 45),
            new Tunnel(1_900, -35, -250, 1_900, -98, -250, 8),
            new Tunnel(700, -34, 1_300, 700, -93, 1_300, 8),

            // Crag Field and Sea Treader's Path cave pockets.
            new Ellipsoid(-220, -125, 1_520, 55, 20, 50),
            new Ellipsoid(-1_450, -136, 250, 66, 22, 58),
            new Tunnel(-220, -38, 1_520, -220, -105, 1_520, 8),
            new Tunnel(-1_450, -45, 250, -1_450, -110, 250, 9),

            // Safe Shallows cave pocket and entrance.
            new Ellipsoid(250, -62, 200, 54, 15, 48),
            new Tunnel(250, -12, 200, 250, -54, 200, 7),

            // Grand Reef cave and a deeper side branch.
            new Ellipsoid(-1_700, -132, 550, 76, 22, 68),
            new Tunnel(-1_690, -92, 545, -1_700, -122, 550, 9),

            // A lower Lava Lakes pocket beneath the Inactive Lava Zone.
            new Ellipsoid(455, -184, -620, 78, 8, 72),
            new Tunnel(455, -164, -620, 455, -182, -620, 7)
    );

    private CraterCaveGeometry() {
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
     * Visits cave cells in a chunk after clipping the geometry to its X/Z
     * bounds and the seabed height at each column.
     */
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
                        if (volume.contains(x, y, z)) {
                            consumer.accept(x, y, z);
                        }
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
