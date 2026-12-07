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
        LAVA_ZONE
    }

    private CraterBiomeLayout() {
    }

    public static Region at(int blockX, int blockY, int blockZ) {
        double radius = Math.hypot((double) blockX, (double) blockZ);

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
}
