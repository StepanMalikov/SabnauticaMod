package dev.sabnauticamod.worldgen;

/** Coordinate-based biome regions for the Subnautica 4546B crater. */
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
    private CraterBiomeLayout() {}

    public static Region at(int x, int y, int z) {
        double radius = Math.hypot((double)x, (double)z);

        if (y < -180 && near(x,z,455,-620,105,100)) return Region.LAVA_LAKES;
        if (y < -90 && near(x,z,-720,-1080,260,260)) return Region.DEEP_GRAND_REEF;
        if (y < -65 && near(x,z,-880,-790,190,180)) return Region.DEEP_SPARSE_REEF;
        if (y < -75 && near(x,z,1000,0,230,205)) return Region.JELLYSHROOM_CAVES;
        if (y < -65 && near(x,z,250,200,115,105)) return Region.SAFE_SHALLOWS_CAVES;
        if (y < -70 && near(x,z,710,5,125,120)) return Region.KELP_FOREST_CAVES;
        if (y < -70 && near(x,z,1080,620,115,105)) return Region.GRASSY_PLATEAUS_CAVES;
        if (y < -70 && near(x,z,-1200,-860,170,150)) return Region.MUSHROOM_FOREST_CAVES;
        if (y < -70 && near(x,z,-1450,250,125,115)) return Region.SEA_TREADERS_TUNNEL_CAVES;
        if (y < -70 && near(x,z,-205,930,110,100)) return Region.UNDERWATER_ISLANDS_CAVES;
        if (y < -70 && near(x,z,700,1300,115,105)) return Region.MOUNTAINS_CAVES;
        if (y < -70 && near(x,z,1260,930,135,120)) return Region.BULB_ZONE_CAVES;
        if (y < -70 && near(x,z,-1700,550,135,125)) return Region.GRAND_REEF_CAVES;
        if (y < -70 && near(x,z,1900,-250,125,110)) return Region.DUNES_CAVES;
        if (y < -70 && near(x,z,-1260,760,150,135)) return Region.BLOOD_KELP_CAVES;

        if (y < -150 && radius < 700.0) return Region.INACTIVE_LAVA_ZONE;
        if (y < -110 && radius >= 1400.0 && radius < 2200.0) return Region.LOST_RIVER;

        if (y > -65 && near(x,z,-732,-1096,170,170)) return Region.FLOATING_ISLAND;
        if (y > -65 && near(x,z,359,1037,225,225)) return Region.MOUNTAIN_ISLAND;
        if (y > -65 && near(x,z,560,-1080,380,190)) return Region.CRASH_ZONE_MESAS;
        if (y > -65 && near(x,z,-639,1187,380,410)) return Region.NORTHERN_BLOOD_KELP;
        if (y > -65 && near(x,z,-1150,-445,250,285)) return Region.BLOOD_KELP_TRENCH;
        if (y > -65 && near(x,z,900,500,330,270)) return Region.NORTHEASTERN_MUSHROOM_FOREST;
        if (near(x,z,1180,760,330,260)) return Region.BULB_ZONE;
        if (near(x,z,690,1310,340,330)) return Region.MOUNTAINS;
        if (near(x,z,-100,1030,330,280)) return Region.UNDERWATER_ISLANDS;
        if (near(x,z,-1250,-1050,390,300)) return Region.SEA_TREADERS_PATH;
        if (near(x,z,-100,1550,360,250)) return Region.CRAG_FIELD;

        if (radius >= 2200.0) return Region.CRATER_EDGE;
        if (radius < 520.0) return Region.SAFE_SHALLOWS;
        if (radius < 950.0) return Region.KELP_FOREST;
        if (radius < 1320.0) return Region.GRASSY_PLATEAUS;
        if (radius < 1720.0) {
            if (near(x,z,-870,580,430,360) || (x < 0 && z < 0)) return Region.MUSHROOM_FOREST;
            if (x < 0) return Region.SPARSE_REEF;
            return Region.GRASSY_PLATEAUS;
        }
        if (x >= 0 && z >= 0) return Region.CRASH_ZONE;
        if (x >= 0) return Region.DUNES;
        if (z >= 0) return Region.GRAND_REEF;
        return Region.NORTHERN_BLOOD_KELP;
    }
    private static boolean near(int x,int z,int cx,int cz,int rx,int rz) {
        double dx=(double)(x-cx)/rx, dz=(double)(z-cz)/rz;
        return dx*dx+dz*dz<=1.0;
    }
}