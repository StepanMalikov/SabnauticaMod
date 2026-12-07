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
        int trench = CraterTerrain.floorHeight(0, 1_400);
        int rim = CraterTerrain.floorHeight(1_840, 0);
        int abyss = CraterTerrain.floorHeight(2_500, 0);
        int repeated = CraterTerrain.floorHeight(1_234, -876);
        int floatingIsland = CraterTerrain.floorHeight(-732, -1_096);
        int mountainIsland = CraterTerrain.floorHeight(359, 1_037);
        int underwaterIsland = CraterTerrain.floorHeight(-102, 860);

        require(center >= 15 && center <= 33, "Safe Shallows center is outside its expected shallow shelf: " + center);
        require(trench >= -70 && trench <= -20, "Outer basin is not deep enough: " + trench);
        require(rim > CraterTerrain.SEA_LEVEL + 30, "Crater rim must rise above the waterline: " + rim);
        require(abyss <= -175, "Outer abyss must be substantially deeper than the basin: " + abyss);
        require(repeated == CraterTerrain.floorHeight(1_234, -876), "Terrain profile is not deterministic");
        require(floatingIsland > CraterTerrain.SEA_LEVEL,
                "Floating Island should rise above the waterline: " + floatingIsland);
        require(mountainIsland > floatingIsland,
                "Mountain Island should be higher than Floating Island: " + mountainIsland);
        require(underwaterIsland < CraterTerrain.SEA_LEVEL,
                "Underwater Islands must remain submerged: " + underwaterIsland);
        require(CraterTerrain.floorHeight(0, 0) != CraterTerrain.floorHeight(384, 0),
                "Terrain detail is unexpectedly flat");

        System.out.println("Crater terrain smoke test passed.");
        System.out.println("Center=" + center + ", basin=" + trench + ", rim=" + rim + ", abyss=" + abyss
                + ", Floating Island=" + floatingIsland + ", Mountain Island=" + mountainIsland
                + ", Underwater Islands=" + underwaterIsland);
    }

    private static void verifyBiomeLayout() {
        expect(CraterBiomeLayout.Region.SAFE_SHALLOWS, 0, 40, 0);
        expect(CraterBiomeLayout.Region.KELP_FOREST, 800, 40, 0);
        expect(CraterBiomeLayout.Region.GRASSY_PLATEAUS, 1100, 40, 0);
        expect(CraterBiomeLayout.Region.MUSHROOM_FOREST, -1450, 40, -300);
        expect(CraterBiomeLayout.Region.NORTHEASTERN_MUSHROOM_FOREST, 900, 40, 500);
        expect(CraterBiomeLayout.Region.SPARSE_REEF, -1450, 40, 300);
        expect(CraterBiomeLayout.Region.GRAND_REEF, -1900, 40, 500);
        expect(CraterBiomeLayout.Region.DUNES, 1950, 40, -200);
        expect(CraterBiomeLayout.Region.CRASH_ZONE, 1900, 40, 500);
        expect(CraterBiomeLayout.Region.JELLYSHROOM_CAVES, 1000, -100, 0);
        expect(CraterBiomeLayout.Region.LOST_RIVER, 2050, -155, 400);
        expect(CraterBiomeLayout.Region.INACTIVE_LAVA_ZONE, 350, -165, -350);
        expect(CraterBiomeLayout.Region.BULB_ZONE, 1180, 40, 760);
        expect(CraterBiomeLayout.Region.MOUNTAINS, 690, 40, 1310);
        expect(CraterBiomeLayout.Region.UNDERWATER_ISLANDS, -100, 40, 1030);
        expect(CraterBiomeLayout.Region.SEA_TREADERS_PATH, -1250, 40, -1050);
        expect(CraterBiomeLayout.Region.CRAG_FIELD, -100, 40, 1550);
        expect(CraterBiomeLayout.Region.DEEP_GRAND_REEF, -720, -120, -1080);
        expect(CraterBiomeLayout.Region.NORTHERN_BLOOD_KELP, -639, 40, 1187);
        expect(CraterBiomeLayout.Region.BLOOD_KELP_TRENCH, -1150, 40, -445);
        expect(CraterBiomeLayout.Region.DEEP_SPARSE_REEF, -880, -100, -790);
        expect(CraterBiomeLayout.Region.CRASH_ZONE_MESAS, 560, 40, -1080);
        expect(CraterBiomeLayout.Region.FLOATING_ISLAND, -732, 70, -1096);
        expect(CraterBiomeLayout.Region.MOUNTAIN_ISLAND, 359, 70, 1037);
        expect(CraterBiomeLayout.Region.CRATER_EDGE, 2400, 40, 0);
        expect(CraterBiomeLayout.Region.KELP_FOREST_CAVES, 690, -92, 80);
        expect(CraterBiomeLayout.Region.MUSHROOM_FOREST_CAVES, -1150, -108, -820);
        expect(CraterBiomeLayout.Region.SAFE_SHALLOWS_CAVES, 250, -70, 200);
        expect(CraterBiomeLayout.Region.GRASSY_PLATEAUS_CAVES, 1080, -105, 620);
        expect(CraterBiomeLayout.Region.SEA_TREADERS_TUNNEL_CAVES, -1450, -136, 250);
        expect(CraterBiomeLayout.Region.UNDERWATER_ISLANDS_CAVES, -205, -105, 930);
        expect(CraterBiomeLayout.Region.MOUNTAINS_CAVES, 700, -110, 1300);
        expect(CraterBiomeLayout.Region.BULB_ZONE_CAVES, 1260, -122, 930);
        expect(CraterBiomeLayout.Region.GRAND_REEF_CAVES, -1700, -120, 550);
        expect(CraterBiomeLayout.Region.DUNES_CAVES, 1900, -115, -250);
        expect(CraterBiomeLayout.Region.BLOOD_KELP_CAVES, -1260, -145, 760);
        expect(CraterBiomeLayout.Region.LAVA_LAKES, 455, -185, -620);

        System.out.println("Crater biome-layout smoke test passed for all 37 regions.");
    }

    private static void verifyCaveVolumes() {
        require(CraterCaveGeometry.contains(1_000, -100, 0),
                "Jellyshroom main chamber is missing");
        require(CraterCaveGeometry.contains(1_115, -107, 87),
                "Jellyshroom connecting tunnel is missing");
        require(CraterCaveGeometry.contains(1_000, -40, 0),
                "Jellyshroom access shaft is missing");
        require(CraterCaveGeometry.contains(2_050, -155, 400),
                "Lost River chamber is missing");
        require(CraterCaveGeometry.contains(2_067, -156, 515),
                "Lost River connecting tunnel is missing");
        require(CraterCaveGeometry.contains(2_050, -110, 400),
                "Lost River access shaft is missing");
        require(CraterCaveGeometry.contains(350, -165, -350),
                "Lava Zone chamber is missing");
        require(CraterCaveGeometry.contains(467, -169, -396),
                "Lava Zone connecting tunnel is missing");
        require(CraterCaveGeometry.contains(520, -80, -420),
                "Lava Zone access shaft is missing");
        require(!CraterCaveGeometry.contains(0, -100, 0),
                "Cave profile unexpectedly carves the crater center");
        require(!CraterCaveGeometry.contains(1_000, -100, 300),
                "Jellyshroom chamber extends beyond its expected boundary");

        // The Jellyshroom chamber crosses the X=1024 chunk boundary.
        // Confirm that both adjacent chunks enumerate the cave cells that
        // touch their respective sides of the border.
        require(chunkContainsCaveCell(992, 0, 1_007, -100, 0),
                "Cave cells are missing at the east edge of the western chunk");
        require(chunkContainsCaveCell(1_008, 0, 1_008, -100, 0),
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
