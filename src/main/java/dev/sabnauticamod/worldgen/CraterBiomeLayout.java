package dev.sabnauticamod.worldgen;

/**
 * Coordinate-based biome regions for the first 4546B map pass.
 *
 * <p>Inputs are block coordinates, not quart coordinates. The biome source
 * converts Minecraft's quart coordinates before asking this layout.</p>
 */
public final class CraterBiomeLayout {
    public enum Region {
        SAFE_SHALLOWS,
        KELP_FOREST,
        GRASSY_PLATEAUS,
        MUSHROOM_FOREST,
        SPARSE_REEF,
        GRAND_REEF,
        BLOOD_KELP,
        DUNES,
        CRASH_ZONE,
        JELLYSHROOM_CAVES,
        LOST_RIVER,
        LAVA_ZONE,
        BULB_ZONE,
        MOUNTAINS,
        UNDERWATER_ISLANDS,
        SEA_TREADERS_PATH,
        CRAG_FIELD,
        DEEP_GRAND_REEF,
        NORTHERN_BLOOD_KELP,
        BLOOD_KELP_TRENCH,
        DEEP_SPARSE_REEF,
        CRASH_ZONE_MESAS
    }

    private CraterBiomeLayout() {
    }

    public static Region at(int blockX, int blockY, int blockZ) {
        double radius = Math.hypot((double) blockX, (double) blockZ);

        // Named outer biomes are selected by localized map regions before the
        // broad radial fallback. Coordinates are first-pass map anchors and
        // will be tightened against the full surveyed map.
        if (blockY > -65 && near(blockX, blockZ, 560, -1_080, 380, 190)) return Region.CRASH_ZONE_MESAS;
        if (blockY < -65 && near(blockX, blockZ, -880, -790, 260, 260)) return Region.DEEP_SPARSE_REEF;
        if (blockY < -65 && near(blockX, blockZ, -1_150, -445, 250, 285)) return Region.BLOOD_KELP_TRENCH;
        if (blockY > -65 && near(blockX, blockZ, -639, 1_187, 380, 410)) return Region.NORTHERN_BLOOD_KELP;
        if (near(blockX, blockZ, 1_180, 760, 330, 260)) return Region.BULB_ZONE;
        if (near(blockX, blockZ, 690, 1_310, 340, 330)) return Region.MOUNTAINS;
        if (near(blockX, blockZ, -100, 1_030, 330, 280)) return Region.UNDERWATER_ISLANDS;
        if (near(blockX, blockZ, -1_250, -1_050, 390, 300)) return Region.SEA_TREADERS_PATH;
        if (near(blockX, blockZ, -100, 1_550, 360, 250)) return Region.CRAG_FIELD;
        if (blockY < -90 && near(blockX, blockZ, -720, -1_080, 420, 340)) return Region.DEEP_GRAND_REEF;

        // These deep regions align with the fixed cave chambers and tunnels.
        if (blockY < -150 && radius < 700.0) {
            return Region.LAVA_ZONE;
        }
        if (blockY < -110 && radius >= 1_400.0 && radius < 2_450.0) {
            return Region.LOST_RIVER;
        }
        if (blockY < -85 && radius >= 700.0 && radius < 1_400.0) {
            return Region.JELLYSHROOM_CAVES;
        }

        if (radius < 520.0) {
            return Region.SAFE_SHALLOWS;
        }
        if (radius < 950.0) {
            return Region.KELP_FOREST;
        }
        if (radius < 1_320.0) {
            return Region.GRASSY_PLATEAUS;
        }
        if (radius < 1_720.0) {
            if (blockX < 0 && blockZ < 0) {
                return Region.MUSHROOM_FOREST;
            }
            if (blockX < 0) {
                return Region.SPARSE_REEF;
            }
            return Region.GRASSY_PLATEAUS;
        }
        if (radius < 2_200.0) {
            if (blockX >= 0 && blockZ >= 0) {
                return Region.CRASH_ZONE;
            }
            if (blockX >= 0) {
                return Region.DUNES;
            }
            if (blockZ >= 0) {
                return Region.GRAND_REEF;
            }
            return Region.BLOOD_KELP;
        }

        return blockX >= 0 && blockZ >= 0 ? Region.CRASH_ZONE : Region.DUNES;
    }

    private static boolean near(int x, int z, int centerX, int centerZ, int radiusX, int radiusZ) {
        double dx = (double) (x - centerX) / radiusX;
        double dz = (double) (z - centerZ) / radiusZ;
        return dx * dx + dz * dz <= 1.0;
    }
}
