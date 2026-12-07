package dev.sabnauticamod.worldgen;

/**
 * Deterministic first-pass height profile for the 4546B crater.
 *
 * <p>The profile is intentionally independent of the world seed: the playable
 * crater is a designed location, not a random continent. Fine-scale variation
 * is added with deterministic value noise so neighboring chunks share exact
 * border heights.</p>
 *
 * <p>These radii are a configurable approximation for the initial prototype.
 * They are not claimed to be a surveyed copy of Subnautica's original map.</p>
 */
public final class CraterTerrain {
    public static final int SEA_LEVEL = 63;
    public static final int MIN_Y = -192;
    public static final int MAX_Y = 192;

    private static final double INNER_BASIN_END = 1_680.0;
    private static final double RIM_CENTER = 1_840.0;
    private static final double RIM_WIDTH = 125.0;
    private static final double OUTER_DROP_START = 1_980.0;
    private static final double OUTER_DROP_END = 2_450.0;

    private CraterTerrain() {
    }

    /**
     * Returns the solid seabed/island height at a world X/Z coordinate.
     * The result is deterministic and safe to sample from any chunk.
     */
    public static int floorHeight(int x, int z) {
        double radius = Math.hypot((double) x, (double) z);

        double innerBasin = smoothStep(250.0, INNER_BASIN_END, radius);
        double outerShelf = smoothStep(1_450.0, 1_750.0, radius);
        double rimDistance = (radius - RIM_CENTER) / RIM_WIDTH;
        double rim = 230.0 * Math.exp(-(rimDistance * rimDistance));
        double outerDrop = smoothStep(OUTER_DROP_START, OUTER_DROP_END, radius);

        double baseHeight = 24.0
                - 78.0 * innerBasin
                - 24.0 * outerShelf
                + rim
                - 120.0 * outerDrop;

        double detail = valueNoise(x, z, 384) * 5.5
                + valueNoise(x, z, 128) * 2.3
                + valueNoise(x, z, 40) * 0.8;

        int height = (int) Math.round(baseHeight + detail);

        // The two surface islands are fixed landmarks in the original crater.
        // Their shorelines meet the waterline and rise into distinct plateaus.
        height = Math.max(height, islandSurface(x, z, -732, -1_096, 170, 30));
        height = Math.max(height, islandSurface(x, z, 359, 1_037, 225, 58));

        // The Underwater Islands are a group of isolated seamounts rather
        // than a continuous ridge. Keep their tops submerged.
        height = Math.max(height, islandSurface(x, z, -102, 860, 105, -36));
        height = Math.max(height, islandSurface(x, z, 65, 1_055, 82, -48));
        height = Math.max(height, islandSurface(x, z, -260, 1_180, 90, -42));

        return Math.max(MIN_Y + 2, Math.min(MAX_Y - 8, height));
    }

    private static int islandSurface(int x, int z, int centerX, int centerZ, int radius, int peakAboveSea) {
        double distance = Math.hypot((double) x - centerX, (double) z - centerZ);
        if (distance >= radius) {
            return MIN_Y;
        }

        double remaining = 1.0 - distance / radius;
        double height = peakAboveSea < 0
                ? SEA_LEVEL + peakAboveSea * Math.pow(remaining, 0.58)
                : SEA_LEVEL + 2.0 + peakAboveSea * Math.pow(remaining, 0.68);
        return (int) Math.round(height);
    }

    /** True for the two exposed islands, not the submerged seamounts. */
    public static boolean isSurfaceIsland(int x, int z) {
        return Math.hypot((double) x + 732.0, (double) z + 1_096.0) < 170.0
                || Math.hypot((double) x - 359.0, (double) z - 1_037.0) < 225.0;
    }

    private static double smoothStep(double edge0, double edge1, double value) {
        if (value <= edge0) {
            return 0.0;
        }
        if (value >= edge1) {
            return 1.0;
        }

        double t = (value - edge0) / (edge1 - edge0);
        return t * t * (3.0 - 2.0 * t);
    }

    private static double valueNoise(int x, int z, int scale) {
        int gridX = Math.floorDiv(x, scale);
        int gridZ = Math.floorDiv(z, scale);
        double localX = smoothStep(0.0, 1.0, Math.floorMod(x, scale) / (double) scale);
        double localZ = smoothStep(0.0, 1.0, Math.floorMod(z, scale) / (double) scale);

        double a = lattice(gridX, gridZ);
        double b = lattice(gridX + 1, gridZ);
        double c = lattice(gridX, gridZ + 1);
        double d = lattice(gridX + 1, gridZ + 1);

        double north = lerp(a, b, localX);
        double south = lerp(c, d, localX);
        return lerp(north, south, localZ);
    }

    private static double lattice(int x, int z) {
        long value = (long) x * 0x9E3779B97F4A7C15L
                + (long) z * 0xC2B2AE3D27D4EB4FL
                + 0x165667B19E3779F9L;
        value = (value ^ (value >>> 30)) * 0xBF58476D1CE4E5B9L;
        value = (value ^ (value >>> 27)) * 0x94D049BB133111EBL;
        value ^= value >>> 31;
        return ((value >>> 11) * 0x1.0p-53) * 2.0 - 1.0;
    }

    private static double lerp(double from, double to, double amount) {
        return from + (to - from) * amount;
    }
}
