package dev.sabnauticamod.worldgen;

/**
 * Deterministic height field for the 4546B crater.
 *
 * <p>Broad seabed elevations follow the named biome regions, while multi-scale
 * value noise, local ridges, shelves and trenches keep the floor from becoming
 * a flat collection of biome-colored disks. The playable crater remains
 * designed and seed-independent.</p>
 */
public final class CraterTerrain {
    public static final int SEA_LEVEL = 63;
    public static final int MIN_Y = -192;
    public static final int MAX_Y = 192;

    private CraterTerrain() {
    }

    /** Returns the solid seabed or island height at an absolute X/Z coordinate. */
    public static int floorHeight(int x, int z) {
        CraterBiomeLayout.Region region = CraterBiomeLayout.surfaceAt(x, z);
        double radius = Math.hypot((double) x, (double) z);

        double base = blendedBaseHeight(x, z, region);

        double detail = valueNoise(x, z, 420) * 7.0
                + valueNoise(x, z, 160) * 4.0
                + valueNoise(x, z, 48) * 1.8
                + valueNoise(x, z, 16) * 0.65;

        double relief = 0.0;
        if (region == CraterBiomeLayout.Region.GRASSY_PLATEAUS) {
            relief += 13.0 * ridgeMask(x, z, 390, 300);
        } else if (region == CraterBiomeLayout.Region.MOUNTAINS) {
            relief += 25.0 * Math.abs(Math.sin(x * 0.006 + z * 0.003))
                    + 12.0 * Math.abs(Math.sin(z * 0.012 - x * 0.004));
        } else if (region == CraterBiomeLayout.Region.CRASH_ZONE_MESAS) {
            relief += 19.0 * ridgeMask(x, z, 260, 180);
        } else if (region == CraterBiomeLayout.Region.CRAG_FIELD) {
            relief += 17.0 * Math.abs(Math.sin(x * 0.018) * Math.cos(z * 0.013));
        } else if (region == CraterBiomeLayout.Region.SEA_TREADERS_PATH) {
            relief += 20.0 * gaussian(x, z, -1_400, -780, 220, 180);
        } else if (region == CraterBiomeLayout.Region.DUNES) {
            relief -= 35.0 * gaussian(x, z, -1_360, 150, 210, 230);
            relief += 8.0 * Math.abs(Math.sin((x + z) * 0.004));
        } else if (region == CraterBiomeLayout.Region.BLOOD_KELP_TRENCH) {
            relief -= 22.0 * gaussian(x, z, -1_050, -470, 100, 380);
        } else if (region == CraterBiomeLayout.Region.GRAND_REEF) {
            relief += 10.0 * Math.abs(Math.sin(x * 0.007 + z * 0.005));
        }

        // A broken, irregular crater wall surrounds the playable map. It is
        // intentionally angular and noisy, unlike the former perfect ring.
        double angle = Math.atan2(z, x);
        double boundary = 2_020.0
                + 105.0 * Math.sin(angle * 3.0 + 0.4)
                + 62.0 * Math.sin(angle * 7.0 - 0.7)
                + valueNoise(x, z, 520) * 28.0;
        double edgeDistance = radius - boundary;
        double rim = 180.0 * Math.exp(-(edgeDistance * edgeDistance) / (2.0 * 120.0 * 120.0));
        double outerDrop = Math.max(0.0, edgeDistance - 70.0) * 0.62;

        double height = base + detail + relief + rim - outerDrop;

        // Island plateaus and submerged rock towers are fixed map landmarks.
        height = Math.max(height, islandSurface(x, z, -710, -1_080, 165, 31));
        boolean quarantineBay = isQuarantineBay(x, z);
        if (!quarantineBay) {
            height = Math.max(height, islandSurface(x, z, 359, 1_037, 245, 58));
        }
        height = Math.max(height, islandSurface(x, z, -102, 860, 115, -36));
        height = Math.max(height, islandSurface(x, z, 65, 1_055, 88, -48));
        height = Math.max(height, islandSurface(x, z, -260, 1_180, 96, -42));

        if (quarantineBay) {
            double distance = Math.hypot((double) x - 430.0, (double) z - 1_190.0);
            double blend = smooth(distance / 72.0);
            height = -38.0 * (1.0 - blend) + height * blend;
        }

        return Math.max(MIN_Y + 2, Math.min(MAX_Y - 8, (int) Math.round(height)));
    }

    /**
     * Blends neighbouring biome floor elevations only near region boundaries.
     * The center sample dominates, so the interior of broad regions keeps its
     * intended height while borders become sloped transitions instead of cliffs.
     */
    private static double blendedBaseHeight(int x, int z, CraterBiomeLayout.Region center) {
        double centerHeight = baseHeight(center);
        int[] offsets = {-40, 0, 40};
        int[][] weights = {
                {1, 2, 1},
                {2, 4, 2},
                {1, 2, 1}
        };
        double weightedHeight = 0.0;
        int totalWeight = 0;
        boolean edge = false;

        for (int ix = 0; ix < offsets.length; ix++) {
            for (int iz = 0; iz < offsets.length; iz++) {
                int sampleX = x + offsets[ix];
                int sampleZ = z + offsets[iz];
                CraterBiomeLayout.Region sampledRegion = CraterBiomeLayout.surfaceAt(sampleX, sampleZ);
                if (sampledRegion != center) edge = true;
                int weight = weights[ix][iz];
                weightedHeight += baseHeight(sampledRegion) * weight;
                totalWeight += weight;
            }
        }

        return edge ? weightedHeight / totalWeight : centerHeight;
    }

    private static double baseHeight(CraterBiomeLayout.Region region) {
        return switch (region) {
            case SAFE_SHALLOWS -> 27.0;
            case KELP_FOREST -> 8.0;
            case GRASSY_PLATEAUS -> -19.0;
            case MUSHROOM_FOREST -> -24.0;
            case NORTHEASTERN_MUSHROOM_FOREST -> -31.0;
            case SPARSE_REEF -> -34.0;
            case GRAND_REEF -> -70.0;
            case DUNES -> -52.0;
            case CRASH_ZONE -> -48.0;
            case CRASH_ZONE_MESAS -> -37.0;
            case BULB_ZONE -> -68.0;
            case MOUNTAINS -> -57.0;
            case UNDERWATER_ISLANDS -> -56.0;
            case SEA_TREADERS_PATH -> -65.0;
            case CRAG_FIELD -> -51.0;
            case NORTHERN_BLOOD_KELP -> -73.0;
            case BLOOD_KELP_TRENCH -> -88.0;
            case FLOATING_ISLAND, MOUNTAIN_ISLAND -> -20.0;
            case CRATER_EDGE -> -150.0;
            default -> -38.0;
        };
    }

    /** The underwater QEP access bay is cut into the east side of Mountain Island. */
    private static boolean isQuarantineBay(int x, int z) {
        return Math.hypot((double) x - 430.0, (double) z - 1_190.0) < 72.0;
    }

    private static double islandSurface(int x, int z, int centerX, int centerZ, int radius, int peakAboveSea) {
        double distance = Math.hypot((double) x - centerX, (double) z - centerZ);
        if (distance >= radius) return MIN_Y;

        double remaining = 1.0 - distance / radius;
        double height = peakAboveSea < 0
                ? SEA_LEVEL + peakAboveSea * Math.pow(remaining, 0.58)
                : SEA_LEVEL + 2.0 + peakAboveSea * Math.pow(remaining, 0.68);
        return height;
    }

    public static boolean isSurfaceIsland(int x, int z) {
        if (isQuarantineBay(x, z)) return false;
        return Math.hypot((double) x + 710.0, (double) z + 1_080.0) < 165.0
                || Math.hypot((double) x - 359.0, (double) z - 1_037.0) < 245.0;
    }

    private static double ridgeMask(int x, int z, double radiusX, double radiusZ) {
        double wave = Math.abs(Math.sin(x * 0.004 + z * 0.002));
        double wave2 = Math.abs(Math.cos(z * 0.005 - x * 0.003));
        return 0.35 + 0.65 * wave * wave2;
    }

    private static double gaussian(int x, int z, int centerX, int centerZ, double radiusX, double radiusZ) {
        double dx = (x - centerX) / radiusX;
        double dz = (z - centerZ) / radiusZ;
        return Math.exp(-0.5 * (dx * dx + dz * dz));
    }

    private static double smooth(double value) {
        return value * value * (3.0 - 2.0 * value);
    }

    private static double valueNoise(int x, int z, int scale) {
        int gridX = Math.floorDiv(x, scale);
        int gridZ = Math.floorDiv(z, scale);
        double localX = smooth(Math.floorMod(x, scale) / (double) scale);
        double localZ = smooth(Math.floorMod(z, scale) / (double) scale);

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
