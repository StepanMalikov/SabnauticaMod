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
            // Three further Jellyshroom mouths from the crater map.
            new Ellipsoid(-725, -118, 0, 82, 18, 74),
            new Ellipsoid(-495, -123, 15, 78, 18, 70),
            new Ellipsoid(-360, -130, -225, 92, 20, 84),
            new Tunnel(-725, -118, 0, -495, -123, 15, 14),
            new Tunnel(-495, -123, 15, -360, -130, -225, 14),
            new Tunnel(-360, -130, -225, 110, -132, -370, 16),
            mappedEntrance(-725, -105, 0, -725, -118, 0, 8),
            mappedEntrance(-495, -90, 15, -495, -123, 15, 8),
            mappedEntrance(-360, -110, -225, -360, -130, -225, 8),

            // Lost River: connected deep corridors from the northern junction
            // toward the western ghost canyon and the lower tree-cove branch.
            new Ellipsoid(-252, -139, 316, 112, 25, 100),
            new Ellipsoid(-610, -148, -165, 128, 23, 112),
            new Ellipsoid(-1_111, -150, -655, 150, 25, 128),
            new Ellipsoid(-900, -160, -1_020, 150, 23, 128),
            // Northern branches toward the Ghost Forest and Tree Cove.
            new Ellipsoid(243, -145, 744, 112, 23, 105),
            new Ellipsoid(-885, -142, 861, 100, 22, 105),
            new Tunnel(-252, -139, 316, 243, -145, 744, 17),
            new Tunnel(243, -145, 744, -885, -142, 861, 16),
            new Tunnel(-340, -140, 180, -560, -147, -85, 18),
            new Tunnel(-650, -150, -220, -900, -154, -480, 19),
            new Tunnel(-920, -154, -500, -1_080, -156, -660, 18),
            new Tunnel(-1_100, -157, -710, -980, -160, -920, 18),
            new Tunnel(-252, 48, 316, -252, -116, 316, 9),
            new Tunnel(-1_111, -76, -655, -1_111, -140, -655, 9),
            // Map-anchored Lost River: Junction, Tree Cove, Bone Fields,
            // Ancient Skeleton, Ghost Forest and Mountains Corridor.
            new Ellipsoid(-625, -150, 285, 155, 25, 135),
            new Ellipsoid(-920, -150, 425, 145, 23, 125),
            new Ellipsoid(-705, -152, -260, 145, 22, 130),
            new Ellipsoid(-1_070, -150, -568, 115, 21, 100),
            new Ellipsoid(-931, -148, 991, 150, 23, 130),
            new Ellipsoid(712, -145, 965, 145, 22, 125),
            new Ellipsoid(1_166, -142, 889, 100, 20, 90),
            new Ellipsoid(270, -143, 688, 95, 20, 85),
            new Ellipsoid(-705, -140, 1_090, 95, 20, 85),
            new Ellipsoid(-1_220, -145, -325, 100, 20, 90),
            new Ellipsoid(-1_137, -145, -446, 90, 20, 80),
            // Connected passage network between the major Lost River sub-areas.
            new Tunnel(-625, -150, 285, -920, -150, 425, 16),
            new Tunnel(-625, -150, 285, -705, -152, -260, 18),
            new Tunnel(-705, -152, -260, -1_070, -150, -568, 18),
            new Tunnel(-1_070, -150, -568, -1_111, -150, -655, 16),
            new Tunnel(-920, -150, 425, -931, -148, 991, 17),
            new Tunnel(-931, -148, 991, 712, -145, 965, 18),
            new Tunnel(712, -145, 965, 1_166, -142, 889, 16),
            new Tunnel(-920, -150, 425, -1_280, -150, 400, 15),
            new Tunnel(712, -145, 965, 270, -143, 688, 15),
            new Tunnel(-705, -140, 1_090, -931, -148, 991, 15),
            new Tunnel(-1_220, -145, -325, -1_137, -145, -446, 13),
            new Tunnel(-1_137, -145, -446, -1_070, -150, -568, 13),
            // Vertical route connections from the mapped surface entrances.
            mappedEntrance(-1_280, -970, 400, -920, -150, 425, 10),
            mappedEntrance(270, -909, 688, 270, -143, 688, 9),
            mappedEntrance(-705, -565, 1_090, -931, -148, 991, 9),
            mappedEntrance(1_166, -410, 889, 1_166, -142, 889, 9),
            mappedEntrance(1_060, -520, 920, 1_166, -142, 889, 9),
            mappedEntrance(-1_220, -610, -325, -1_220, -145, -325, 9),
            mappedEntrance(-1_137, -613, -446, -1_137, -145, -446, 9),
            // Keep the dedicated-server laboratory shaft away from the structure.
            new Tunnel(-1_200, -76, -655, -1_200, -140, -655, 9),

            // Inactive Lava Zone beneath the central thermal-plant area.
            new Ellipsoid(-75, -162, 5, 170, 24, 145),
            new Ellipsoid(110, -170, -90, 100, 18, 88),
            new Tunnel(-10, -166, 80, 75, -169, 5, 15),
            new Tunnel(-75, 62, 5, -75, -148, 5, 10),
            new Tunnel(110, -130, -90, 110, -160, -90, 8),

            // Lava Lakes below the Inactive Lava Zone, with two broad halls.
            new Ellipsoid(162, -184, -159, 150, 10, 132),
            new Ellipsoid(65, -184, -190, 88, 9, 75),
            new Tunnel(140, -184, -150, 70, -184, -100, 13),
            new Tunnel(162, -165, -159, 162, -181, -159, 8),
            // Primary Containment Facility aquarium and its Lava Lakes approach.
            new Ellipsoid(200, -183, -222, 95, 10, 90),
            new Tunnel(162, -184, -159, 200, -183, -222, 24),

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
            new Ellipsoid(-929, -128, -760, 48, 16, 44),
            new Tunnel(-929, -70, -760, -929, -119, -760, 8),

            // Blood Kelp trench and its lower side chambers.
            new Ellipsoid(-1_050, -135, -470, 86, 23, 175),
            new Ellipsoid(-1_145, -149, -620, 72, 18, 92),
            new Tunnel(-1_060, -139, -520, -1_130, -147, -600, 12),
            new Tunnel(-1_050, -55, -470, -1_050, -118, -470, 8),
            // Deep northern Blood Kelp alien sanctuary.
            new Ellipsoid(-554, -135, 1_518, 48, 16, 44),
            new Tunnel(-554, -78, 1_518, -554, -126, 1_518, 8),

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
            new Ellipsoid(-1_190, -132, 1_128, 46, 16, 42),
            new Tunnel(-1_190, -58, 1_128, -1_190, -120, 1_128, 8),
            new Ellipsoid(-1_550, -145, -780, 120, 23, 105),
            new Tunnel(-1_550, -110, -780, -1_550, -137, -780, 11),

            // Grand Reef cave pockets and small Safe Shallows caverns.
            new Ellipsoid(-800, -132, -1_250, 76, 20, 70),
            new Tunnel(-800, -95, -1_250, -800, -121, -1_250, 8),
            new Ellipsoid(-50, -58, 10, 42, 13, 38),
            new Tunnel(-50, 48, 10, -50, -45, 10, 7),

            // Mapped Kelp Forest Caves entrances. The passages converge on
            // three connected chambers instead of creating isolated holes.
            new Ellipsoid(-40, -88, 460, 92, 18, 82),
            new Ellipsoid(5, -88, 255, 86, 17, 72),
            new Ellipsoid(230, -96, 610, 108, 19, 92),
            mappedEntrance(-25, -40, 470, -40, -88, 460, 7),
            mappedEntrance(-110, -55, 450, -40, -88, 460, 7),
            mappedEntrance(55, -60, 475, -40, -88, 460, 7),
            mappedEntrance(-90, -60, 265, 5, -88, 255, 7),
            mappedEntrance(80, -80, 245, 5, -88, 255, 7),
            mappedEntrance(205, -70, 570, 230, -96, 610, 7),
            mappedEntrance(300, -75, 635, 230, -96, 610, 7),
            mappedEntrance(180, -80, 630, 230, -96, 610, 7),

            // Grassy Plateaus cave clusters and their mapped entrances.
            new Ellipsoid(250, -110, 290, 82, 18, 66),
            new Ellipsoid(-650, -120, -150, 140, 19, 92),
            new Ellipsoid(90, -125, -660, 100, 19, 90),
            mappedEntrance(250, -100, 290, 250, -110, 290, 8),
            mappedEntrance(-505, -100, -100, -650, -120, -150, 8),
            mappedEntrance(-700, -115, -100, -650, -120, -150, 8),
            mappedEntrance(65, -115, -610, 90, -125, -660, 8),
            mappedEntrance(115, -120, -715, 90, -125, -660, 8),
            mappedEntrance(-625, -125, -195, -650, -120, -150, 8),
            mappedEntrance(-645, -125, -150, -650, -120, -150, 8),
            mappedEntrance(-800, -130, -150, -650, -120, -150, 8),
            mappedEntrance(-680, -130, -140, -650, -120, -150, 8),

            // Mushroom Forest entrances: Giant Tree Mushroom, NE cave and
            // the north-western fissure.
            new Ellipsoid(740, -145, 580, 86, 18, 76),
            mappedEntrance(-855, -78, 575, -870, -120, 580, 7),
            mappedEntrance(-855, -150, 575, -870, -120, 580, 8),
            mappedEntrance(-890, -155, 590, -870, -120, 580, 8),
            mappedEntrance(-850, -155, 595, -870, -120, 580, 8),
            mappedEntrance(740, -185, 580, 740, -145, 580, 8),
            mappedEntrance(-990, -190, 710, -990, -145, 710, 8),

            // Mountain Island surface and underwater cave access.
            new Ellipsoid(280, -145, 1_000, 104, 22, 86),
            mappedEntrance(335, 10, 1_025, 280, -145, 1_000, 9),
            mappedEntrance(240, -120, 970, 280, -145, 1_000, 9),

            // Sea Treader's Tunnel Caves, connected to both mapped mouths.
            new Ellipsoid(-1_230, -150, -755, 145, 22, 122),
            mappedEntrance(-1_200, -210, -830, -1_230, -150, -755, 9),
            mappedEntrance(-1_260, -320, -680, -1_230, -150, -755, 9),

            // Bulb Zone cave network with five mapped openings.
            new Ellipsoid(1_050, -145, 600, 188, 23, 112),
            mappedEntrance(910, -220, 615, 1_050, -145, 600, 8),
            mappedEntrance(910, -220, 650, 1_050, -145, 600, 8),
            mappedEntrance(1_215, -230, 565, 1_050, -145, 600, 8),
            mappedEntrance(860, -235, 520, 1_050, -145, 600, 8),
            mappedEntrance(1_205, -250, 560, 1_050, -145, 600, 8),

            // Underwater Islands cave opening.
            mappedEntrance(-73, -232, 824, -120, -145, 850, 8),

            // Dunes sinkholes and the Sea Crown cave system.
            new Ellipsoid(-1_530, -165, 620, 178, 24, 158),
            mappedEntrance(-1_640, -255, 700, -1_530, -165, 620, 9),
            mappedEntrance(-1_620, -270, 775, -1_530, -165, 620, 9),
            mappedEntrance(-1_490, -340, 580, -1_530, -165, 620, 9),
            mappedEntrance(-1_500, -400, 530, -1_530, -165, 620, 9),
            mappedEntrance(-1_470, -400, 465, -1_530, -165, 620, 9),
            mappedEntrance(-1_475, -415, 515, -1_530, -165, 620, 9),

            // Mountain Caves entrances and the deeper eastern chamber.
            new Ellipsoid(980, -165, 1_370, 205, 25, 178),
            new Ellipsoid(1_315, -175, 1_320, 92, 20, 86),
            mappedEntrance(985, -285, 1_385, 980, -165, 1_370, 8),
            mappedEntrance(885, -295, 1_515, 980, -165, 1_370, 8),
            mappedEntrance(860, -345, 1_360, 980, -165, 1_370, 8),
            mappedEntrance(960, -350, 1_200, 980, -165, 1_370, 8),
            mappedEntrance(1_085, -366, 1_325, 980, -165, 1_370, 8),
            mappedEntrance(1_315, -430, 1_320, 1_315, -175, 1_320, 9),

            // Blood Kelp cave branches.
            new Ellipsoid(-1_320, -170, -260, 74, 20, 72),
            mappedEntrance(-1_025, -370, -610, -1_060, -170, -530, 8),
            mappedEntrance(-1_150, -395, -510, -1_060, -170, -530, 8),
            mappedEntrance(-950, -420, -580, -1_060, -170, -530, 8),
            mappedEntrance(-1_320, -435, -260, -1_320, -170, -260, 8),
            mappedEntrance(-1_015, -435, -500, -1_060, -170, -530, 8),
            mappedEntrance(-1_065, -440, -530, -1_060, -170, -530, 8),

            // Deep Grand Reef and Grand Reef cave entrances.
            new Ellipsoid(-650, -175, -1_200, 224, 24, 206),
            new Ellipsoid(-840, -180, -1_335, 105, 18, 98),
            mappedEntrance(-710, -375, -1_190, -650, -175, -1_200, 9),
            mappedEntrance(-650, -390, -1_100, -650, -175, -1_200, 9),
            mappedEntrance(-640, -390, -1_205, -650, -175, -1_200, 9),
            mappedEntrance(-670, -400, -1_280, -650, -175, -1_200, 9),
            mappedEntrance(-510, -420, -1_220, -650, -175, -1_200, 9),
            mappedEntrance(-460, -440, -1_020, -650, -175, -1_200, 9),
            mappedEntrance(-840, -450, -1_335, -840, -180, -1_335, 9),
            new Ellipsoid(-756, -175, -1_444, 88, 20, 80),
            mappedEntrance(-756, -430, -1_444, -756, -175, -1_444, 8)
    );

    private static Tunnel mappedEntrance(
            int entranceX,
            int gameY,
            int entranceZ,
            int chamberX,
            int chamberY,
            int chamberZ,
            int radius
    ) {
        // The original map uses hundreds of metres of vertical range. The
        // Minecraft dimension compresses that range into its -192..191 build
        // limits, while retaining the depth ordering and cave separation.
        int depthMetres = Math.max(0, -gameY);
        int mappedBottomY = Math.max(
                CraterTerrain.MIN_Y + 10,
                -80 - (int) Math.round((depthMetres - 40) * 0.28)
        );
        int endY = Math.min(chamberY, mappedBottomY);
        return new Tunnel(entranceX, 150, entranceZ, chamberX, endY, chamberZ, radius);
    }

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

        // The terrain height calculation samples several biome boundaries and noise fields.
        // Cache it per column: many cave ellipsoids/tunnels overlap the same 16x16 chunk.
        int[][] floorHeights = new int[16][16];
        for (int localX = 0; localX < 16; localX++) {
            for (int localZ = 0; localZ < 16; localZ++) {
                floorHeights[localX][localZ] =
                        CraterTerrain.floorHeight(chunkMinX + localX, chunkMinZ + localZ);
            }
        }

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
                    int floorY = floorHeights[x - chunkMinX][z - chunkMinZ];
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
