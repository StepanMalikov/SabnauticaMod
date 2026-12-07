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

        require(center >= 15 && center <= 33, "Safe Shallows center is outside its expected shallow shelf: " + center);
        require(trench >= -70 && trench <= -20, "Outer basin is not deep enough: " + trench);
        require(rim > CraterTerrain.SEA_LEVEL + 30, "Crater rim must rise above the waterline: " + rim);
        require(abyss <= -175, "Outer abyss must be substantially deeper than the basin: " + abyss);
        require(repeated == CraterTerrain.floorHeight(1_234, -876), "Terrain profile is not deterministic");
        require(CraterTerrain.floorHeight(0, 0) != CraterTerrain.floorHeight(384, 0),
                "Terrain detail is unexpectedly flat");

        System.out.println("Crater terrain smoke test passed.");
        System.out.println("Center=" + center + ", basin=" + trench + ", rim=" + rim + ", abyss=" + abyss);
    }

    private static void verifyBiomeLayout() {
        expect(CraterBiomeLayout.Region.SAFE_SHALLOWS, 0, 40, 0);
        expect(CraterBiomeLayout.Region.KELP_FOREST, 800, 40, 0);
        expect(CraterBiomeLayout.Region.GRASSY_PLATEAUS, 1_100, 40, 0);
        expect(CraterBiomeLayout.Region.MUSHROOM_FOREST, -1_450, 40, -300);
        expect(CraterBiomeLayout.Region.SPARSE_REEF, -1_450, 40, 300);
        expect(CraterBiomeLayout.Region.GRAND_REEF, -1_900, 40, 500);
        expect(CraterBiomeLayout.Region.BLOOD_KELP, -1_900, 40, -500);
        expect(CraterBiomeLayout.Region.CRASH_ZONE, 1_900, 40, 500);
        expect(CraterBiomeLayout.Region.DUNES, 2_200, 40, -200);
        expect(CraterBiomeLayout.Region.JELLYSHROOM_CAVES, 1_000, -100, 0);
        expect(CraterBiomeLayout.Region.LOST_RIVER, 2_050, -155, 400);
        expect(CraterBiomeLayout.Region.LAVA_ZONE, 350, -165, -350);

        System.out.println("Crater biome-layout smoke test passed for all 12 regions.");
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
