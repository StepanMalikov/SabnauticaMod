package dev.sabnauticamod.worldgen;

/**
 * Dependency-free geometry smoke test run by the Gradle verifyCraterProfile task.
 */
public final class CraterTerrainSmokeTest {
    private CraterTerrainSmokeTest() {
    }

    public static void main(String[] args) {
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

        System.out.println("CraterTerrain smoke test passed.");
        System.out.println("Center=" + center + ", basin=" + trench + ", rim=" + rim + ", abyss=" + abyss);
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
