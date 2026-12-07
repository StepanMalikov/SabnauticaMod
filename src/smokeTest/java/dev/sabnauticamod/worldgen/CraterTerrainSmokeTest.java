package dev.sabnauticamod.worldgen;

/**
 * Dependency-free geometry, cave-volume and biome-layout smoke tests run by Gradle.
 */
public final class CraterTerrainSmokeTest {
    private CraterTerrainSmokeTest() {
    }

    public static void main(String[] args) {
        verifyTerrainProfile();
        verifyBiomeLayout();
        verifyCaveVolumes();
    }

    private static void verifyTerrainProfile() {
        int center = CraterTerrain.floorHeight(0, 0);
        int trench = CraterTerrain.floorHeight(-1_050, -470);
        int rim = CraterTerrain.floorHeight(2_020, 0);
        int abyss = CraterTerrain.floorHeight(2_500, 0);
        int repeated = CraterTerrain.floorHeight(1_234, -876);
        int floatingIsland = CraterTerrain.floorHeight(-732, -1_096);
        int mountainIsland = CraterTerrain.floorHeight(359, 1_037);
        int underwaterIsland = CraterTerrain.floorHeight(-102, 860);

        require(center >= 40 && center <= 54, "Safe Shallows center is outside its new shallow start basin: " + center);
        require(trench <= -85, "Blood Kelp trench is not deep enough: " + trench);
        require(rim > CraterTerrain.SEA_LEVEL + 30, "Crater rim must rise above the waterline: " + rim);
        require(abyss <= -175, "Outer abyss must be substantially deeper than the basin: " + abyss);
        require(repeated == CraterTerrain.floorHeight(1_234, -876), "Terrain profile is not deterministic");
        require(floatingIsland == CraterTerrain.SEA_LEVEL + 85,
                "Floating Island should reach 85 m above sea level: " + floatingIsland);
        require(mountainIsland == CraterTerrain.SEA_LEVEL + 155,
                "Mountain Island should reach 155 m above sea level: " + mountainIsland);
        require(mountainIsland > floatingIsland,
                "Mountain Island should be higher than Floating Island: " + mountainIsland);
        require(underwaterIsland < CraterTerrain.SEA_LEVEL,
                "Underwater Islands must remain submerged: " + underwaterIsland);
        require(CraterTerrain.floorHeight(0, 0) != CraterTerrain.floorHeight(384, 0),
                "Terrain detail is unexpectedly flat");
        int shallowSide = CraterTerrain.floorHeight(0, 559);
        int kelpSide = CraterTerrain.floorHeight(0, 560);
        require(Math.abs(shallowSide - kelpSide) <= 2,
                "Safe Shallows/Kelp Forest boundary has a hard terrain step: " + shallowSide + " -> " + kelpSide);

        System.out.println("Crater terrain smoke test passed.");
        System.out.println("Center=" + center + ", trench=" + trench + ", rim=" + rim + ", abyss=" + abyss
                + ", Floating Island=" + floatingIsland + ", Mountain Island=" + mountainIsland
                + ", Underwater Islands=" + underwaterIsland);
    }

    private static void verifyBiomeLayout() {
        expect(CraterBiomeLayout.Region.SAFE_SHALLOWS, 0, 40, 0);
        expect(CraterBiomeLayout.Region.KELP_FOREST, -300, 40, 250);
        expect(CraterBiomeLayout.Region.GRASSY_PLATEAUS, 350, 40, 80);
        expect(CraterBiomeLayout.Region.MUSHROOM_FOREST, -870, 40, 580);
        expect(CraterBiomeLayout.Region.NORTHEASTERN_MUSHROOM_FOREST, 650, 40, 480);
        expect(CraterBiomeLayout.Region.SPARSE_REEF, -730, 40, -770);
        expect(CraterBiomeLayout.Region.GRAND_REEF, -800, 40, -1270);
        expect(CraterBiomeLayout.Region.GRAND_REEF, -270, 40, -780);
        expect(CraterBiomeLayout.Region.DUNES, -1400, 40, 100);
        expect(CraterBiomeLayout.Region.CRASH_ZONE, 1100, 40, 80);
        expect(CraterBiomeLayout.Region.CRASH_ZONE, 428, 40, -528);
        expect(CraterBiomeLayout.Region.JELLYSHROOM_CAVES, 110, -135, -370);
        expect(CraterBiomeLayout.Region.LOST_RIVER, -1111, -150, -655);
        expect(CraterBiomeLayout.Region.LOST_RIVER, -775, -155, -350);
        expect(CraterBiomeLayout.Region.LOST_RIVER, 243, -145, 744);
        expect(CraterBiomeLayout.Region.LOST_RIVER, -885, -142, 861);
        expect(CraterBiomeLayout.Region.INACTIVE_LAVA_ZONE, -75, -165, 5);
        expect(CraterBiomeLayout.Region.BULB_ZONE, 1180, 40, 760);
        expect(CraterBiomeLayout.Region.MOUNTAINS, 1050, 40, 1330);
        expect(CraterBiomeLayout.Region.UNDERWATER_ISLANDS, -100, 40, 850);
        expect(CraterBiomeLayout.Region.SEA_TREADERS_PATH, -1400, 40, -780);
        expect(CraterBiomeLayout.Region.CRAG_FIELD, -50, 40, -1300);
        expect(CraterBiomeLayout.Region.DEEP_GRAND_REEF, -680, -120, -950);
        expect(CraterBiomeLayout.Region.NORTHERN_BLOOD_KELP, -570, 40, 1390);
        expect(CraterBiomeLayout.Region.BLOOD_KELP_TRENCH, -1050, 40, -470);
        expect(CraterBiomeLayout.Region.DEEP_SPARSE_REEF, -929, -100, -760);
        expect(CraterBiomeLayout.Region.CRASH_ZONE_MESAS, 650, 40, -1000);
        expect(CraterBiomeLayout.Region.FLOATING_ISLAND, -732, 70, -1096);
        expect(CraterBiomeLayout.Region.MOUNTAIN_ISLAND, 359, 70, 1037);
        expect(CraterBiomeLayout.Region.CRATER_EDGE, 2400, 40, 0);
        expect(CraterBiomeLayout.Region.KELP_FOREST_CAVES, -300, -92, 250);
        expect(CraterBiomeLayout.Region.MUSHROOM_FOREST_CAVES, -870, -112, 580);
        expect(CraterBiomeLayout.Region.SAFE_SHALLOWS_CAVES, -50, -58, 10);
        expect(CraterBiomeLayout.Region.GRASSY_PLATEAUS_CAVES, 330, -108, 40);
        expect(CraterBiomeLayout.Region.SEA_TREADERS_TUNNEL_CAVES, -1550, -145, -780);
        expect(CraterBiomeLayout.Region.UNDERWATER_ISLANDS_CAVES, -120, -125, 850);
        expect(CraterBiomeLayout.Region.MOUNTAINS_CAVES, 1050, -126, 1240);
        expect(CraterBiomeLayout.Region.BULB_ZONE_CAVES, 1150, -130, 750);
        expect(CraterBiomeLayout.Region.GRAND_REEF_CAVES, -800, -132, -1250);
        expect(CraterBiomeLayout.Region.DUNES_CAVES, -1400, -126, 100);
        expect(CraterBiomeLayout.Region.BLOOD_KELP_CAVES, -1050, -135, -470);
        expect(CraterBiomeLayout.Region.LAVA_LAKES, 162, -184, -159);
        expect(CraterBiomeLayout.Region.LAVA_LAKES, 200, -183, -222);
        expect(CraterBiomeLayout.Region.MUSHROOM_FOREST_CAVES, -870, -112, 580);
        expect(CraterBiomeLayout.Region.MUSHROOM_FOREST_CAVES, -872, -112, 580);
        expect(CraterBiomeLayout.Region.MUSHROOM_FOREST_CAVES, -876, -116, 584);
        expect(CraterBiomeLayout.Region.LOST_RIVER, -625, -150, 285);
        expect(CraterBiomeLayout.Region.LOST_RIVER, -920, -150, 425);
        expect(CraterBiomeLayout.Region.LOST_RIVER, -705, -152, -260);
        expect(CraterBiomeLayout.Region.LOST_RIVER, -1_070, -150, -568);
        expect(CraterBiomeLayout.Region.LOST_RIVER, -931, -148, 991);
        expect(CraterBiomeLayout.Region.LOST_RIVER, 712, -145, 965);
        expect(CraterBiomeLayout.Region.LOST_RIVER, 1_166, -142, 889);
        expect(CraterBiomeLayout.Region.LOST_RIVER, 270, -143, 688);
        expect(CraterBiomeLayout.Region.LOST_RIVER, -705, -140, 1_090);
        expect(CraterBiomeLayout.Region.LOST_RIVER, -1_220, -145, -325);
        expect(CraterBiomeLayout.Region.LOST_RIVER, -1_137, -145, -446);
        expect(CraterBiomeLayout.Region.DEEP_GRAND_REEF, -840, -140, -1_335);
        expect(CraterBiomeLayout.Region.JELLYSHROOM_CAVES, -725, -118, 0);
        expect(CraterBiomeLayout.Region.JELLYSHROOM_CAVES, -495, -123, 15);
        expect(CraterBiomeLayout.Region.JELLYSHROOM_CAVES, -360, -130, -225);
        expect(CraterBiomeLayout.Region.SEA_TREADERS_TUNNEL_CAVES, -1_260, -145, -680);
        expect(CraterBiomeLayout.Region.SEA_TREADERS_TUNNEL_CAVES, -1_200, -145, -830);
        expect(CraterBiomeLayout.Region.DUNES_CAVES, -1_500, -120, 500);

        System.out.println("Crater biome-layout smoke test passed for all 37 regions.");
    }

    private static void verifyCaveVolumes() {
        require(CraterCaveGeometry.contains(110, -132, -370),
                "Jellyshroom main chamber is missing");
        require(CraterCaveGeometry.contains(185, -136, -415),
                "Jellyshroom connecting tunnel is missing");
        require(CraterCaveGeometry.contains(110, -50, -370),
                "Jellyshroom access shaft is missing");
        require(CraterCaveGeometry.contains(-1_111, -150, -655),
                "Lost River laboratory region is missing");
        require(CraterCaveGeometry.contains(-625, -150, 285),
                "Lost River Junction is missing");
        require(CraterCaveGeometry.contains(-920, -150, 425),
                "Lost River Tree Cove is missing");
        require(CraterCaveGeometry.contains(-705, -152, -260),
                "Lost River Bone Fields are missing");
        require(CraterCaveGeometry.contains(-1_070, -150, -568),
                "Lost River Ancient Skeleton branch is missing");
        require(CraterCaveGeometry.contains(-931, -148, 991),
                "Lost River Ghost Forest is missing");
        require(CraterCaveGeometry.contains(712, -145, 965),
                "Lost River Mountains Corridor is missing");
        require(CraterCaveGeometry.contains(-1_220, -145, -325),
                "Lost River Blood Kelp Trench entrance is missing");
        require(CraterCaveGeometry.contains(-1_137, -145, -446),
                "Lost River Ghost Canyon entrance is missing");
        require(CraterCaveGeometry.contains(-1_230, -150, -755),
                "Sea Treader's Tunnel Caves chamber is missing");
        require(CraterCaveGeometry.contains(-1_530, -165, 620),
                "Dunes sinkhole cave chamber is missing");
        require(CraterCaveGeometry.contains(-725, -118, 0)
                        && CraterCaveGeometry.contains(-495, -123, 15)
                        && CraterCaveGeometry.contains(-360, -130, -225),
                "One or more additional Jellyshroom entrances are missing");
        require(CraterCaveGeometry.contains(-775, -152, -350),
                "Lost River connecting tunnel is missing");
        require(CraterCaveGeometry.contains(-1_111, -105, -655),
                "Lost River access shaft is missing");
        require(CraterCaveGeometry.contains(243, -145, 744),
                "Lost River northern branch is missing");
        require(CraterCaveGeometry.contains(-885, -142, 861),
                "Lost River Ghost Forest branch is missing");
        require(CraterCaveGeometry.contains(-75, -162, 5),
                "Lava Zone chamber is missing");
        require(CraterCaveGeometry.contains(35, -168, 45),
                "Lava Zone connecting tunnel is missing");
        require(CraterCaveGeometry.contains(-75, -85, 5),
                "Lava Zone access shaft is missing");
        require(CraterCaveGeometry.contains(200, -183, -222),
                "Primary Containment Facility aquarium is missing");
        require(CraterCaveGeometry.contains(180, -184, -190),
                "Primary Containment Facility access passage is missing");
        require(!CraterCaveGeometry.contains(0, -100, 0),
                "Cave profile unexpectedly carves the crater center");
        require(!CraterCaveGeometry.contains(1_000, -100, 0),
                "Legacy Jellyshroom chamber should not remain in the wrong quadrant");

        // The Jellyshroom chamber crosses the X=128 chunk boundary.
        require(chunkContainsCaveCell(112, -384, 127, -132, -370),
                "Cave cells are missing at the east edge of the western chunk");
        require(chunkContainsCaveCell(128, -384, 128, -132, -370),
                "Cave cells are missing at the west edge of the eastern chunk");

        System.out.println("Crater cave-volume, shaft and chunk-boundary smoke tests passed.");
    }

    private static boolean chunkContainsCaveCell(
            int chunkMinX,
            int chunkMinZ,
            int targetX,
            int targetY,
            int targetZ
    ) {
        boolean[] found = {false};
        CraterCaveGeometry.forEachCaveCellInChunk(
                chunkMinX,
                chunkMinZ,
                CraterTerrain.MIN_Y,
                CraterTerrain.MAX_Y - CraterTerrain.MIN_Y,
                (x, y, z) -> {
                    if (x == targetX && y == targetY && z == targetZ) {
                        found[0] = true;
                    }
                }
        );
        return found[0];
    }

    private static void expect(CraterBiomeLayout.Region expected, int x, int y, int z) {
        CraterBiomeLayout.Region actual = CraterBiomeLayout.at(x, y, z);
        require(actual == expected, "Expected " + expected + " at " + x + "," + y + "," + z + ", got " + actual);
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
