package dev.sabnauticamod.worldgen;

/**
 * Dependency-free geometry and biome-layout smoke test run by Gradle.
 */
public final class CraterTerrainSmokeTest {
    private CraterTerrainSmokeTest() {
    }

    public static void main(String[] args) {
        verifyTerrainProfile();
        verifyBiomeLayout();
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
        expect(CraterBiomeLayout.Region.LOST_RIVER, 300, -120, 300);
        expect(CraterBiomeLayout.Region.LAVA_ZONE, 300, -160, 300);

        System.out.println("Crater biome-layout smoke test passed for all 11 regions.");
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
