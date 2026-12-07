package dev.sabnauticamod.worldgen;

/**
 * Coordinate-based approximation of the original 4546B crater map.
 *
 * Coordinates use the same X/Z convention as the Subnautica community maps:
 * Lifepod 5 is at (0, 0), positive X points east and positive Z north.
 */
public final class CraterBiomeLayout {
    public enum Region {
        SAFE_SHALLOWS, KELP_FOREST, GRASSY_PLATEAUS, MUSHROOM_FOREST,
        NORTHEASTERN_MUSHROOM_FOREST, SPARSE_REEF, GRAND_REEF, DUNES, CRASH_ZONE,
        JELLYSHROOM_CAVES, LOST_RIVER, INACTIVE_LAVA_ZONE, BULB_ZONE, MOUNTAINS,
        UNDERWATER_ISLANDS, SEA_TREADERS_PATH, CRAG_FIELD, DEEP_GRAND_REEF,
        NORTHERN_BLOOD_KELP, BLOOD_KELP_TRENCH, DEEP_SPARSE_REEF, CRASH_ZONE_MESAS,
        FLOATING_ISLAND, MOUNTAIN_ISLAND, CRATER_EDGE, KELP_FOREST_CAVES,
        MUSHROOM_FOREST_CAVES, SAFE_SHALLOWS_CAVES, GRASSY_PLATEAUS_CAVES,
        SEA_TREADERS_TUNNEL_CAVES, UNDERWATER_ISLANDS_CAVES, MOUNTAINS_CAVES,
        BULB_ZONE_CAVES, GRAND_REEF_CAVES, DUNES_CAVES, BLOOD_KELP_CAVES, LAVA_LAKES
    }

    private CraterBiomeLayout() {
    }

    /** Selects a biome at a block coordinate, including deep and cave layers. */
    public static Region at(int x, int y, int z) {
        // Special deep systems and named cave regions are evaluated before
        // broad deep-water biomes, so mapped entrances do not get swallowed
        // by a neighbouring region's larger footprint.
        if (y < -180 && (near(x, z, 200, -222, 130, 120)
                || near(x, z, 162, -159, 180, 160))) {
            return Region.LAVA_LAKES;
        }
        if (y < -145 && near(x, z, -75, 5, 340, 300)) {
            return Region.INACTIVE_LAVA_ZONE;
        }
        // The Ghost Canyon mouth belongs to the Lost River corridor. It lies
        // close to the broad Blood Kelp cave pocket, so pin this mapped landmark
        // before any neighbouring sub-biome is considered. Minecraft samples
        // biomes on a 4-block quart grid, which can move the queried point a few blocks.
        if (y <= -135 && near(x, z, -1_137, -446, 150, 140)) {
            return Region.LOST_RIVER;
        }

        // Blood Kelp Trench's deep side-cave pocket sits beside the
        // Ancient Skeleton branch and must remain a separate sub-biome.
        if (y > -145 && y < -80 && (
                near(x, z, -1_050, -470, 115, 115)
                || near(x, z, -1_150, -520, 100, 95)
                || near(x, z, -1_320, -260, 100, 110))) {
            return Region.BLOOD_KELP_CAVES;
        }

        // Keep the Mushroom Forest cave pocket separate from the nearby
        // Lost River Tree Cove. Biome zooming samples neighbouring quart cells.
        if (y < -80 && near(x, z, -950, 620, 160, 150)) {
            return Region.MUSHROOM_FOREST_CAVES;
        }

        // Major deep biomes take priority over local cave pockets.
        // This prevents a cave entrance at the edge of a named deep system
        // from being relabelled as a neighbouring sub-biome.
        if (y < -115 && (
                near(x, z, -1_111, -655, 130, 160)       // Laboratory Cache
                || near(x, z, -252, 316, 300, 280)      // Disease Research Facility
                || near(x, z, -775, -350, 300, 240)    // western corridor
                || near(x, z, 243, 744, 310, 300)       // northern junction
                || near(x, z, -885, 861, 250, 260)      // Ghost Forest
                || near(x, z, -625, 285, 230, 220)      // Lost River Junction
                || near(x, z, -920, 425, 210, 120)      // Tree Cove
                || near(x, z, -705, -260, 210, 180)     // Bone Fields
                || near(x, z, -1_070, -568, 180, 150)   // Ancient Skeleton
                || near(x, z, -931, 991, 220, 180)      // Ghost Forest arch
                || near(x, z, 712, 965, 250, 210)       // Mountains Corridor fossil
                || near(x, z, 1_166, 889, 80, 80)       // Mountains Corridor entrance
                || near(x, z, 1_060, 920, 90, 90)       // Bulb Zone alternate entrance
                || near(x, z, 270, 688, 170, 150)       // Mountains Corridor ILZ pit
                || near(x, z, -705, 1_090, 180, 150)    // Northern Blood Kelp entrance
                || near(x, z, -1_220, -325, 160, 140)  // Blood Kelp Trench entrance
                || near(x, z, -1_137, -446, 150, 140)  // Ghost Canyon entrance
                || near(x, z, -1_280, 400, 180, 160)    // Tree Cove ILZ corridor
        )) {
            return Region.LOST_RIVER;
        }
        // The mapped Grand Reef cave pocket has its own biome identity
        // inside the broader Deep Grand Reef basin.
        if (y < -80 && near(x, z, -800, -1_250, 95, 85)) {
            return Region.GRAND_REEF_CAVES;
        }
        if (y < -90 && (
                near(x, z, -680, -941, 250, 230)
                || near(x, z, -650, -1_200, 260, 260)
                || near(x, z, -840, -1_335, 170, 150))) {
            return Region.DEEP_GRAND_REEF;
        }
        if (y < -65 && near(x, z, -929, -760, 270, 250)) {
            return Region.DEEP_SPARSE_REEF;
        }
        // Caves on the Mountain Island connect the surface island to the
        // Mountains Caves system and take priority over the adjacent Lost River.
        if (y < -80 && (near(x, z, 335, 1_025, 115, 115)
                || near(x, z, 240, 970, 130, 125))) {
            return Region.MOUNTAINS_CAVES;
        }

        if (y < -85 && (
                near(x, z, 110, -370, 310, 245)
                || near(x, z, -725, 0, 130, 110)
                || near(x, z, -495, 15, 120, 105)
                || near(x, z, -360, -225, 130, 115))) {
            return Region.JELLYSHROOM_CAVES;
        }
        if (y < -45 && near(x, z, -50, 10, 280, 260)) {
            return Region.SAFE_SHALLOWS_CAVES;
        }
        if (y < -75 && (
                near(x, z, -300, 250, 260, 260)
                || near(x, z, -40, 465, 120, 75)
                || near(x, z, -5, 255, 140, 85)
                || near(x, z, 230, 600, 145, 95))) {
            return Region.KELP_FOREST_CAVES;
        }
        if (y < -75 && (
                near(x, z, 330, 40, 320, 280)
                || near(x, z, 250, 290, 90, 90)
                || near(x, z, -650, -150, 175, 115)
                || near(x, z, 90, -660, 140, 100))) {
            return Region.GRASSY_PLATEAUS_CAVES;
        }
        if (y < -80 && (
                near(x, z, -950, 620, 160, 150)
                || near(x, z, 740, 580, 110, 110))) {
            return Region.MUSHROOM_FOREST_CAVES;
        }
        if (y < -135 && near(x, z, -990, 710, 90, 90)) {
            return Region.MUSHROOM_FOREST_CAVES;
        }
        if (y < -85 && (
                near(x, z, -1_550, -780, 260, 220)
                || near(x, z, -1_230, -755, 180, 140))) {
            return Region.SEA_TREADERS_TUNNEL_CAVES;
        }
        if (y < -80 && near(x, z, -120, 850, 260, 280)) {
            return Region.UNDERWATER_ISLANDS_CAVES;
        }
        if (y < -80 && near(x, z, 1_050, 1_240, 430, 390)) {
            return Region.MOUNTAINS_CAVES;
        }
        if (y < -80 && near(x, z, 1_150, 750, 360, 320)) {
            return Region.BULB_ZONE_CAVES;
        }
        if (y < -80 && (
                near(x, z, -1_400, 100, 330, 330)
                || near(x, z, -1_190, 1_128, 180, 180)
                || near(x, z, -1_530, 620, 210, 250))) {
            return Region.DUNES_CAVES;
        }
        if (y < -80 && (
                near(x, z, -990, -580, 150, 110)
                || near(x, z, -1_150, -520, 100, 95)
                || near(x, z, -1_320, -260, 100, 110))) {
            return Region.BLOOD_KELP_CAVES;
        }
        if (y < -80 && near(x, z, -756, -1_444, 110, 110)) {
            return Region.GRAND_REEF_CAVES;
        }

        if (y < -80 && near(x, z, -800, -1_250, 350, 300)) {
            return Region.GRAND_REEF_CAVES;
        }

        return surfaceAt(x, z);
    }

    /**
     * Surface biome layout. The major regions are placed around map landmarks
     * rather than being arranged in artificial concentric rings.
     */
    public static Region surfaceAt(int x, int z) {
        double radius = Math.hypot((double) x, (double) z);

        if (radius > 2_220.0) return Region.CRATER_EDGE;

        // The two exposed islands are fixed landmarks in the crater.
        if (Math.hypot((double) x + 732.0, (double) z + 1_096.0) < 185.0) return Region.FLOATING_ISLAND;
        if (near(x, z, 359, 1_037, 245, 245)) return Region.MOUNTAIN_ISLAND;

        // Named outer and transition biomes.
        if (near(x, z, 650, -1_000, 430, 245)) return Region.CRASH_ZONE_MESAS;
        if (near(x, z, -870, 580, 420, 360)) return Region.MUSHROOM_FOREST;
        if (near(x, z, 650, 480, 360, 285)) return Region.NORTHEASTERN_MUSHROOM_FOREST;
        if (near(x, z, 1_180, 760, 480, 390)) return Region.BULB_ZONE;
        if (near(x, z, 1_050, 1_330, 520, 460)) return Region.MOUNTAINS;
        if (near(x, z, -100, 850, 330, 390)) return Region.UNDERWATER_ISLANDS;
        if (near(x, z, -570, 1_390, 540, 390)) return Region.NORTHERN_BLOOD_KELP;
        if (near(x, z, -1_100, -470, 240, 300)) return Region.BLOOD_KELP_TRENCH;
        if (near(x, z, -1_400, -780, 300, 250)) return Region.SEA_TREADERS_PATH;
        if (near(x, z, -50, -1_300, 460, 310)) return Region.CRAG_FIELD;
        if (near(x, z, -270, -780, 310, 350)
                || near(x, z, -800, -1_270, 570, 420)) return Region.GRAND_REEF;
        if (near(x, z, -800, -710, 370, 330)) return Region.SPARSE_REEF;
        if (near(x, z, -1_400, 100, 540, 620)) return Region.DUNES;
        if (near(x, z, 1_100, 80, 650, 860)
                || near(x, z, 700, -550, 760, 690)) return Region.CRASH_ZONE;

        // Four separated grassy plateaus and several kelp forest patches.
        if (near(x, z, 350, 80, 260, 220)
                || near(x, z, -450, -240, 380, 300)
                || near(x, z, -430, 480, 300, 235)
                || near(x, z, 240, -500, 330, 250)) {
            return Region.GRASSY_PLATEAUS;
        }
        if (radius < 340.0) return Region.SAFE_SHALLOWS;
        if (near(x, z, -300, 250, 245, 260)
                || near(x, z, -250, -400, 300, 260)
                || near(x, z, 100, 480, 250, 250)
                || near(x, z, 440, 250, 230, 250)) {
            return Region.KELP_FOREST;
        }

        // Fill small gaps between mapped patches without creating circular rings.
        if (x < -1_050) return Region.DUNES;
        if (z < -1_050 && x < 450) return Region.GRAND_REEF;
        if (z > 1_000) return Region.MOUNTAINS;
        if (x > 700) return Region.CRASH_ZONE;
        if (radius < 560.0) return Region.SAFE_SHALLOWS;
        return Region.KELP_FOREST;
    }

    private static boolean near(int x, int z, int centerX, int centerZ, int radiusX, int radiusZ) {
        double dx = (double) (x - centerX) / radiusX;
        double dz = (double) (z - centerZ) / radiusZ;
        return dx * dx + dz * dz <= 1.0;
    }
}
