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
    public static final int MAX_Y = 256;

    private CraterTerrain() {
    }

    /** Returns the solid seabed or island height at an absolute X/Z coordinate. */
    public static int floorHeight(int x, int z) {
        CraterBiomeLayout.Region region = CraterBiomeLayout.surfaceAt(x, z);
        double radius = Math.hypot((double) x, (double) z);

        BoundaryBlend boundaryBlend = nearestBoundaryBlend(x, z, region);
        double base = boundaryBlend.apply(baseHeight(region));

        double detail = valueNoise(x, z, 420) * 7.0
                + valueNoise(x, z, 160) * 4.0
                + valueNoise(x, z, 48) * 1.8
                + valueNoise(x, z, 16) * 0.65;

        double centerRelief = reliefFor(region, x, z);
        double neighborRelief = boundaryBlend.neighbor() == null
                ? centerRelief
                : reliefFor(boundaryBlend.neighbor(), x, z);
        double relief = lerp(centerRelief, neighborRelief, boundaryBlend.amount());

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
        height = Math.max(height, islandSurface(x, z, -732, -1_096, 185, 83));
        boolean quarantineBay = isQuarantineBay(x, z);
        if (!quarantineBay) {
            height = Math.max(height, islandSurface(x, z, 359, 1_037, 245, 153));
        }
        height = Math.max(height, islandSurface(x, z, -102, 860, 115, -36));
        height = Math.max(height, islandSurface(x, z, 65, 1_055, 88, -48));
        height = Math.max(height, islandSurface(x, z, -260, 1_180, 96, -42));

        if (quarantineBay) {
            double distance = Math.hypot((double) x - 430.0, (double) z - 1_190.0);
            double blend = smooth(distance / 72.0);
            height = -38.0 * (1.0 - blend) + height * blend;
        }

        int roundedHeight = (int) Math.round(height);
        // Safe Shallows must remain submerged, with a bright, shallow reef shelf.
        if (region == CraterBiomeLayout.Region.SAFE_SHALLOWS) {
            roundedHeight = Math.min(SEA_LEVEL - 5, roundedHeight);
        }
        return Math.max(MIN_Y + 2, Math.min(MAX_Y - 8, roundedHeight));
    }

    /** True near a biome edge, where seabed materials should cross-fade instead of forming a hard stripe. */
    public static boolean isBiomeTransitionBand(int x, int z) {
        CraterBiomeLayout.Region region = CraterBiomeLayout.surfaceAt(x, z);
        return nearestBoundaryBlend(x, z, region).amount() > 0.25;
    }

    private record BoundaryBlend(CraterBiomeLayout.Region neighbor, double amount) {
        double apply(double centerHeight) {
            double adjacentHeight = neighbor == null ? centerHeight : baseHeight(neighbor);
            return lerp(centerHeight, adjacentHeight, amount);
        }
    }

    /**
     * Finds the nearest different biome boundary along eight directions. The
     * boundary blend reaches 50/50 at the border and fades smoothly to zero
     * across 48 blocks, preventing hard elevation steps between floor palettes.
     */
    private static BoundaryBlend nearestBoundaryBlend(
            int x,
            int z,
            CraterBiomeLayout.Region center
    ) {
        int[][] directions = {
                {1, 0}, {-1, 0}, {0, 1}, {0, -1},
                {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
        };
        double nearestDistance = Double.POSITIVE_INFINITY;
        CraterBiomeLayout.Region nearestRegion = null;

        for (int[] direction : directions) {
            int low = 0;
            for (int step = 8; step <= 48; step += 8) {
                int sampleX = x + (int) Math.round(direction[0] * step * (direction[0] != 0 && direction[1] != 0 ? 0.70710678 : 1.0));
                int sampleZ = z + (int) Math.round(direction[1] * step * (direction[0] != 0 && direction[1] != 0 ? 0.70710678 : 1.0));
                CraterBiomeLayout.Region sampled = CraterBiomeLayout.surfaceAt(sampleX, sampleZ);
                if (sampled == center) {
                    low = step;
                    continue;
                }

                int high = step;
                while (high - low > 1) {
                    int middle = (low + high) / 2;
                    int midX = x + (int) Math.round(direction[0] * middle * (direction[0] != 0 && direction[1] != 0 ? 0.70710678 : 1.0));
                    int midZ = z + (int) Math.round(direction[1] * middle * (direction[0] != 0 && direction[1] != 0 ? 0.70710678 : 1.0));
                    if (CraterBiomeLayout.surfaceAt(midX, midZ) == center) {
                        low = middle;
                    } else {
                        high = middle;
                    }
                }

                int edgeX = x + (int) Math.round(direction[0] * high * (direction[0] != 0 && direction[1] != 0 ? 0.70710678 : 1.0));
                int edgeZ = z + (int) Math.round(direction[1] * high * (direction[0] != 0 && direction[1] != 0 ? 0.70710678 : 1.0));
                double distance = Math.hypot(edgeX - x, edgeZ - z);
                if (distance < nearestDistance) {
                    nearestDistance = distance;
                    nearestRegion = CraterBiomeLayout.surfaceAt(edgeX, edgeZ);
                }
                break;
            }
        }

        if (nearestRegion == null || nearestDistance >= 48.0) {
            return new BoundaryBlend(null, 0.0);
        }
        double amount = 0.5 * (1.0 - smooth(nearestDistance / 48.0));
        return new BoundaryBlend(nearestRegion, amount);
    }

    private static double baseHeight(CraterBiomeLayout.Region region) {
        return switch (region) {
            case SAFE_SHALLOWS -> 43.0;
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

    private static double reliefFor(CraterBiomeLayout.Region region, int x, int z) {
        if (region == CraterBiomeLayout.Region.SAFE_SHALLOWS) {
            // Keep a clear sand bowl beneath Lifepod 5, then raise broken reef shelves around it.
            if (Math.hypot((double) x, (double) z) < 24.0) return -1.5;
            double shoals = 7.5 * gaussian(x, z, -60, -35, 48, 38)
                    + 8.5 * gaussian(x, z, 55, 48, 50, 45)
                    + 9.0 * gaussian(x, z, -120, 70, 44, 55)
                    + 7.5 * gaussian(x, z, 145, -45, 60, 42)
                    + 7.0 * gaussian(x, z, -120, -145, 58, 50)
                    + 8.0 * gaussian(x, z, 210, 110, 65, 58)
                    + 4.0 * gaussian(x, z, 15, 205, 70, 50)
                    + 7.0 * gaussian(x, z, -225, 40, 56, 60);
            double sandyChannels = -3.0 * gaussian(x, z, 4, -86, 26, 75)
                    - 3.2 * gaussian(x, z, -80, 10, 75, 18)
                    - 2.8 * gaussian(x, z, 115, 75, 25, 70);
            return shoals + sandyChannels
                    + 1.4 * Math.abs(Math.sin(x * 0.018 + z * 0.012));
        }
        if (region == CraterBiomeLayout.Region.KELP_FOREST) {
            return 7.5 * ridgeMask(x, z, 350, 240)
                    + 2.5 * Math.abs(Math.sin((x - z) * 0.008));
        }
        if (region == CraterBiomeLayout.Region.GRASSY_PLATEAUS) {
            return 21.0 * ridgeMask(x, z, 390, 300)
                    + 4.0 * Math.abs(Math.sin(x * 0.011 + z * 0.006));
        }
        if (region == CraterBiomeLayout.Region.MUSHROOM_FOREST
                || region == CraterBiomeLayout.Region.NORTHEASTERN_MUSHROOM_FOREST) {
            return 13.0 * ridgeMask(x, z, 420, 280);
        }
        if (region == CraterBiomeLayout.Region.SPARSE_REEF) {
            return 10.0 * ridgeMask(x, z, 300, 240);
        }
        if (region == CraterBiomeLayout.Region.MOUNTAINS) {
            return 36.0 * Math.abs(Math.sin(x * 0.004 + z * 0.003))
                    + 18.0 * Math.abs(Math.sin(z * 0.009 - x * 0.004));
        }
        if (region == CraterBiomeLayout.Region.CRASH_ZONE_MESAS) {
            return 19.0 * ridgeMask(x, z, 260, 180);
        }
        if (region == CraterBiomeLayout.Region.CRAG_FIELD) {
            return 17.0 * Math.abs(Math.sin(x * 0.018) * Math.cos(z * 0.013));
        }
        if (region == CraterBiomeLayout.Region.SEA_TREADERS_PATH) {
            return 20.0 * gaussian(x, z, -1_400, -780, 220, 180);
        }
        if (region == CraterBiomeLayout.Region.DUNES) {
            return -35.0 * gaussian(x, z, -1_360, 150, 210, 230)
                    + 8.0 * Math.abs(Math.sin((x + z) * 0.004));
        }
        if (region == CraterBiomeLayout.Region.BLOOD_KELP_TRENCH) {
            return -22.0 * gaussian(x, z, -1_050, -470, 100, 380);
        }
        if (region == CraterBiomeLayout.Region.GRAND_REEF) {
            return 15.0 * Math.abs(Math.sin(x * 0.005 + z * 0.004))
                    + 6.0 * ridgeMask(x, z, 360, 260);
        }
        return 0.0;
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
        return Math.hypot((double) x + 732.0, (double) z + 1_096.0) < 185.0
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
