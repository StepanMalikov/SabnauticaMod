package dev.sabnauticamod.worldgen;

import dev.sabnauticamod.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.chunk.ChunkAccess;

import java.util.List;

/**
 * Deterministic first-pass placement of 4546B flora and landmark structures.
 *
 * <p>Every placement is derived from absolute world coordinates. A feature is
 * clipped to the current chunk, so generating chunks in a different order does
 * not move or duplicate its blocks.</p>
 *
 * <p>Landmark X/Z positions are sourced from the Subnautica community map/wiki.
 * Structures are original Minecraft block reconstructions, not ripped game
 * meshes or textures. Flora species are represented by biome-specific block
 * palettes with dedicated custom blocks for the currently implemented species.</p>
 */
public final class CraterWorldFeatures {
    private static final BlockState WATER = Blocks.WATER.defaultBlockState();
    private static final BlockState SAND = Blocks.SAND.defaultBlockState();
    private static final BlockState GRAVEL = Blocks.GRAVEL.defaultBlockState();
    private static final BlockState CLAY = Blocks.CLAY.defaultBlockState();
    private static final BlockState RED_SAND = Blocks.RED_SAND.defaultBlockState();
    private static final BlockState MOSS = Blocks.MOSS_BLOCK.defaultBlockState();
    private static final BlockState STONE = Blocks.STONE.defaultBlockState();

    private static final BlockState[] EMPTY_FLORA = new BlockState[0];

    private static final BlockState[] SAFE_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.BLUE_PALM.get(),
            ModBlocks.REDWORT.get(),
            ModBlocks.VEINED_NETTLE.get(),
            ModBlocks.VIOLET_BEAU.get(),
            ModBlocks.SPOTTED_REEDS.get(),
            ModBlocks.WRITHING_WEED.get()
    );
    private static final BlockState[] KELP_FLORA = states(
            ModBlocks.CREEPVINE.get()
    );
    private static final BlockState[] GRASSY_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.BLOOD_GRASS.get(),
            ModBlocks.TIGER_PLANT.get(),
            ModBlocks.VEINED_NETTLE.get(),
            ModBlocks.FURLED_PAPYRUS.get(),
            ModBlocks.JORDIS_TUNG.get(),
            ModBlocks.TREESPAWN.get(),
            ModBlocks.TREE_LEECH.get(),
            ModBlocks.REDWORT.get(),
            ModBlocks.VIOLET_BEAU.get()
    );
    private static final BlockState[] NORTHWEST_MUSHROOM_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.BLUE_PALM.get(),
            ModBlocks.GEL_SACK.get(),
            ModBlocks.PURPLE_PINECONE.get(),
            ModBlocks.PYGMY_FAN.get(),
            ModBlocks.WRITHING_WEED.get(),
            ModBlocks.TREE_LEECH.get(),
            ModBlocks.GRUE_CLUSTER.get(),
            ModBlocks.JORDIS_TUNG.get(),
            ModBlocks.SPOTTED_REEDS.get(),
            ModBlocks.TREESPAWN.get()
    );
    private static final BlockState[] NORTHEAST_MUSHROOM_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.BLUE_PALM.get(),
            ModBlocks.PYGMY_FAN.get(),
            ModBlocks.WRITHING_WEED.get(),
            ModBlocks.TREE_LEECH.get(),
            ModBlocks.GRUE_CLUSTER.get(),
            ModBlocks.JORDIS_TUNG.get(),
            ModBlocks.SPOTTED_REEDS.get(),
            ModBlocks.TREESPAWN.get()
    );
    private static final BlockState[] SPARSE_REEF_FLORA = states(
            ModBlocks.EYE_STALK.get(),
            ModBlocks.GABES_FEATHER.get(),
            ModBlocks.SPIKED_HORN_GRASS.get(),
            ModBlocks.REDWORT.get()
    );
    private static final BlockState[] GRAND_REEF_FLORA = states(
            ModBlocks.ANCHOR_PODS.get(),
            ModBlocks.GEL_SACK.get(),
            ModBlocks.MEMBRAIN_TREE.get()
    );
    private static final BlockState[] DUNES_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.FURLED_PAPYRUS.get(),
            ModBlocks.GEL_SACK.get(),
            ModBlocks.REDWORT.get(),
            ModBlocks.REGRESS_SHELL.get(),
            ModBlocks.ROUGE_CRADLE.get(),
            ModBlocks.SEA_CROWN.get(),
            ModBlocks.WRITHING_WEED.get(),
            ModBlocks.VIOLET_BEAU.get()
    );
    private static final BlockState[] CRASH_ZONE_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get()
    );
    private static final BlockState[] CRASH_ZONE_MESAS_FLORA = states(
            ModBlocks.SPOTTED_REEDS.get(),
            ModBlocks.TREE_LEECH.get(),
            ModBlocks.SPIKED_HORN_GRASS.get()
    );
    private static final BlockState[] BULB_FLORA = states(
            ModBlocks.BULB_BUSH.get(),
            ModBlocks.CAVE_BUSH.get(),
            ModBlocks.GHOST_WEED.get(),
            ModBlocks.PYGMY_FAN.get(),
            ModBlocks.REDWORT.get(),
            ModBlocks.ROUGE_CRADLE.get(),
            ModBlocks.SEA_CROWN.get(),
            ModBlocks.SPOTTED_DOCKLEAF.get(),
            ModBlocks.VIOLET_BEAU.get(),
            ModBlocks.WRITHING_WEED.get(),
            ModBlocks.SPOTTED_REEDS.get(),
            ModBlocks.VOXEL_SHRUB.get(),
            ModBlocks.TREESPAWN.get()
    );
    private static final BlockState[] MOUNTAIN_FLORA = states(
            ModBlocks.GEL_SACK.get(),
            ModBlocks.GHOST_WEED.get(),
            ModBlocks.TREESPAWN.get(),
            ModBlocks.SPOTTED_REEDS.get()
    );
    private static final BlockState[] UNDERWATER_ISLAND_FLORA = states(
            ModBlocks.REDWORT.get(),
            ModBlocks.VIOLET_BEAU.get()
    );
    private static final BlockState[] SEA_TREADER_FLORA = states(
            ModBlocks.CAVE_BUSH.get(),
            ModBlocks.DEEP_SHROOM.get(),
            ModBlocks.GABES_FEATHER.get(),
            ModBlocks.MEMBRAIN_TREE.get(),
            ModBlocks.SPIKED_HORN_GRASS.get()
    );
    private static final BlockState[] CRAG_FLORA = states(
            ModBlocks.EYE_STALK.get(),
            ModBlocks.PINK_CAP.get(),
            ModBlocks.VOXEL_SHRUB.get(),
            ModBlocks.TIGER_PLANT.get()
    );
    private static final BlockState[] NORTHERN_BLOOD_KELP_FLORA = states(
            ModBlocks.BLOODROOT.get(),
            ModBlocks.BLOODVINE.get(),
            ModBlocks.DEEP_SHROOM.get(),
            ModBlocks.GEL_SACK.get(),
            ModBlocks.GHOST_WEED.get(),
            ModBlocks.GABES_FEATHER.get(),
            ModBlocks.TREESPAWN.get()
    );
    private static final BlockState[] BLOOD_KELP_TRENCH_FLORA = states(
            ModBlocks.BLOODROOT.get(),
            ModBlocks.BLOODVINE.get(),
            ModBlocks.DEEP_SHROOM.get(),
            ModBlocks.GEL_SACK.get(),
            ModBlocks.GHOST_WEED.get(),
            ModBlocks.GABES_FEATHER.get()
    );
    private static final BlockState[] DEEP_GRAND_REEF_FLORA = states(
            ModBlocks.ANCHOR_PODS.get(),
            ModBlocks.GEL_SACK.get(),
            ModBlocks.MEMBRAIN_TREE.get()
    );
    private static final BlockState[] DEEP_SPARSE_REEF_FLORA = states(
            ModBlocks.EYE_STALK.get(),
            ModBlocks.FURLED_PAPYRUS.get(),
            ModBlocks.GABES_FEATHER.get(),
            ModBlocks.GEL_SACK.get(),
            ModBlocks.TIGER_PLANT.get()
    );
    private static final BlockState[] FLOATING_ISLAND_FLORA = states(
            ModBlocks.BULBO_TREE.get(),
            ModBlocks.CHINESE_POTATO_PLANT.get(),
            ModBlocks.FERN_PALM.get(),
            ModBlocks.GRUB_BASKET.get(),
            ModBlocks.JAFFA_CUP.get(),
            ModBlocks.LANTERN_TREE.get(),
            ModBlocks.MARBLEMELON_PLANT.get(),
            ModBlocks.MING_PLANT.get(),
            ModBlocks.PINK_CAP.get(),
            ModBlocks.SPECKLED_RATTLER.get(),
            ModBlocks.VOXEL_SHRUB.get()
    );
    private static final BlockState[] MOUNTAIN_ISLAND_FLORA = states(
            ModBlocks.BULBO_TREE.get(),
            ModBlocks.PINK_CAP.get(),
            ModBlocks.SPECKLED_RATTLER.get()
    );
    private static final BlockState[] JELLYSHROOM_CAVE_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.CAVE_BUSH.get(),
            ModBlocks.JELLYSHROOM.get(),
            ModBlocks.DROOPING_STINGERS.get()
    );
    private static final BlockState[] KELP_CAVE_FLORA = states(
            ModBlocks.EYE_STALK.get(),
            ModBlocks.DROOPING_STINGERS.get(),
            ModBlocks.SULFUR_PLANT.get(),
            ModBlocks.TREE_LEECH.get()
    );
    private static final BlockState[] MUSHROOM_CAVE_FLORA = states(
            ModBlocks.CAVE_BUSH.get(),
            ModBlocks.WRITHING_WEED.get(),
            ModBlocks.TREE_LEECH.get(),
            ModBlocks.GRUE_CLUSTER.get()
    );
    private static final BlockState[] SAFE_CAVE_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.WRITHING_WEED.get(),
            ModBlocks.SULFUR_PLANT.get()
    );
    private static final BlockState[] GRASSY_CAVE_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.FURLED_PAPYRUS.get(),
            ModBlocks.SEA_CROWN.get(),
            ModBlocks.DROOPING_STINGERS.get(),
            ModBlocks.WRITHING_WEED.get(),
            ModBlocks.TIGER_PLANT.get(),
            ModBlocks.REDWORT.get()
    );
    private static final BlockState[] SEA_TREADER_CAVE_FLORA = states(
            ModBlocks.CAVE_BUSH.get(),
            ModBlocks.DEEP_SHROOM.get(),
            ModBlocks.GABES_FEATHER.get(),
            ModBlocks.GRUE_CLUSTER.get()
    );
    private static final BlockState[] UNDERWATER_ISLAND_CAVE_FLORA = states(
            ModBlocks.DROOPING_STINGERS.get(),
            ModBlocks.SPOTTED_DOCKLEAF.get()
    );
    private static final BlockState[] MOUNTAIN_CAVE_FLORA = states(
            ModBlocks.BLUE_PALM.get(),
            ModBlocks.CAVE_BUSH.get(),
            ModBlocks.EYE_STALK.get(),
            ModBlocks.FURLED_PAPYRUS.get(),
            ModBlocks.REGRESS_SHELL.get(),
            ModBlocks.SPIKED_HORN_GRASS.get(),
            ModBlocks.SPOTTED_DOCKLEAF.get(),
            ModBlocks.SPOTTED_REEDS.get(),
            ModBlocks.TREE_LEECH.get(),
            ModBlocks.VIOLET_BEAU.get(),
            ModBlocks.DROOPING_STINGERS.get()
    );
    private static final BlockState[] BULB_CAVE_FLORA = states(
            ModBlocks.CAVE_BUSH.get(),
            ModBlocks.EYE_STALK.get(),
            ModBlocks.DROOPING_STINGERS.get(),
            ModBlocks.TREE_LEECH.get(),
            ModBlocks.SPOTTED_DOCKLEAF.get(),
            ModBlocks.SPIKED_HORN_GRASS.get()
    );
    private static final BlockState[] GRAND_REEF_CAVE_FLORA = states(
            ModBlocks.MEMBRAIN_TREE.get()
    );
    private static final BlockState[] DUNES_CAVE_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.DROOPING_STINGERS.get(),
            ModBlocks.FURLED_PAPYRUS.get(),
            ModBlocks.SEA_CROWN.get(),
            ModBlocks.WRITHING_WEED.get()
    );
    private static final BlockState[] BLOOD_KELP_CAVE_FLORA = states(
            ModBlocks.BLOODROOT.get(),
            ModBlocks.BLOODVINE.get(),
            ModBlocks.DEEP_SHROOM.get(),
            ModBlocks.GABES_FEATHER.get()
    );
    private static final BlockState[] LOST_RIVER_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.CAVE_BUSH.get(),
            ModBlocks.DEEP_SHROOM.get(),
            ModBlocks.GEL_SACK.get(),
            ModBlocks.GHOST_WEED.get(),
            ModBlocks.BRINE_LILY.get(),
            ModBlocks.CRAB_CLAW_KELP.get(),
            ModBlocks.GIANT_COVE_TREE.get(),
            ModBlocks.GABES_FEATHER.get(),
            ModBlocks.JORDIS_TUNG.get(),
            ModBlocks.TREESPAWN.get(),
            ModBlocks.SPOTTED_DOCKLEAF.get()
    );
    private static final BlockState[] INACTIVE_LAVA_FLORA = states(
            ModBlocks.DEEP_SHROOM.get()
    );

    private enum SiteKind { POD, WRECK, DEGASI, ARCH, FACILITY, VENT, MUSHROOM_TREE, SEA_CROWN_PATCH }
    private record Site(String id, int x, int z, SiteKind kind, int baseY) {}

    /*
     * Coordinate catalogue:
     * - 10 lifepods
     * - 37 wreck sites
     * - 5 Degasi habitats
     * - 35 alien structures, arches, caches and vents
     *
     * X/Z values follow the game's F1 coordinate convention. Structures are
     * anchored to the local seabed/island surface to fit this dimension's
     * compressed vertical scale.
     */
    private static final List<Site> SITES = List.of(
            // Lifepods.
            deepSite("lifepod_5", 0, 0, SiteKind.POD, CraterTerrain.SEA_LEVEL - 2),
            site("lifepod_4", 717, 161, SiteKind.POD),
            site("lifepod_3", -33, 408, SiteKind.POD),
            site("lifepod_17", -510, -45, SiteKind.POD),
            site("lifepod_6", 356, 312, SiteKind.POD),
            site("lifepod_13", -919, 508, SiteKind.POD),
            site("lifepod_7", -55, -1039, SiteKind.POD),
            site("lifepod_12", 1112, 566, SiteKind.POD),
            site("lifepod_19", -808, -873, SiteKind.POD),
            site("lifepod_2", -489, 1328, SiteKind.POD),

            // Wrecks and smaller Alterra debris fields.
            site("wreck_16", 366, -203, SiteKind.WRECK),
            site("wreck_scatter_36", 20, 300, SiteKind.WRECK),
            site("wreck_scatter_38", 65, -85, SiteKind.WRECK),
            site("wreck_15", -40, -400, SiteKind.WRECK),
            site("wreck_scatter_39", 90, 120, SiteKind.WRECK),
            site("wreck_scatter_40", -160, -225, SiteKind.WRECK),
            site("wreck_scatter_41", 175, -253, SiteKind.WRECK),
            site("wreck_scatter_37", 310, -119, SiteKind.WRECK),
            site("crash_zone_small_wreck", 527, -43, SiteKind.WRECK),
            site("wreck_17", 65, 385, SiteKind.WRECK),
            site("wreck_2", -635, -2, SiteKind.WRECK),
            site("wreck_18", -320, 252, SiteKind.WRECK),
            site("wreck_1", 286, 444, SiteKind.WRECK),
            site("wreck_scatter_35", 270, 70, SiteKind.WRECK),
            site("wreck_scatter_32", 165, -520, SiteKind.WRECK),
            site("wreck_14", -432, -268, SiteKind.WRECK),
            site("wreck_scatter_34", 322, 222, SiteKind.WRECK),
            site("wreck_scatter_33", -520, -215, SiteKind.WRECK),
            site("wreck_scatter_42", -284, 606, SiteKind.WRECK),
            site("wreck_13", -15, -624, SiteKind.WRECK),
            site("wreck_scatter_31", -370, 475, SiteKind.WRECK),
            site("wreck_12", -390, 648, SiteKind.WRECK),
            site("wreck_9", -645, 773, SiteKind.WRECK),
            site("aurora_debris", 640, -580, SiteKind.WRECK),
            site("wreck_7", -1131, -729, SiteKind.WRECK),
            site("wreck_4", -102, 860, SiteKind.WRECK),
            site("wreck_3", 929, 593, SiteKind.WRECK),
            site("wreck_20", -787, -713, SiteKind.WRECK),
            site("wreck_bulb_2", 1309, 570, SiteKind.WRECK),
            site("wreck_dunes_3", -1210, 7, SiteKind.WRECK),
            site("wreck_10", -290, -773, SiteKind.WRECK),
            site("wreck_19", 1057, 1359, SiteKind.WRECK),
            site("wreck_8", -1201, -396, SiteKind.WRECK),
            site("wreck_6", -1448, 723, SiteKind.WRECK),
            site("wreck_dunes_2", -1632, 83, SiteKind.WRECK),
            site("wreck_5", 701, 1224, SiteKind.WRECK),
            site("wreck_11", -865, -1390, SiteKind.WRECK),

            // Degasi bases: three on the Floating Island, one in Jellyshroom,
            // and the final deep base in the Deep Grand Reef.
            site("degasi_floating_main", -800, -1055, SiteKind.DEGASI),
            site("degasi_floating_observatory_a", -760, -1115, SiteKind.DEGASI),
            site("degasi_floating_observatory_b", -705, -1165, SiteKind.DEGASI),
            deepSite("degasi_jellyshroom", 113, -360, SiteKind.DEGASI, -150),
            deepSite("degasi_deep_grand_reef", -647, -948, SiteKind.DEGASI, -148),

            // Alien facilities, arches, caches and thermal vents.
            site("quarantine_enforcement_platform", 375, 1106, SiteKind.FACILITY),
            site("mountain_island_principal_arch", 340, 903, SiteKind.ARCH),
            site("floating_island_arch_cache", -662, -1050, SiteKind.ARCH),
            site("underwater_islands_vent", -465, 870, SiteKind.VENT),
            deepSite("qep_underwater_section", 430, 1190, SiteKind.FACILITY, -27),
            site("qep_auxiliary_arch", 384, 1137, SiteKind.ARCH),
            site("mountains_arch_platform", 463, 1353, SiteKind.ARCH),
            site("northeastern_mushroom_vent", 650, 480, SiteKind.VENT),
            site("northwestern_mushroom_arch", -803, 409, SiteKind.ARCH),
            site("northwestern_mushroom_arch_cache", -750, 435, SiteKind.ARCH),
            site("dunes_vent", -1160, -140, SiteKind.VENT),
            site("mountains_vent", 750, 1020, SiteKind.VENT),
            deepSite("deep_sparse_sanctuary", -929, -760, SiteKind.ARCH, -128),
            site("crag_field_arch_cache", -81, -1360, SiteKind.ARCH),
            site("bulb_zone_arch_cache", 1383, 757, SiteKind.ARCH),
            site("crag_field_auxiliary_arch", -52, -1401, SiteKind.ARCH),
            site("deep_sparse_vent", -725, -725, SiteKind.VENT),
            site("bulb_zone_auxiliary_arch", 1356, 693, SiteKind.ARCH),
            site("grand_reef_vent", -940, -1220, SiteKind.VENT),
            deepSite("dunes_sanctuary_cache", -1187, 1130, SiteKind.ARCH, -132),
            deepSite("northern_blood_kelp_cache", -554, 1518, SiteKind.ARCH, -135),
            site("ghost_forest_arch_cache", -931, 991, SiteKind.ARCH),
            site("ghost_forest_auxiliary_arch", -886, 1040, SiteKind.ARCH),
            deepSite("lost_river_laboratory_cache", -1111, -655, SiteKind.FACILITY, -150),
            deepSite("disease_research_facility", -252, 316, SiteKind.FACILITY, -139),
            deepSite("alien_thermal_plant", -75, 5, SiteKind.FACILITY, -162),
            deepSite("thermal_plant_principal_arch", -35, 112, SiteKind.ARCH, -160),
            deepSite("pcf_ghost_forest_arch", 189, -405, SiteKind.ARCH, -182),
            deepSite("pcf_bulb_zone_arch", 327, -279, SiteKind.ARCH, -182),
            deepSite("pcf_mushroom_arch", 357, -313, SiteKind.ARCH, -182),
            deepSite("pcf_crag_field_arch", 169, -367, SiteKind.ARCH, -182),
            deepSite("pcf_moonpool_arch", 336, -478, SiteKind.ARCH, -182),
            deepSite("primary_containment_facility", 200, -222, SiteKind.FACILITY, -184),
            deepSite("pcf_aquarium_arch", 421, -628, SiteKind.ARCH, -182),
            deepSite("pcf_mountains_arch", 273, -360, SiteKind.ARCH, -182),
            deepSite("sea_crown_pcf_aquarium", 250, -222, SiteKind.SEA_CROWN_PATCH, -183),
            // The dominant giant mushroom in the north-western Mushroom Forest.
            site("northwestern_giant_mushroom", -870, 580, SiteKind.MUSHROOM_TREE)
    );

    private CraterWorldFeatures() {}

    public static void populate(ChunkAccess chunk) {
        ChunkPos chunkPos = chunk.getPos();
        int minX = chunkPos.getMinBlockX();
        int minZ = chunkPos.getMinBlockZ();

        populateSeabed(chunk, minX, minZ);

        // Caves receive their own flora/material pass after cave carving.
        CraterCaveGeometry.forEachCaveCellInChunk(
                minX, minZ, CraterTerrain.MIN_Y,
                CraterTerrain.MAX_Y - CraterTerrain.MIN_Y,
                (x, y, z) -> decorateCaveCell(chunk, x, y, z)
        );

        for (Site site : SITES) {
            int radius = structureRadius(site.kind());
            if (site.x() + radius < minX || site.x() - radius > minX + 15
                    || site.z() + radius < minZ || site.z() - radius > minZ + 15) {
                continue;
            }

            int baseY = site.baseY() == Integer.MIN_VALUE
                    ? CraterTerrain.floorHeight(site.x(), site.z()) + 1
                    : site.baseY();
            switch (site.kind()) {
                case POD -> buildLifepod(chunk, site, baseY);
                case WRECK -> buildWreck(chunk, site, baseY);
                case DEGASI -> buildDegasiBase(chunk, site, baseY);
                case ARCH -> buildAlienArch(chunk, site, baseY);
                case FACILITY -> buildAlienFacility(chunk, site, baseY);
                case VENT -> buildThermalVent(chunk, site, baseY);
                case MUSHROOM_TREE -> buildMushroomTree(chunk, site.x(), baseY, site.z(), 38);
                case SEA_CROWN_PATCH -> buildSeaCrownPatch(chunk, site.x(), site.z(), baseY);
            }
        }

        // Aurora is large enough to cross many chunks; each chunk writes only
        // the part of the same deterministic hull that belongs to it.
        buildAurora(chunk, 1_040, -160);
    }

    private static void populateSeabed(ChunkAccess chunk, int minX, int minZ) {
        for (int localX = 0; localX < 16; localX++) {
            int x = minX + localX;
            for (int localZ = 0; localZ < 16; localZ++) {
                int z = minZ + localZ;
                int floorY = CraterTerrain.floorHeight(x, z);
                if (floorY >= CraterTerrain.SEA_LEVEL - 1) {
                    if (CraterTerrain.isSurfaceIsland(x, z) && floorY > CraterTerrain.SEA_LEVEL) {
                        CraterBiomeLayout.Region islandRegion = CraterBiomeLayout.at(x, floorY, z);
                        putHard(chunk, x, floorY, z, substrateFor(islandRegion));
                        long islandRoll = Math.floorMod(hash(x, z, 0x151A4DL), 100);
                        if (islandRoll < floraDensity(islandRegion)) {
                            BlockState[] islandPalette = floraFor(islandRegion);
                            int choice = (int) Math.floorMod(hash(x, z, 0x15A4DL), islandPalette.length);
                            putReplaceable(chunk, x, floorY + 1, z, islandPalette[choice]);
                        }
                        if (islandRoll == 0 && Math.floorMod(hash(x, z, 0x7AEE1L), 5) == 0) {
                            buildIslandTree(chunk, x, floorY + 1, z,
                                    5 + (int) Math.floorMod(hash(x, z, 0x7AEE1L), 5));
                        }
                    }
                    continue;
                }

                CraterBiomeLayout.Region region = CraterBiomeLayout.at(x, floorY, z);
                BlockState substrate = CraterTerrain.isBiomeTransitionBand(x, z)
                        ? (floorY < -70 ? GRAVEL : SAND)
                        : substrateFor(region);
                putHard(chunk, x, floorY, z, substrate);

                if (isCoralPipeBiome(region) && floorY < CraterTerrain.SEA_LEVEL - 8
                        && Math.floorMod(hash(x, z, 0xC04A1L), 720) == 0) {
                    buildCoralPipeCluster(chunk, x, floorY + 1, z, hash(x, z, 0x71B3L));
                }

                int density = floraDensity(region);
                long roll = Math.floorMod(hash(x, z, 0x51A7L), 100);
                if (roll >= density) {
                    continue;
                }

                BlockState[] palette = floraFor(region);
                int choice = (int) Math.floorMod(hash(x, z, 0xF10AFL), palette.length);
                int plantY = floorY + 1;
                putReplaceable(chunk, x, plantY, z, palette[choice]);

                // Tall kelp/bloodvine-like growths are generated as columns.
                if (region == CraterBiomeLayout.Region.KELP_FOREST
                        || region == CraterBiomeLayout.Region.NORTHERN_BLOOD_KELP
                        || region == CraterBiomeLayout.Region.BLOOD_KELP_TRENCH) {
                    int height = 3 + (int) Math.floorMod(hash(x, z, 0xB10D1L), 7);
                    BlockState stalk = (region == CraterBiomeLayout.Region.NORTHERN_BLOOD_KELP
                            || region == CraterBiomeLayout.Region.BLOOD_KELP_TRENCH)
                            ? ModBlocks.BLOODVINE.get().defaultBlockState()
                            : ModBlocks.CREEPVINE.get().defaultBlockState();
                    for (int dy = 1; dy <= height; dy++) {
                        if (plantY + dy > CraterTerrain.SEA_LEVEL) break;
                        putReplaceable(chunk, x, plantY + dy, z, stalk);
                    }
                }

                if (region == CraterBiomeLayout.Region.MUSHROOM_FOREST
                        && Math.floorMod(hash(x, z, 0xCA9L), 41) == 0) {
                    buildMushroomTree(chunk, x, plantY, z,
                            4 + (int) Math.floorMod(hash(x, z, 0x771L), 5));
                }
            }
        }
    }

    private static void decorateCaveCell(ChunkAccess chunk, int x, int y, int z) {
        if (y <= CraterTerrain.MIN_Y + 2 || !chunk.getBlockState(new BlockPos(x, y, z)).is(Blocks.WATER)) {
            return;
        }
        // Only decorate the cave floor, not the ceiling or open water volume.
        if (CraterCaveGeometry.contains(x, y - 1, z)) {
            return;
        }

        CraterBiomeLayout.Region region = CraterBiomeLayout.at(x, y, z);
        BlockPos floorPos = new BlockPos(x, y - 1, z);
        BlockState floorState = chunk.getBlockState(floorPos);
        if (!floorState.isAir() && !floorState.is(Blocks.WATER) && !floorState.is(Blocks.BEDROCK)) {
            putHard(chunk, x, y - 1, z, substrateFor(region));
        }

        if (Math.floorMod(hash(x, z, y * 31L + 0xCA7EL), 113) != 0) {
            return;
        }
        BlockState[] palette = floraFor(region);
        if (palette.length == 0) return;
        int choice = (int) Math.floorMod(hash(x, z, y * 31L + 0xC4AEL), palette.length);
        BlockState caveFlora = palette[choice];
        putReplaceable(chunk, x, y, z, caveFlora);
    }

    private static boolean isCoralPipeBiome(CraterBiomeLayout.Region region) {
        return region == CraterBiomeLayout.Region.SAFE_SHALLOWS
                || region == CraterBiomeLayout.Region.KELP_FOREST
                || region == CraterBiomeLayout.Region.GRASSY_PLATEAUS
                || region == CraterBiomeLayout.Region.SPARSE_REEF
                || region == CraterBiomeLayout.Region.GRAND_REEF;
    }

    /** Deterministic hollow tube-coral colonies with calcite walls and turquoise rims. */
    private static void buildCoralPipeCluster(ChunkAccess chunk, int cx, int baseY, int cz, long seed) {
        int[][] offsets = {{0, 0}, {4, 1}, {-3, 2}, {1, -4}, {-4, -2}};
        int count = 2 + (int) Math.floorMod(seed, 3);
        BlockState wall = Blocks.CALCITE.defaultBlockState();
        BlockState rim = Blocks.TUBE_CORAL_BLOCK.defaultBlockState();
        for (int i = 0; i < count; i++) {
            int ox = offsets[i][0];
            int oz = offsets[i][1];
            int height = 3 + (int) Math.floorMod(hash(cx + ox, cz + oz, seed + i * 31L), 5);
            int radius = 1 + (int) Math.floorMod(hash(cx + ox, cz + oz, seed + 73L), 2);
            for (int dy = 0; dy < height; dy++) {
                for (int dx = -radius; dx <= radius; dx++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        if (Math.max(Math.abs(dx), Math.abs(dz)) != radius) continue;
                        BlockState part = (dy == height - 1 || Math.floorMod(dx + dz + dy, 4) == 0)
                                ? rim : wall;
                        putHard(chunk, cx + ox + dx, baseY + dy, cz + oz + dz, part);
                    }
                }
            }

            int side = Math.floorMod((int) hash(cx + ox, cz + oz, seed + 101L), 4);
            int bx = ox + (side == 0 ? radius + 1 : side == 1 ? -radius - 1 : 0);
            int bz = oz + (side == 2 ? radius + 1 : side == 3 ? -radius - 1 : 0);
            putHard(chunk, cx + bx, baseY + 1, cz + bz, wall);
            putHard(chunk, cx + bx * 2, baseY + 2, cz + bz * 2, rim);
        }
    }

    private static BlockState substrateFor(CraterBiomeLayout.Region region) {
        return switch (region) {
            case SAFE_SHALLOWS -> ModBlocks.SAFE_SHALLOWS_FLOOR.get().defaultBlockState();
            case KELP_FOREST -> ModBlocks.KELP_FOREST_FLOOR.get().defaultBlockState();
            case GRASSY_PLATEAUS -> ModBlocks.GRASSY_PLATEAUS_FLOOR.get().defaultBlockState();
            case MUSHROOM_FOREST -> ModBlocks.MUSHROOM_FOREST_FLOOR.get().defaultBlockState();
            case NORTHEASTERN_MUSHROOM_FOREST -> ModBlocks.NORTHEASTERN_MUSHROOM_FOREST_FLOOR.get().defaultBlockState();
            case SPARSE_REEF -> ModBlocks.SPARSE_REEF_FLOOR.get().defaultBlockState();
            case GRAND_REEF -> ModBlocks.GRAND_REEF_FLOOR.get().defaultBlockState();
            case DUNES -> ModBlocks.DUNES_FLOOR.get().defaultBlockState();
            case CRASH_ZONE -> ModBlocks.CRASH_ZONE_FLOOR.get().defaultBlockState();
            case JELLYSHROOM_CAVES -> ModBlocks.JELLYSHROOM_CAVES_FLOOR.get().defaultBlockState();
            case LOST_RIVER -> ModBlocks.LOST_RIVER_FLOOR.get().defaultBlockState();
            case INACTIVE_LAVA_ZONE -> ModBlocks.INACTIVE_LAVA_ZONE_FLOOR.get().defaultBlockState();
            case BULB_ZONE -> ModBlocks.BULB_ZONE_FLOOR.get().defaultBlockState();
            case MOUNTAINS -> ModBlocks.MOUNTAINS_FLOOR.get().defaultBlockState();
            case UNDERWATER_ISLANDS -> ModBlocks.UNDERWATER_ISLANDS_FLOOR.get().defaultBlockState();
            case SEA_TREADERS_PATH -> ModBlocks.SEA_TREADERS_PATH_FLOOR.get().defaultBlockState();
            case CRAG_FIELD -> ModBlocks.CRAG_FIELD_FLOOR.get().defaultBlockState();
            case DEEP_GRAND_REEF -> ModBlocks.DEEP_GRAND_REEF_FLOOR.get().defaultBlockState();
            case NORTHERN_BLOOD_KELP -> ModBlocks.NORTHERN_BLOOD_KELP_FLOOR.get().defaultBlockState();
            case BLOOD_KELP_TRENCH -> ModBlocks.BLOOD_KELP_TRENCH_FLOOR.get().defaultBlockState();
            case DEEP_SPARSE_REEF -> ModBlocks.DEEP_SPARSE_REEF_FLOOR.get().defaultBlockState();
            case CRASH_ZONE_MESAS -> ModBlocks.CRASH_ZONE_MESAS_FLOOR.get().defaultBlockState();
            case FLOATING_ISLAND -> ModBlocks.FLOATING_ISLAND_SOIL.get().defaultBlockState();
            case MOUNTAIN_ISLAND -> ModBlocks.MOUNTAIN_ISLAND_SOIL.get().defaultBlockState();
            case CRATER_EDGE -> ModBlocks.CRATER_EDGE_FLOOR.get().defaultBlockState();
            case KELP_FOREST_CAVES -> ModBlocks.KELP_FOREST_CAVES_FLOOR.get().defaultBlockState();
            case MUSHROOM_FOREST_CAVES -> ModBlocks.MUSHROOM_FOREST_CAVES_FLOOR.get().defaultBlockState();
            case SAFE_SHALLOWS_CAVES -> ModBlocks.SAFE_SHALLOWS_CAVES_FLOOR.get().defaultBlockState();
            case GRASSY_PLATEAUS_CAVES -> ModBlocks.GRASSY_PLATEAUS_CAVES_FLOOR.get().defaultBlockState();
            case SEA_TREADERS_TUNNEL_CAVES -> ModBlocks.SEA_TREADERS_TUNNEL_CAVES_FLOOR.get().defaultBlockState();
            case UNDERWATER_ISLANDS_CAVES -> ModBlocks.UNDERWATER_ISLANDS_CAVES_FLOOR.get().defaultBlockState();
            case MOUNTAINS_CAVES -> ModBlocks.MOUNTAINS_CAVES_FLOOR.get().defaultBlockState();
            case BULB_ZONE_CAVES -> ModBlocks.BULB_ZONE_CAVES_FLOOR.get().defaultBlockState();
            case GRAND_REEF_CAVES -> ModBlocks.GRAND_REEF_CAVES_FLOOR.get().defaultBlockState();
            case DUNES_CAVES -> ModBlocks.DUNES_CAVES_FLOOR.get().defaultBlockState();
            case BLOOD_KELP_CAVES -> ModBlocks.BLOOD_KELP_CAVES_FLOOR.get().defaultBlockState();
            case LAVA_LAKES -> ModBlocks.LAVA_LAKES_FLOOR.get().defaultBlockState();
        };
    }

    private static int floraDensity(CraterBiomeLayout.Region region) {
        return switch (region) {
            case SAFE_SHALLOWS -> 34;
            case KELP_FOREST -> 42;
            case GRASSY_PLATEAUS -> 21;
            case MUSHROOM_FOREST, NORTHEASTERN_MUSHROOM_FOREST -> 24;
            case SPARSE_REEF -> 9;
            case GRAND_REEF -> 17;
            case DUNES -> 3;
            case CRASH_ZONE -> 7;
            case JELLYSHROOM_CAVES -> 25;
            case LOST_RIVER -> 21;
            case INACTIVE_LAVA_ZONE -> 10;
            case BULB_ZONE -> 27;
            case MOUNTAINS -> 12;
            case UNDERWATER_ISLANDS -> 15;
            case SEA_TREADERS_PATH -> 18;
            case CRAG_FIELD -> 11;
            case DEEP_GRAND_REEF -> 23;
            case NORTHERN_BLOOD_KELP, BLOOD_KELP_TRENCH -> 23;
            case DEEP_SPARSE_REEF -> 10;
            case CRASH_ZONE_MESAS -> 12;
            case FLOATING_ISLAND -> 35;
            case MOUNTAIN_ISLAND -> 25;
            case CRATER_EDGE, LAVA_LAKES -> 0;
            case KELP_FOREST_CAVES, MOUNTAINS_CAVES, GRAND_REEF_CAVES -> 16;
            case MUSHROOM_FOREST_CAVES, GRASSY_PLATEAUS_CAVES, BULB_ZONE_CAVES -> 20;
            case SAFE_SHALLOWS_CAVES, UNDERWATER_ISLANDS_CAVES -> 14;
            case SEA_TREADERS_TUNNEL_CAVES, BLOOD_KELP_CAVES -> 18;
            case DUNES_CAVES -> 9;
        };
    }

    private static BlockState[] floraFor(CraterBiomeLayout.Region region) {
        return switch (region) {
            case SAFE_SHALLOWS -> SAFE_FLORA;
            case KELP_FOREST -> KELP_FLORA;
            case GRASSY_PLATEAUS -> GRASSY_FLORA;
            case MUSHROOM_FOREST -> NORTHWEST_MUSHROOM_FLORA;
            case NORTHEASTERN_MUSHROOM_FOREST -> NORTHEAST_MUSHROOM_FLORA;
            case SPARSE_REEF -> SPARSE_REEF_FLORA;
            case GRAND_REEF -> GRAND_REEF_FLORA;
            case DUNES -> DUNES_FLORA;
            case CRASH_ZONE -> CRASH_ZONE_FLORA;
            case CRASH_ZONE_MESAS -> CRASH_ZONE_MESAS_FLORA;
            case JELLYSHROOM_CAVES -> JELLYSHROOM_CAVE_FLORA;
            case LOST_RIVER -> LOST_RIVER_FLORA;
            case INACTIVE_LAVA_ZONE -> INACTIVE_LAVA_FLORA;
            case BULB_ZONE -> BULB_FLORA;
            case MOUNTAINS -> MOUNTAIN_FLORA;
            case UNDERWATER_ISLANDS -> UNDERWATER_ISLAND_FLORA;
            case SEA_TREADERS_PATH -> SEA_TREADER_FLORA;
            case CRAG_FIELD -> CRAG_FLORA;
            case DEEP_GRAND_REEF -> DEEP_GRAND_REEF_FLORA;
            case NORTHERN_BLOOD_KELP -> NORTHERN_BLOOD_KELP_FLORA;
            case BLOOD_KELP_TRENCH -> BLOOD_KELP_TRENCH_FLORA;
            case DEEP_SPARSE_REEF -> DEEP_SPARSE_REEF_FLORA;
            case FLOATING_ISLAND -> FLOATING_ISLAND_FLORA;
            case MOUNTAIN_ISLAND -> MOUNTAIN_ISLAND_FLORA;
            case CRATER_EDGE, LAVA_LAKES -> EMPTY_FLORA;
            case KELP_FOREST_CAVES -> KELP_CAVE_FLORA;
            case MUSHROOM_FOREST_CAVES -> MUSHROOM_CAVE_FLORA;
            case SAFE_SHALLOWS_CAVES -> SAFE_CAVE_FLORA;
            case GRASSY_PLATEAUS_CAVES -> GRASSY_CAVE_FLORA;
            case SEA_TREADERS_TUNNEL_CAVES -> SEA_TREADER_CAVE_FLORA;
            case UNDERWATER_ISLANDS_CAVES -> UNDERWATER_ISLAND_CAVE_FLORA;
            case MOUNTAINS_CAVES -> MOUNTAIN_CAVE_FLORA;
            case BULB_ZONE_CAVES -> BULB_CAVE_FLORA;
            case GRAND_REEF_CAVES -> GRAND_REEF_CAVE_FLORA;
            case DUNES_CAVES -> DUNES_CAVE_FLORA;
            case BLOOD_KELP_CAVES -> BLOOD_KELP_CAVE_FLORA;
        };
    }

    private static void buildSeaCrownPatch(ChunkAccess chunk, int cx, int cz, int baseY) {
        int[][] offsets = {{0, 0}, {2, 1}, {-2, 2}, {1, -3}, {-3, -1}, {3, -2}};
        BlockState crown = ModBlocks.SEA_CROWN.get().defaultBlockState();
        for (int[] offset : offsets) {
            int x = cx + offset[0];
            int z = cz + offset[1];
            int y = baseY;
            // Landmark flora must replace any random biome palette plant at this site.
            putHard(chunk, x, y, z, crown);
        }

        // The aquarium also contains Spotted Dockleaf in the reference biome catalogue.
        int[][] dockleafOffsets = {{-4, 2}, {4, 3}, {-1, 4}, {3, 5}};
        BlockState dockleaf = ModBlocks.SPOTTED_DOCKLEAF.get().defaultBlockState();
        for (int[] offset : dockleafOffsets) {
            int x = cx + offset[0];
            int z = cz + offset[1];
            int y = baseY;
            putHard(chunk, x, y, z, dockleaf);
        }
    }

    private static void buildIslandTree(ChunkAccess chunk, int x, int groundY, int z, int height) {
        BlockState trunk = Blocks.JUNGLE_LOG.defaultBlockState();
        BlockState leaves = Blocks.JUNGLE_LEAVES.defaultBlockState();
        for (int dy = 0; dy < height; dy++) {
            putHard(chunk, x, groundY + dy, z, trunk);
        }
        int crownY = groundY + height - 1;
        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                int distance = dx * dx + dz * dz;
                if (distance <= 12) {
                    putHard(chunk, x + dx, crownY, z + dz, leaves);
                    if (distance <= 5) putHard(chunk, x + dx, crownY + 1, z + dz, leaves);
                }
            }
        }
        putHard(chunk, x, crownY + 2, z, leaves);
    }

    private static void buildMushroomTree(ChunkAccess chunk, int x, int groundY, int z, int height) {
        BlockState stem = Blocks.MUSHROOM_STEM.defaultBlockState();
        BlockState cap = Blocks.BROWN_MUSHROOM_BLOCK.defaultBlockState();
        for (int dy = 0; dy < height; dy++) {
            putHard(chunk, x, groundY + dy, z, stem);
        }
        int capY = groundY + height;
        for (int dx = -4; dx <= 4; dx++) {
            for (int dz = -4; dz <= 4; dz++) {
                if (dx * dx + dz * dz <= 16) {
                    putHard(chunk, x + dx, capY, z + dz, cap);
                }
            }
        }
        putHard(chunk, x, capY + 1, z, cap);
    }

    private static void buildLifepod(ChunkAccess chunk, Site site, int baseY) {
        int cx = site.x();
        int cz = site.z();
        boolean intact = site.id().equals("lifepod_5");
        BlockState hull = Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState();
        BlockState orange = Blocks.ORANGE_CONCRETE.defaultBlockState();
        BlockState dark = Blocks.GRAY_CONCRETE.defaultBlockState();
        BlockState glass = Blocks.LIGHT_BLUE_STAINED_GLASS.defaultBlockState();

        // Tapered, circular pressure hull with a raised orange crown.
        for (int dy = 0; dy <= 6; dy++) {
            double radius = dy <= 1 ? 4.4D : dy <= 4 ? 4.0D : dy == 5 ? 3.2D : 2.0D;
            double innerRadius = Math.max(0.0D, radius - 1.15D);
            for (int dx = -5; dx <= 5; dx++) {
                for (int dz = -5; dz <= 5; dz++) {
                    double distance = Math.sqrt(dx * dx + dz * dz);
                    if (distance > radius) continue;
                    boolean floorOrRoof = dy == 0 || dy == 6;
                    boolean wall = distance >= innerRadius;
                    if (floorOrRoof || wall) {
                        BlockState part = (dy == 5 || (dy == 6 && distance < 1.5D))
                                ? orange : hull;
                        if (!intact && ((dx + dz + dy) % 7 == 0)) part = dark;
                        if (dy == 3 && Math.abs(dx) == 3 && Math.abs(dz) <= 1) part = glass;
                        putHard(chunk, cx + dx, baseY + dy, cz + dz, part);
                    } else if (intact) {
                        putAir(chunk, cx + dx, baseY + dy, cz + dz);
                    }
                }
            }
        }

        // Intact Lifepod 5 has an air-filled cabin, a seat, control panel and storage.
        // Destroyed pods deliberately retain the water generated inside their hulls.
        if (intact) {
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    for (int dy = 1; dy <= 4; dy++) {
                        if (dx * dx + dz * dz <= 7) putAir(chunk, cx + dx, baseY + dy, cz + dz);
                    }
                }
            }
            putHard(chunk, cx - 1, baseY + 1, cz - 1, Blocks.IRON_BLOCK.defaultBlockState());
            putHard(chunk, cx + 1, baseY + 1, cz + 1, Blocks.BARREL.defaultBlockState());
            putHard(chunk, cx + 2, baseY + 1, cz, Blocks.CRAFTING_TABLE.defaultBlockState());
            putHard(chunk, cx - 2, baseY + 1, cz + 1, Blocks.LANTERN.defaultBlockState());
            putHard(chunk, cx, baseY + 2, cz - 2, Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState());
            putHard(chunk, cx, baseY + 7, cz, Blocks.LANTERN.defaultBlockState());
        } else {
            // Different breach locations make each abandoned pod visibly distinct.
            long seed = hash(cx, cz, site.id().hashCode());
            int breachSide = (int) Math.floorMod(seed, 4);
            for (int dy = 2; dy <= 4; dy++) {
                for (int offset = -1; offset <= 1; offset++) {
                    int dx = breachSide == 0 ? 4 : breachSide == 1 ? -4 : offset;
                    int dz = breachSide == 2 ? 4 : breachSide == 3 ? -4 : offset;
                    putAir(chunk, cx + dx, baseY + dy, cz + dz);
                }
            }
            putHard(chunk, cx + 4, baseY + 1, cz + 2, dark);
            putHard(chunk, cx - 4, baseY + 2, cz - 2, orange);
            putHard(chunk, cx + 5, baseY + 1, cz - 1, hull);
        }
    }


        int cx = site.x();
        int cz = site.z();
        BlockState hull = Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState();
        BlockState orange = Blocks.ORANGE_CONCRETE.defaultBlockState();
        BlockState glass = Blocks.LIGHT_BLUE_STAINED_GLASS.defaultBlockState();

        for (int dx = -3; dx <= 3; dx++) {
            for (int dz = -3; dz <= 3; dz++) {
                int distance = dx * dx + dz * dz;
                if (distance <= 10) putHard(chunk, cx + dx, baseY, cz + dz, hull);
                for (int dy = 1; dy <= 4; dy++) {
                    if (distance >= 7 && distance <= 13) {
                        putHard(chunk, cx + dx, baseY + dy, cz + dz,
                                (dy == 2 && (dx == 0 || dz == 0)) ? glass : hull);
                    }
                }
            }
        }
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                if (dx * dx + dz * dz <= 5) {
                    putHard(chunk, cx + dx, baseY + 5, cz + dz, orange);
                }
            }
        }
        putHard(chunk, cx, baseY + 6, cz, Blocks.ORANGE_CONCRETE.defaultBlockState());
        putHard(chunk, cx, baseY + 7, cz, Blocks.LANTERN.defaultBlockState());
    }

    private static void buildWreck(ChunkAccess chunk, Site site, int baseY) {
        int cx = site.x();
        int cz = site.z();
        long seed = hash(cx, cz, site.id().hashCode());
        boolean small = site.id().contains("scatter") || site.id().contains("small");
        int length = small ? 5 + (int) Math.floorMod(seed, 4)
                : 10 + (int) Math.floorMod(seed, 6);
        int width = small ? 3 + (int) Math.floorMod(seed >>> 5, 3)
                : 5 + (int) Math.floorMod(seed >>> 7, 4);
        int height = small ? 3 + (int) Math.floorMod(seed >>> 11, 3)
                : 4 + (int) Math.floorMod(seed >>> 13, 3);
        double angle = Math.floorMod(seed >>> 17, 6283) / 1000.0D;
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);

        BlockState hull = Blocks.GRAY_CONCRETE.defaultBlockState();
        BlockState darkHull = Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState();
        BlockState rib = Blocks.IRON_BLOCK.defaultBlockState();
        BlockState accent = Blocks.ORANGE_TERRACOTTA.defaultBlockState();
        BlockState window = Blocks.LIGHT_BLUE_STAINED_GLASS.defaultBlockState();
        BlockState hazard = Blocks.YELLOW_CONCRETE.defaultBlockState();

        // Each wreck gets a deterministic multi-section silhouette. Scatter pieces
        // are short and torn apart; large wrecks have two or three connected modules.
        int moduleLength = small ? 4 : 7 + (int) Math.floorMod(seed >>> 21, 4);
        for (int u = -length; u <= length; u++) {
            int module = Math.floorDiv(u + length, moduleLength);
            for (int v = -width; v <= width; v++) {
                int x = cx + (int) Math.round(u * cos - v * sin);
                int z = cz + (int) Math.round(u * sin + v * cos);
                boolean sideWall = Math.abs(v) == width;
                boolean endWall = Math.abs(u) == length;
                boolean ribLine = Math.floorMod(u + length, moduleLength) == 0;

                // Deck plating is interrupted by impact holes and missing panels.
                if (Math.floorMod((int) hash(x, z, seed + 0xD3C0L), small ? 7 : 13) != 0) {
                    putHard(chunk, x, baseY, z,
                            u == 0 && v == 0 ? rib : (ribLine ? rib : hull));
                }

                for (int dy = 1; dy <= height; dy++) {
                    boolean bulkhead = ribLine && dy < height;
                    boolean damagedOpening = !small
                            && sideWall
                            && Math.floorMod((int) hash(x, z, seed + dy * 71L), 11) < 3;
                    boolean brokenRoof = dy == height
                            && Math.floorMod((int) hash(x, z, seed + 0xA551L), small ? 3 : 5) != 0;
                    if ((sideWall || endWall || bulkhead) && !damagedOpening) {
                        BlockState part = (dy == 2 && Math.floorMod(u + v, 4) == 0)
                                ? window : ((bulkhead || Math.abs(v) == width) ? darkHull : hull);
                        if (dy == height - 1 && Math.floorMod(u * 3 + v, 9) == 0) part = accent;
                        putHard(chunk, x, baseY + dy, z, part);
                    }
                    if (brokenRoof && (sideWall || ribLine || Math.floorMod(u * 7 + v, 5) == 0)) {
                        putHard(chunk, x, baseY + dy, z, rib);
                    }
                }

                // Hazard markings around access hatches and bent deck plates.
                if ((Math.abs(u) == length - 1 || ribLine)
                        && Math.floorMod(u + v, 5) == 0) {
                    putHard(chunk, x, baseY + 1, z, hazard);
                }
            }
        }

        // Interior cargo, broken pipes, a tilted support and a branching hull fragment.
        int crateU = (int) Math.floorMod(seed >>> 27, Math.max(1, length - 2)) - length / 2;
        putRotated(chunk, cx, cz, cos, sin, crateU, 0, baseY + 1, Blocks.BARREL.defaultBlockState());
        putRotated(chunk, cx, cz, cos, sin, crateU + 2, 1, baseY + 2, Blocks.IRON_BLOCK.defaultBlockState());
        putRotated(chunk, cx, cz, cos, sin, -length + 1, width + 2, baseY + 1, darkHull);
        putRotated(chunk, cx, cz, cos, sin, -length + 2, width + 3, baseY + 2, rib);
        putRotated(chunk, cx, cz, cos, sin, length - 2, -width - 2, baseY + 1, accent);
        putRotated(chunk, cx, cz, cos, sin, length - 1, -width - 3, baseY + 2, rib);
    }


        int length = 5 + (int) Math.floorMod(hash(site.x(), site.z(), 0xAE71L), 5);
        int width = 3 + (int) Math.floorMod(hash(site.x(), site.z(), 0xBEEFL), 3);
        int height = 3 + (int) Math.floorMod(hash(site.x(), site.z(), 0xC0DEL), 3);
        double angle = (Math.floorMod(hash(site.x(), site.z(), 0xA61EL), 6283) / 1000.0);
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);

        BlockState hull = Blocks.GRAY_CONCRETE.defaultBlockState();
        BlockState edge = Blocks.IRON_BLOCK.defaultBlockState();
        BlockState accent = Blocks.ORANGE_TERRACOTTA.defaultBlockState();
        BlockState window = Blocks.LIGHT_BLUE_STAINED_GLASS.defaultBlockState();

        for (int u = -length; u <= length; u++) {
            for (int v = -width; v <= width; v++) {
                int x = site.x() + (int) Math.round(u * cos - v * sin);
                int z = site.z() + (int) Math.round(u * sin + v * cos);
                boolean boundary = Math.abs(u) == length || Math.abs(v) == width;
                if (u % 4 == 0 || boundary) {
                    putHard(chunk, x, baseY, z, edge);
                }
                for (int dy = 1; dy <= height; dy++) {
                    boolean wall = boundary && dy < height;
                    if (wall && (Math.floorMod(u * 7 + v * 11 + dy, 13) != 0)) {
                        BlockState part = (dy == 2 && Math.floorMod(u + v, 5) == 0)
                                ? window : hull;
                        putHard(chunk, x, baseY + dy, z, part);
                    }
                    if (!boundary && dy == 1 && Math.floorMod(u * 3 + v, 4) == 0) {
                        putHard(chunk, x, baseY + dy, z, hull);
                    }
                }
                if (boundary && Math.floorMod(u * 5 + v, 9) == 0) {
                    putHard(chunk, x, baseY + height, z, accent);
                }
            }
        }
    }

    private static void buildDegasiBase(ChunkAccess chunk, Site site, int baseY) {
        int cx = site.x();
        int cz = site.z();
        boolean surface = site.id().startsWith("degasi_floating");
        boolean observatory = site.id().contains("observatory");
        BlockState frame = Blocks.IRON_BLOCK.defaultBlockState();
        BlockState shell = Blocks.QUARTZ_BLOCK.defaultBlockState();
        BlockState glass = Blocks.LIGHT_BLUE_STAINED_GLASS.defaultBlockState();
        BlockState floor = Blocks.SMOOTH_STONE.defaultBlockState();

        if (surface && observatory) {
            // Small geodesic glass observatories sit on separate island peaks.
            for (int dy = 0; dy <= 7; dy++) {
                double radius = dy <= 2 ? 4.2D : Math.max(1.0D, 4.2D - (dy - 2) * 0.62D);
                for (int dx = -5; dx <= 5; dx++) {
                    for (int dz = -5; dz <= 5; dz++) {
                        double distance = Math.sqrt(dx * dx + dz * dz);
                        if (distance > radius) continue;
                        boolean surfaceLayer = dy == 0 || distance >= radius - 0.9D || dy == 7;
                        if (surfaceLayer) {
                            BlockState part = (dy == 0 || Math.floorMod(dx + dz, 4) == 0)
                                    ? frame : glass;
                            putHard(chunk, cx + dx, baseY + dy, cz + dz, part);
                        } else {
                            putAir(chunk, cx + dx, baseY + dy, cz + dz);
                        }
                    }
                }
            }
            for (int dx : new int[]{-3, 3}) {
                for (int dz : new int[]{-3, 3}) {
                    for (int dy = -3; dy < 0; dy++) {
                        putHard(chunk, cx + dx, baseY + dy, cz + dz, frame);
                    }
                }
            }
            putHard(chunk, cx, baseY + 1, cz, Blocks.BARREL.defaultBlockState());
            putHard(chunk, cx + 1, baseY + 1, cz, Blocks.LANTERN.defaultBlockState());
            putHard(chunk, cx - 1, baseY + 1, cz, Blocks.COMPOSTER.defaultBlockState());
            return;
        }

        if (surface) {
            // Main Floating Island base: a broad two-storey habitat with a glazed
            // observatory wing, a service pod and a raised exterior walkway.
            buildCylinderRoom(chunk, cx, baseY, cz, 7, 6, shell, floor, frame, true);
            buildCylinderRoom(chunk, cx + 10, baseY + 1, cz + 1, 4, 5, glass, floor, frame, true);
            for (int dx = -2; dx <= 10; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if (dx >= 6 && dx <= 8) continue;
                    putHard(chunk, cx + dx, baseY + 2, cz + dz, frame);
                }
            }
            for (int dx = -4; dx <= 4; dx++) {
                putHard(chunk, cx + dx, baseY + 7, cz - 7, frame);
            }
            putAir(chunk, cx + 2, baseY + 3, cz);
            putHard(chunk, cx - 3, baseY + 1, cz - 2, Blocks.BARREL.defaultBlockState());
            putHard(chunk, cx - 2, baseY + 1, cz - 2, Blocks.CRAFTING_TABLE.defaultBlockState());
            putHard(chunk, cx + 3, baseY + 1, cz + 2, Blocks.COMPOSTER.defaultBlockState());
            putHard(chunk, cx + 10, baseY + 1, cz, Blocks.LANTERN.defaultBlockState());
            return;
        }

        // The two submerged Degasi bases are deliberately not air-filled:
        // their damaged habitats are flooded and retain the generated water volume.
        int length = site.id().contains("jellyshroom") ? 8 : 10;
        int radius = site.id().contains("jellyshroom") ? 5 : 6;
        buildCylinderRoom(chunk, cx - 5, baseY, cz, radius, 6, frame, floor, glass, false);
        buildCylinderRoom(chunk, cx + 5, baseY + 1, cz + 2, radius, 5, frame, floor, glass, false);
        for (int dx = -5; dx <= 5; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                if (Math.abs(dx) < 4 && Math.abs(dz) < 2) {
                    putHard(chunk, cx + dx, baseY + 2, cz + dz, glass);
                }
            }
        }
        // Open a broken access collar between the modules; water is continuous.
        for (int dy = 2; dy <= 4; dy++) {
            for (int dz = -1; dz <= 1; dz++) {
                putAir(chunk, cx, baseY + dy, cz + dz);
            }
        }
        putHard(chunk, cx - 2, baseY + 1, cz + 1, Blocks.BARREL.defaultBlockState());
        putHard(chunk, cx + 7, baseY + 1, cz + 2, Blocks.IRON_BLOCK.defaultBlockState());
        putHard(chunk, cx - 9, baseY + 1, cz - 2, Blocks.SEA_LANTERN.defaultBlockState());
    }


        int cx = site.x();
        int cz = site.z();
        BlockState frame = Blocks.IRON_BLOCK.defaultBlockState();
        BlockState glass = Blocks.GLASS.defaultBlockState();
        BlockState floor = Blocks.SMOOTH_STONE.defaultBlockState();

        for (int dx = -5; dx <= 5; dx++) {
            for (int dz = -4; dz <= 4; dz++) {
                putHard(chunk, cx + dx, baseY, cz + dz, floor);
                if (Math.abs(dx) == 5 || Math.abs(dz) == 4) {
                    for (int dy = 1; dy <= 4; dy++) {
                        putHard(chunk, cx + dx, baseY + dy, cz + dz,
                                dy == 1 || dy == 4 ? frame : glass);
                    }
                }
            }
        }
        for (int dx : new int[]{-5, 5}) {
            for (int dz : new int[]{-4, 4}) {
                for (int dy = 5; dy <= 6; dy++) {
                    putHard(chunk, cx + dx, baseY + dy, cz + dz, frame);
                }
            }
        }
        for (int dx = -2; dx <= 2; dx++) {
            putHard(chunk, cx + dx, baseY + 5, cz, Blocks.SEA_LANTERN.defaultBlockState());
        }
    }

    private static void buildAlienArch(ChunkAccess chunk, Site site, int baseY) {
        int cx = site.x();
        int cz = site.z();
        boolean principal = site.id().contains("principal") || site.id().contains("pcf");
        int halfWidth = principal ? 9 : 7;
        int height = principal ? 16 : 13;
        BlockState brick = Blocks.PRISMARINE_BRICKS.defaultBlockState();
        BlockState dark = Blocks.DARK_PRISMARINE.defaultBlockState();
        BlockState light = Blocks.SEA_LANTERN.defaultBlockState();
        BlockState accent = Blocks.CYAN_CONCRETE.defaultBlockState();

        // Wide stepped landing pad.
        for (int dx = -halfWidth - 3; dx <= halfWidth + 3; dx++) {
            for (int dz = -4; dz <= 4; dz++) {
                if (Math.abs(dx) <= halfWidth + 3 - Math.abs(dz) / 2) {
                    putHard(chunk, cx + dx, baseY, cz + dz,
                            Math.floorMod(dx + dz, 7) == 0 ? dark : brick);
                }
            }
        }

        // Paired uprights taper toward a ribbed, segmented crown.
        for (int side : new int[]{-1, 1}) {
            for (int dy = 1; dy <= height; dy++) {
                int inset = dy > height - 4 ? (dy - (height - 4)) / 2 : 0;
                for (int dz = -2; dz <= 2; dz++) {
                    int x = cx + side * (halfWidth - inset);
                    BlockState part = (dy % 4 == 0 || Math.abs(dz) == 2) ? dark : brick;
                    putHard(chunk, x, baseY + dy, cz + dz, part);
                    if (Math.abs(dz) == 2 && dy % 3 == 0) {
                        putHard(chunk, x + side, baseY + dy, cz + dz, light);
                    }
                }
                // Side buttresses lean inward with height.
                if (dy % 2 == 0) {
                    putHard(chunk, cx + side * (halfWidth - dy / 6), baseY + dy, cz - 3, accent);
                    putHard(chunk, cx + side * (halfWidth - dy / 6), baseY + dy, cz + 3, accent);
                }
            }
        }

        for (int dx = -halfWidth; dx <= halfWidth; dx++) {
            int archY = height - (int) Math.round(Math.abs(dx) * 0.52D);
            for (int dz = -2; dz <= 2; dz++) {
                BlockState part = (Math.floorMod(dx + dz, 5) == 0) ? light : brick;
                putHard(chunk, cx + dx, baseY + archY, cz + dz, part);
                if (Math.abs(dz) == 2 && dx % 3 == 0) {
                    putHard(chunk, cx + dx, baseY + archY - 1, cz + dz, dark);
                }
            }
        }

        // Inner portal ring and the characteristic green-blue energy nodes.
        for (int dy = 3; dy <= height - 2; dy++) {
            putHard(chunk, cx - 1, baseY + dy, cz - 1, light);
            putHard(chunk, cx + 1, baseY + dy, cz + 1, light);
        }
        putHard(chunk, cx, baseY + 12, cz, light);
        putHard(chunk, cx, baseY + height + 1, cz, light);
        putHard(chunk, cx, baseY + height + 2, cz, accent);
        putHard(chunk, cx, baseY - 1, cz, dark);
    }


        int cx = site.x();
        int cz = site.z();
        BlockState brick = Blocks.PRISMARINE_BRICKS.defaultBlockState();
        BlockState dark = Blocks.DARK_PRISMARINE.defaultBlockState();
        BlockState light = Blocks.SEA_LANTERN.defaultBlockState();
        int halfWidth = 6;
        int height = 11;

        for (int side : new int[]{-1, 1}) {
            for (int dy = 0; dy <= height; dy++) {
                for (int dz = -2; dz <= 2; dz++) {
                    putHard(chunk, cx + side * halfWidth, baseY + dy, cz + dz,
                            dy % 4 == 0 ? dark : brick);
                }
            }
        }
        for (int dx = -halfWidth; dx <= halfWidth; dx++) {
            int archY = height - (int) Math.round(Math.abs(dx) * 0.55);
            for (int dz = -2; dz <= 2; dz++) {
                putHard(chunk, cx + dx, baseY + archY, cz + dz,
                        Math.floorMod(dx + dz, 5) == 0 ? light : brick);
            }
        }
        putHard(chunk, cx, baseY + height + 1, cz, light);
        putHard(chunk, cx, baseY - 1, cz, dark);
    }

    private static void buildAlienFacility(ChunkAccess chunk, Site site, int baseY) {
        switch (site.id()) {
            case "quarantine_enforcement_platform" -> buildQuarantinePlatform(chunk, site.x(), site.z(), baseY);
            case "qep_underwater_section" -> buildQepUnderwaterSection(chunk, site.x(), site.z(), baseY);
            case "disease_research_facility" -> buildDiseaseResearchFacility(chunk, site.x(), site.z(), baseY);
            case "alien_thermal_plant" -> buildAlienThermalPlant(chunk, site.x(), site.z(), baseY);
            case "primary_containment_facility" -> buildPrimaryContainmentFacility(chunk, site.x(), site.z(), baseY);
            default -> buildAlienSanctuaryCache(chunk, site.x(), site.z(), baseY, site.id());
        }
    }

    private static void buildQuarantinePlatform(ChunkAccess chunk, int cx, int cz, int baseY) {
        BlockState brick = Blocks.DARK_PRISMARINE.defaultBlockState();
        BlockState trim = Blocks.PRISMARINE_BRICKS.defaultBlockState();
        BlockState glass = Blocks.CYAN_STAINED_GLASS.defaultBlockState();
        BlockState light = Blocks.SEA_LANTERN.defaultBlockState();

        // Mountain Island platform: stepped square foundation and central tower.
        for (int layer = 0; layer < 7; layer++) {
            int radius = 15 - layer * 2;
            int y = baseY + layer * 2;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (Math.abs(dx) == radius || Math.abs(dz) == radius || layer == 0) {
                        putHard(chunk, cx + dx, y, cz + dz,
                                layer % 2 == 0 ? brick : trim);
                    }
                }
            }
        }
        for (int dy = 1; dy <= 29; dy++) {
            int radius = dy < 18 ? 6 : dy < 24 ? 4 : 3;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (Math.abs(dx) == radius || Math.abs(dz) == radius) {
                        BlockState part = (dy % 4 == 0) ? light : brick;
                        if (dy == 8 || dy == 15 || dy == 22) part = glass;
                        putHard(chunk, cx + dx, baseY + dy, cz + dz, part);
                    }
                }
            }
        }

        // Tower spine, gun barrel and the crown that raises during the firing sequence.
        for (int dy = 12; dy <= 39; dy++) {
            putHard(chunk, cx, baseY + dy, cz, dy % 4 == 0 ? light : brick);
            if (dy >= 25) {
                putHard(chunk, cx + 1, baseY + dy, cz, trim);
                putHard(chunk, cx - 1, baseY + dy, cz, trim);
                putHard(chunk, cx, baseY + dy, cz + 1, trim);
                putHard(chunk, cx, baseY + dy, cz - 1, trim);
            }
        }
        for (int dx = -5; dx <= 5; dx++) {
            for (int dz = -5; dz <= 5; dz++) {
                if (dx * dx + dz * dz <= 25) {
                    putHard(chunk, cx + dx, baseY + 40, cz + dz,
                            Math.abs(dx) == 5 || Math.abs(dz) == 5 ? light : brick);
                }
            }
        }

        // Dry entrance foyer and a separate control room, each sealed from the sea.
        buildRectangularRoom(chunk, cx - 8, baseY + 2, cz, 5, 5, 8,
                trim, brick, brick, true);
        buildRectangularRoom(chunk, cx + 8, baseY + 14, cz, 4, 4, 7,
                trim, brick, brick, true);
        putHard(chunk, cx - 8, baseY + 3, cz, Blocks.BARREL.defaultBlockState());
        putHard(chunk, cx - 8, baseY + 3, cz + 2, light);
        putHard(chunk, cx + 8, baseY + 15, cz, Blocks.IRON_BLOCK.defaultBlockState());

        // External pylons and suspended support ribs.
        for (int side : new int[]{-1, 1}) {
            for (int dz : new int[]{-10, 10}) {
                for (int dy = -2; dy <= 7; dy++) {
                    putHard(chunk, cx + side * 18, baseY + dy, cz + dz, brick);
                }
                putHard(chunk, cx + side * 17, baseY + 8, cz + dz, light);
            }
        }
    }

    private static void buildQepUnderwaterSection(ChunkAccess chunk, int cx, int cz, int baseY) {
        BlockState dark = Blocks.DARK_PRISMARINE.defaultBlockState();
        BlockState brick = Blocks.PRISMARINE_BRICKS.defaultBlockState();
        BlockState glass = Blocks.CYAN_STAINED_GLASS.defaultBlockState();
        // Lower dock / moonpool neck. The inner airlock is on the west side;
        // the point east of the dock remains open sea.
        buildRectangularRoom(chunk, cx - 5, baseY, cz, 8, 6, 7,
                brick, dark, dark, true);
        for (int dx = -12; dx <= 12; dx++) {
            for (int dz = -7; dz <= 7; dz++) {
                if (Math.abs(dx) == 12 || Math.abs(dz) == 7) {
                    putHard(chunk, cx + dx, baseY + 1, cz + dz, dark);
                }
            }
        }
        for (int dy = 0; dy <= 6; dy++) {
            putHard(chunk, cx + 10, baseY + dy, cz, dy == 3 ? glass : dark);
        }
        putHard(chunk, cx + 10, baseY, cz, dark);
        putHard(chunk, cx + 10, baseY + 6, cz, brick);
        putHard(chunk, cx - 5, baseY + 8, cz, Blocks.SEA_LANTERN.defaultBlockState());
    }

    private static void buildDiseaseResearchFacility(ChunkAccess chunk, int cx, int cz, int baseY) {
        BlockState dark = Blocks.DARK_PRISMARINE.defaultBlockState();
        BlockState brick = Blocks.PRISMARINE_BRICKS.defaultBlockState();
        BlockState glass = Blocks.CYAN_STAINED_GLASS.defaultBlockState();
        BlockState accent = Blocks.PURPLE_STAINED_GLASS.defaultBlockState();
        // This facility is flooded in the original: do not carve air from its rooms.
        buildRectangularRoom(chunk, cx, baseY, cz, 13, 9, 9,
                dark, brick, dark, false);
        buildRectangularRoom(chunk, cx - 15, baseY + 1, cz - 4, 5, 5, 7,
                brick, dark, dark, false);
        buildRectangularRoom(chunk, cx + 15, baseY + 1, cz + 4, 5, 5, 7,
                brick, dark, dark, false);

        // A straight, partially collapsed main passage links the entrance to the labs.
        for (int u = -19; u <= 19; u++) {
            for (int dy = 1; dy <= 5; dy++) {
                if (Math.floorMod(u * 7 + dy * 3, 17) != 0) {
                    putHard(chunk, cx + u, baseY + dy, cz - 10,
                            dy == 1 ? brick : dark);
                    putHard(chunk, cx + u, baseY + dy, cz - 12,
                            dy == 1 ? brick : dark);
                }
            }
        }
        // Specimen aquariums, force-field laboratory, and the Warper work bay.
        for (int tank : new int[]{-8, 0, 8}) {
            for (int dx = -2; dx <= 2; dx++) {
                for (int dz = -2; dz <= 2; dz++) {
                    for (int dy = 2; dy <= 5; dy++) {
                        if (Math.abs(dx) == 2 || Math.abs(dz) == 2 || dy == 5) {
                            putHard(chunk, cx + tank + dx, baseY + dy, cz + dz, glass);
                        }
                    }
                }
            }
        }
        for (int dy = 1; dy <= 5; dy++) {
            putHard(chunk, cx - 10, baseY + dy, cz + 6, accent);
            putHard(chunk, cx + 10, baseY + dy, cz - 6, accent);
        }
        putHard(chunk, cx + 5, baseY + 2, cz + 5, Blocks.BARREL.defaultBlockState());
        putHard(chunk, cx + 6, baseY + 2, cz + 5, Blocks.IRON_BLOCK.defaultBlockState());
        putHard(chunk, cx - 5, baseY + 2, cz - 5, Blocks.SEA_LANTERN.defaultBlockState());
    }

    private static void buildAlienThermalPlant(ChunkAccess chunk, int cx, int cz, int baseY) {
        BlockState dark = Blocks.POLISHED_BLACKSTONE_BRICKS.defaultBlockState();
        BlockState alloy = Blocks.PRISMARINE_BRICKS.defaultBlockState();
        BlockState gold = Blocks.GOLD_BLOCK.defaultBlockState();
        BlockState green = Blocks.LIME_STAINED_GLASS.defaultBlockState();
        BlockState light = Blocks.SEA_LANTERN.defaultBlockState();
        // The Lava Castle plant is dry inside, with a central thermal generator hall.
        buildRectangularRoom(chunk, cx, baseY, cz, 12, 10, 14,
                alloy, dark, dark, true);

        // Reinforced exterior buttresses and glowing control strips.
        for (int side : new int[]{-1, 1}) {
            for (int dz : new int[]{-8, 8}) {
                for (int dy = 1; dy <= 12; dy++) {
                    putHard(chunk, cx + side * 12, baseY + dy, cz + dz,
                            dy % 3 == 0 ? light : dark);
                }
            }
        }
        for (int dx = -9; dx <= 9; dx++) {
            if (dx % 3 == 0) putHard(chunk, cx + dx, baseY + 11, cz - 10, green);
        }

        // Three-tier generator pedestal, central ion column and suspended ring.
        for (int radius = 5; radius >= 2; radius--) {
            int y = baseY + (6 - radius);
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (Math.abs(dx) == radius || Math.abs(dz) == radius) {
                        putHard(chunk, cx + dx, y, cz + dz, radius % 2 == 0 ? gold : dark);
                    }
                }
            }
        }
        for (int dy = 2; dy <= 12; dy++) {
            putHard(chunk, cx, baseY + dy, cz, dy % 3 == 0 ? light : gold);
            putHard(chunk, cx + 1, baseY + dy, cz, dark);
            putHard(chunk, cx - 1, baseY + dy, cz, dark);
        }
        for (int dx = -6; dx <= 6; dx++) {
            for (int dz = -6; dz <= 6; dz++) {
                if (dx * dx + dz * dz >= 25 && dx * dx + dz * dz <= 36) {
                    putHard(chunk, cx + dx, baseY + 13, cz + dz, green);
                }
            }
        }
        putHard(chunk, cx + 6, baseY + 2, cz, Blocks.BARREL.defaultBlockState());
        putHard(chunk, cx - 6, baseY + 2, cz, Blocks.IRON_BLOCK.defaultBlockState());
        putHard(chunk, cx, baseY + 14, cz, light);
    }

    private static void buildPrimaryContainmentFacility(ChunkAccess chunk, int cx, int cz, int baseY) {
        BlockState dark = Blocks.DARK_PRISMARINE.defaultBlockState();
        BlockState brick = Blocks.PRISMARINE_BRICKS.defaultBlockState();
        BlockState glass = Blocks.CYAN_STAINED_GLASS.defaultBlockState();
        BlockState light = Blocks.SEA_LANTERN.defaultBlockState();
        BlockState accent = Blocks.PURPUR_BLOCK.defaultBlockState();

        // The main Antechamber is an octagonal dry hall with six lateral doorways.
        for (int dx = -22; dx <= 22; dx++) {
            for (int dz = -22; dz <= 22; dz++) {
                double distance = Math.sqrt(dx * dx + dz * dz);
                if (distance > 22.0D) continue;
                putHard(chunk, cx + dx, baseY, cz + dz, dark);
                if (distance >= 20.4D || dx == -22 || dz == -22) {
                    for (int dy = 1; dy <= 12; dy++) {
                        putHard(chunk, cx + dx, baseY + dy, cz + dz,
                                dy % 4 == 0 ? brick : dark);
                    }
                } else {
                    for (int dy = 1; dy <= 11; dy++) putAir(chunk, cx + dx, baseY + dy, cz + dz);
                }
                if (distance >= 20.5D) {
                    putHard(chunk, cx + dx, baseY + 13, cz + dz, brick);
                }
            }
        }

        // Central Ion Cube Fabricator pillar and surrounding display plinths.
        for (int dy = 1; dy <= 9; dy++) {
            putHard(chunk, cx, baseY + dy, cz, dy % 3 == 0 ? light : dark);
            putHard(chunk, cx + 1, baseY + dy, cz, brick);
            putHard(chunk, cx - 1, baseY + dy, cz, brick);
        }
        for (int side = -1; side <= 1; side += 2) {
            for (int offset = -1; offset <= 1; offset += 2) {
                putHard(chunk, cx + side * 6, baseY + 1, cz + offset * 6, accent);
                putHard(chunk, cx + side * 6, baseY + 2, cz + offset * 6, light);
            }
        }

        // Side chambers: pipe room, dissection lab, and a dry equipment vestibule.
        buildRectangularRoom(chunk, cx - 15, baseY + 1, cz, 5, 5, 8,
                brick, dark, dark, true);
        buildRectangularRoom(chunk, cx + 15, baseY + 1, cz, 5, 5, 8,
                brick, dark, dark, true);
        buildRectangularRoom(chunk, cx, baseY + 1, cz - 15, 5, 5, 8,
                brick, dark, dark, true);

        // Aquarium wing: a glass enclosure remains water-filled, unlike the dry Antechamber.
        int tankX = cx + 15;
        int tankZ = cz + 15;
        for (int dx = -6; dx <= 6; dx++) {
            for (int dz = -6; dz <= 6; dz++) {
                for (int dy = 1; dy <= 9; dy++) {
                    boolean shell = Math.abs(dx) == 6 || Math.abs(dz) == 6 || dy == 9;
                    if (shell) putHard(chunk, tankX + dx, baseY + dy, tankZ + dz, glass);
                    else putWater(chunk, tankX + dx, baseY + dy, tankZ + dz);
                }
            }
        }
        // Five egg plinths in the water-filled habitat.
        int[][] eggOffsets = {{-3, -2}, {-1, 2}, {2, -2}, {3, 2}, {0, 0}};
        for (int[] offset : eggOffsets) {
            putHard(chunk, tankX + offset[0], baseY + 2, tankZ + offset[1], accent);
            putHard(chunk, tankX + offset[0], baseY + 3, tankZ + offset[1], light);
        }
        putHard(chunk, tankX, baseY + 10, tankZ, light);
    }

    private static void buildAlienSanctuaryCache(
            ChunkAccess chunk, int cx, int cz, int baseY, String id
    ) {
        BlockState dark = Blocks.DARK_PRISMARINE.defaultBlockState();
        BlockState brick = Blocks.PRISMARINE_BRICKS.defaultBlockState();
        BlockState glass = Blocks.CYAN_STAINED_GLASS.defaultBlockState();
        BlockState light = Blocks.SEA_LANTERN.defaultBlockState();
        int radius = id.contains("laboratory") ? 10 : 7;
        int height = id.contains("laboratory") ? 9 : 7;
        buildRectangularRoom(chunk, cx, baseY, cz, radius, radius, height,
                brick, dark, dark, true);
        for (int dx = -radius - 2; dx <= radius + 2; dx++) {
            if (Math.abs(dx) % 3 == 0) {
                putHard(chunk, cx + dx, baseY + height + 1, cz - radius - 2, light);
                putHard(chunk, cx + dx, baseY + height + 1, cz + radius + 2, light);
            }
        }
        for (int dy = 1; dy <= height - 1; dy++) {
            putHard(chunk, cx, baseY + dy, cz, dy % 2 == 0 ? light : dark);
        }
        putHard(chunk, cx, baseY + 1, cz + 3, Blocks.BARREL.defaultBlockState());
        putHard(chunk, cx + 2, baseY + 1, cz - 3, glass);
    }

    private static void buildRectangularRoom(
            ChunkAccess chunk, int cx, int baseY, int cz,
            int radiusX, int radiusZ, int height,
            BlockState wall, BlockState floor, BlockState roof, boolean dry
    ) {
        for (int dx = -radiusX; dx <= radiusX; dx++) {
            for (int dz = -radiusZ; dz <= radiusZ; dz++) {
                boolean boundary = Math.abs(dx) == radiusX || Math.abs(dz) == radiusZ;
                putHard(chunk, cx + dx, baseY, cz + dz, floor);
                putHard(chunk, cx + dx, baseY + height, cz + dz, roof);
                for (int dy = 1; dy < height; dy++) {
                    if (boundary) putHard(chunk, cx + dx, baseY + dy, cz + dz, wall);
                    else if (dry) putAir(chunk, cx + dx, baseY + dy, cz + dz);
                }
            }
        }
    }

    private static void buildCylinderRoom(
            ChunkAccess chunk, int cx, int baseY, int cz,
            int radius, int height, BlockState wall, BlockState floor, BlockState roof, boolean dry
    ) {
        for (int dy = 0; dy <= height; dy++) {
            double layerRadius = dy <= height - 2 ? radius : Math.max(1.0D, radius - (dy - (height - 2)) * 0.75D);
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    double distance = Math.sqrt(dx * dx + dz * dz);
                    if (distance > layerRadius) continue;
                    boolean shell = dy == 0 || dy == height || distance >= layerRadius - 1.0D;
                    if (shell) {
                        BlockState part = dy == 0 ? floor : (dy == height ? roof : wall);
                        putHard(chunk, cx + dx, baseY + dy, cz + dz, part);
                    } else if (dry) {
                        putAir(chunk, cx + dx, baseY + dy, cz + dz);
                    }
                }
            }
        }
    }


        int cx = site.x();
        int cz = site.z();
        BlockState brick = Blocks.PRISMARINE_BRICKS.defaultBlockState();
        BlockState dark = Blocks.DARK_PRISMARINE.defaultBlockState();
        BlockState light = Blocks.SEA_LANTERN.defaultBlockState();
        BlockState glass = Blocks.CYAN_STAINED_GLASS.defaultBlockState();

        for (int layer = 0; layer < 7; layer++) {
            int radius = 10 - layer;
            int y = baseY + layer * 2;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (Math.abs(dx) == radius || Math.abs(dz) == radius
                            || layer == 0 || (layer % 2 == 0 && dx % 4 == 0 && dz % 4 == 0)) {
                        BlockState material = (layer % 3 == 0) ? dark : brick;
                        putHard(chunk, cx + dx, y, cz + dz, material);
                    }
                    if (layer >= 2 && Math.abs(dx) == radius && dz % 3 == 0) {
                        putHard(chunk, cx + dx, y + 1, cz + dz, glass);
                    }
                }
            }
        }
        for (int dy = 0; dy <= 17; dy++) {
            putHard(chunk, cx, baseY + dy, cz, dy % 4 == 0 ? light : dark);
            if (dy % 3 == 0) {
                putHard(chunk, cx + 1, baseY + dy, cz, brick);
                putHard(chunk, cx - 1, baseY + dy, cz, brick);
            }
        }
    }

    private static void buildThermalVent(ChunkAccess chunk, Site site, int baseY) {
        int cx = site.x();
        int cz = site.z();
        for (int dx = -4; dx <= 4; dx++) {
            for (int dz = -4; dz <= 4; dz++) {
                int d2 = dx * dx + dz * dz;
                if (d2 >= 5 && d2 <= 18) {
                    putHard(chunk, cx + dx, baseY, cz + dz, Blocks.MAGMA_BLOCK.defaultBlockState());
                }
            }
        }
        for (int dy = 1; dy <= 5; dy++) {
            putHard(chunk, cx, baseY + dy, cz, dy == 5
                    ? Blocks.MAGMA_BLOCK.defaultBlockState()
                    : Blocks.BLACKSTONE.defaultBlockState());
        }
        putHard(chunk, cx + 1, baseY + 1, cz, Blocks.MAGMA_BLOCK.defaultBlockState());
        putHard(chunk, cx - 1, baseY + 1, cz, Blocks.MAGMA_BLOCK.defaultBlockState());
    }

    private static void buildAurora(ChunkAccess chunk, int cx, int cz) {
        ChunkPos pos = chunk.getPos();
        int minX = pos.getMinBlockX();
        int minZ = pos.getMinBlockZ();
        double angle = 0.48D;
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        int baseY = CraterTerrain.SEA_LEVEL - 9;

        BlockState hull = Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState();
        BlockState dark = Blocks.GRAY_CONCRETE.defaultBlockState();
        BlockState red = Blocks.RED_CONCRETE.defaultBlockState();
        BlockState glass = Blocks.LIGHT_BLUE_STAINED_GLASS.defaultBlockState();
        BlockState orange = Blocks.ORANGE_CONCRETE.defaultBlockState();

        for (int x = minX; x < minX + 16; x++) {
            for (int z = minZ; z < minZ + 16; z++) {
                double dx = x - cx;
                double dz = z - cz;
                double along = dx * cos + dz * sin;
                double side = -dx * sin + dz * cos;
                if (Math.abs(along) > 82.0D || Math.abs(side) > 17.0D) continue;

                double taper = Math.max(0.28D, 1.0D - Math.abs(along) / 110.0D);
                double halfWidth = 4.0D + 13.0D * taper;
                if (Math.abs(side) > halfWidth) continue;

                for (int dy = 0; dy <= 17; dy++) {
                    boolean outerWall = Math.abs(side) > halfWidth - 2.0D;
                    boolean deck = dy == 0 || dy == 5 || dy == 10 || dy == 17;
                    if (outerWall || deck) {
                        BlockState part = hull;
                        if (dy == 5 && Math.floorMod((int) along, 11) == 0) part = glass;
                        if (outerWall && Math.abs(side) > halfWidth - 1.0D && dy % 6 == 0) part = dark;
                        if (outerWall && dy == 4) part = red;
                        if (outerWall && dy == 8 && Math.floorMod((int) along, 5) == 0) part = orange;
                        putHard(chunk, x, baseY + dy, z, part);
                    }
                }

                // Raised forward bridge/control tower.
                if (along < -30.0D && along > -70.0D && Math.abs(side) < 7.0D) {
                    for (int dy = 18; dy <= 27; dy++) {
                        if (Math.abs(side) > 5.0D || dy == 27) {
                            putHard(chunk, x, baseY + dy, z,
                                    dy % 3 == 0 ? glass : hull);
                        }
                    }
                }
                // Broken stern plating and exposed structural ribs.
                if (along > 60.0D && Math.abs(side) > 8.0D
                        && Math.floorMod((int) (along * 3 + side * 7), 13) == 0) {
                    putHard(chunk, x, baseY + 11, z, dark);
                    putHard(chunk, x, baseY + 12, z, red);
                }
            }
        }

        buildAuroraInterior(chunk, cx, cz, cos, sin, baseY);
    }

    private static void buildAuroraInterior(
            ChunkAccess chunk, int cx, int cz, double cos, double sin, int baseY
    ) {
        BlockState wall = Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState();
        BlockState floor = Blocks.GRAY_CONCRETE.defaultBlockState();
        BlockState ceiling = Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState();
        BlockState glass = Blocks.LIGHT_BLUE_STAINED_GLASS.defaultBlockState();
        BlockState trim = Blocks.IRON_BLOCK.defaultBlockState();

        // Long connecting hallways on both decks.
        buildRotatedRoom(chunk, cx, cz, cos, sin, -70, 76, -4, 4,
                baseY, baseY + 4, wall, floor, ceiling, true, false);
        buildRotatedRoom(chunk, cx, cz, cos, sin, -64, 72, -4, 4,
                baseY + 5, baseY + 9, wall, floor, ceiling, true, false);

        // Lower deck: crew cabins, canteen, locker block, Prawn bay and cargo bay.
        buildRotatedRoom(chunk, cx, cz, cos, sin, -63, -49, -13, -4,
                baseY, baseY + 4, wall, floor, ceiling, true, true);
        buildRotatedRoom(chunk, cx, cz, cos, sin, -47, -30, -13, -4,
                baseY, baseY + 4, wall, floor, ceiling, true, true);
        buildRotatedRoom(chunk, cx, cz, cos, sin, -26, -14, 4, 13,
                baseY, baseY + 4, wall, floor, ceiling, true, true);
        buildRotatedRoom(chunk, cx, cz, cos, sin, -10, 13, -13, -4,
                baseY, baseY + 4, wall, floor, ceiling, true, true);
        buildRotatedRoom(chunk, cx, cz, cos, sin, 15, 34, 4, 13,
                baseY, baseY + 4, wall, floor, ceiling, true, true);
        buildRotatedRoom(chunk, cx, cz, cos, sin, 36, 49, -13, -4,
                baseY, baseY + 4, wall, floor, ceiling, true, true);

        // Upper deck: laboratory, administration, black-box room and bridge access.
        buildRotatedRoom(chunk, cx, cz, cos, sin, -58, -43, 4, 13,
                baseY + 5, baseY + 9, wall, floor, ceiling, true, true);
        buildRotatedRoom(chunk, cx, cz, cos, sin, -40, -25, 4, 13,
                baseY + 5, baseY + 9, wall, floor, ceiling, true, true);
        buildRotatedRoom(chunk, cx, cz, cos, sin, 39, 55, 4, 13,
                baseY + 5, baseY + 9, wall, floor, ceiling, true, true);

        // Drive-room machinery bay is sealed but flooded at the lower level.
        buildRotatedRoom(chunk, cx, cz, cos, sin, 59, 78, -13, 13,
                baseY + 5, baseY + 9, wall, floor, ceiling, false, true);

        // Readable interior landmarks: beds, lockers, cargo crates, work benches and reactor coils.
        putRotated(chunk, cx, cz, cos, sin, -55, -8, baseY + 1, Blocks.RED_BED.defaultBlockState());
        putRotated(chunk, cx, cz, cos, sin, -34, -8, baseY + 1, Blocks.BARREL.defaultBlockState());
        putRotated(chunk, cx, cz, cos, sin, -20, 8, baseY + 1, Blocks.BARREL.defaultBlockState());
        putRotated(chunk, cx, cz, cos, sin, 0, -8, baseY + 1, Blocks.IRON_BLOCK.defaultBlockState());
        putRotated(chunk, cx, cz, cos, sin, 22, 8, baseY + 1, Blocks.CHEST.defaultBlockState());
        putRotated(chunk, cx, cz, cos, sin, 27, 8, baseY + 1, Blocks.BARREL.defaultBlockState());
        putRotated(chunk, cx, cz, cos, sin, 45, 8, baseY + 6, Blocks.BREWING_STAND.defaultBlockState());
        putRotated(chunk, cx, cz, cos, sin, 50, 8, baseY + 6, Blocks.BARREL.defaultBlockState());
        for (int u = 63; u <= 75; u += 4) {
            putRotated(chunk, cx, cz, cos, sin, u, -8, baseY + 6, trim);
            putRotated(chunk, cx, cz, cos, sin, u, 8, baseY + 6, trim);
        }
        putRotated(chunk, cx, cz, cos, sin, -47, 8, baseY + 6, glass);
        putRotated(chunk, cx, cz, cos, sin, -31, 8, baseY + 6, glass);
    }

    private static void buildRotatedRoom(
            ChunkAccess chunk, int cx, int cz, double cos, double sin,
            int uMin, int uMax, int vMin, int vMax,
            int floorY, int ceilingY, BlockState wall, BlockState floor, BlockState roof,
            boolean dry, boolean doorwayToSpine
    ) {
        int midU = (uMin + uMax) / 2;
        int innerSide = vMin > 0 ? vMin : vMax;
        for (int u = uMin; u <= uMax; u++) {
            for (int v = vMin; v <= vMax; v++) {
                putRotated(chunk, cx, cz, cos, sin, u, v, floorY, floor);
                putRotated(chunk, cx, cz, cos, sin, u, v, ceilingY, roof);
                boolean sideWall = v == vMin || v == vMax;
                boolean endWall = u == uMin || u == uMax;
                for (int y = floorY + 1; y < ceilingY; y++) {
                    boolean doorway = doorwayToSpine && sideWall && v == innerSide
                            && Math.abs(u - midU) <= 1 && y <= floorY + 3;
                    if (doorway) {
                        putRotatedAir(chunk, cx, cz, cos, sin, u, v, y);
                    } else if (sideWall || endWall) {
                        putRotated(chunk, cx, cz, cos, sin, u, v, y, wall);
                    } else if (dry) {
                        putRotatedAir(chunk, cx, cz, cos, sin, u, v, y);
                    }
                }
            }
        }
    }


        ChunkPos pos = chunk.getPos();
        int minX = pos.getMinBlockX();
        int minZ = pos.getMinBlockZ();
        double angle = 0.48;
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        int baseY = CraterTerrain.SEA_LEVEL - 9;

        BlockState hull = Blocks.LIGHT_GRAY_CONCRETE.defaultBlockState();
        BlockState dark = Blocks.GRAY_CONCRETE.defaultBlockState();
        BlockState red = Blocks.RED_CONCRETE.defaultBlockState();
        BlockState glass = Blocks.LIGHT_BLUE_STAINED_GLASS.defaultBlockState();

        for (int x = minX; x < minX + 16; x++) {
            for (int z = minZ; z < minZ + 16; z++) {
                double dx = x - cx;
                double dz = z - cz;
                double along = dx * cos + dz * sin;
                double side = -dx * sin + dz * cos;
                if (Math.abs(along) > 82 || Math.abs(side) > 17) continue;

                double taper = Math.max(0.28, 1.0 - Math.abs(along) / 110.0);
                double halfWidth = 4.0 + 13.0 * taper;
                if (Math.abs(side) > halfWidth) continue;

                for (int dy = 0; dy <= 17; dy++) {
                    boolean outerShell = Math.abs(side) > halfWidth - 2
                            || dy == 0 || dy == 5 || dy == 10;
                    if (outerShell) {
                        BlockState part = (dy == 5 && Math.floorMod((int) along, 11) == 0)
                                ? glass : hull;
                        if (Math.abs(side) > halfWidth - 1 && dy % 6 == 0) part = dark;
                        if (Math.abs(side) > halfWidth - 1 && dy == 4) part = red;
                        putHard(chunk, x, baseY + dy, z, part);
                    }
                }

                // Raised bridge/control section toward the stern.
                if (along < -28 && along > -70 && Math.abs(side) < 7) {
                    for (int dy = 18; dy <= 27; dy++) {
                        if (Math.abs(side) == 6 || dy == 27) {
                            putHard(chunk, x, baseY + dy, z,
                                    dy % 3 == 0 ? glass : hull);
                        }
                    }
                }
            }
        }
    }

    private static int structureRadius(SiteKind kind) {
        return switch (kind) {
            case POD -> 10;
            case WRECK -> 20;
            case DEGASI -> 18;
            case ARCH -> 15;
            case FACILITY -> 32;
            case VENT -> 6;
            case MUSHROOM_TREE -> 12;
            case SEA_CROWN_PATCH -> 8;
        };
    }

    private static Site site(String id, int x, int z, SiteKind kind) {
        return new Site(id, x, z, kind, Integer.MIN_VALUE);
    }

    private static Site deepSite(String id, int x, int z, SiteKind kind, int baseY) {
        return new Site(id, x, z, kind, baseY);
    }

    private static BlockState[] states(net.minecraft.world.level.block.Block... blocks) {
        BlockState[] result = new BlockState[blocks.length];
        for (int i = 0; i < blocks.length; i++) result[i] = blocks[i].defaultBlockState();
        return result;
    }

    private static void putReplaceable(ChunkAccess chunk, int x, int y, int z, BlockState state) {
        if (!insideChunk(chunk, x, y, z)) return;
        BlockPos pos = new BlockPos(x, y, z);
        BlockState existing = chunk.getBlockState(pos);
        if (existing.isAir() || existing.is(Blocks.WATER) || existing.is(Blocks.SEAGRASS)
                || existing.is(Blocks.KELP) || existing.is(Blocks.TALL_SEAGRASS)) {
            chunk.setBlockState(pos, waterlogIfNeeded(state, existing), false);
        }
    }

    private static void putHard(ChunkAccess chunk, int x, int y, int z, BlockState state) {
        if (!insideChunk(chunk, x, y, z) || y <= CraterTerrain.MIN_Y) return;
        BlockPos pos = new BlockPos(x, y, z);
        BlockState existing = chunk.getBlockState(pos);
        if (!existing.is(Blocks.BEDROCK)) {
            chunk.setBlockState(pos, waterlogIfNeeded(state, existing), false);
        }
    }

    private static BlockState waterlogIfNeeded(BlockState state, BlockState existing) {
        if (state.hasProperty(BlockStateProperties.WATERLOGGED)) {
            boolean waterPresent = existing.is(Blocks.WATER)
                    || existing.getFluidState().getType() == Fluids.WATER;
            return state.setValue(BlockStateProperties.WATERLOGGED, waterPresent);
        }
        return state;
    }

    private static void putAir(ChunkAccess chunk, int x, int y, int z) {
        if (!insideChunk(chunk, x, y, z) || y <= CraterTerrain.MIN_Y) return;
        BlockPos pos = new BlockPos(x, y, z);
        if (!chunk.getBlockState(pos).is(Blocks.BEDROCK)) {
            chunk.setBlockState(pos, Blocks.AIR.defaultBlockState(), false);
        }
    }

    private static void putWater(ChunkAccess chunk, int x, int y, int z) {
        if (!insideChunk(chunk, x, y, z) || y <= CraterTerrain.MIN_Y) return;
        BlockPos pos = new BlockPos(x, y, z);
        if (!chunk.getBlockState(pos).is(Blocks.BEDROCK)) {
            chunk.setBlockState(pos, WATER, false);
        }
    }

    private static void putRotated(
            ChunkAccess chunk, int cx, int cz, double cos, double sin,
            int u, int v, int y, BlockState state
    ) {
        int x = cx + (int) Math.round(u * cos - v * sin);
        int z = cz + (int) Math.round(u * sin + v * cos);
        putHard(chunk, x, y, z, state);
    }

    private static void putRotatedAir(
            ChunkAccess chunk, int cx, int cz, double cos, double sin,
            int u, int v, int y
    ) {
        int x = cx + (int) Math.round(u * cos - v * sin);
        int z = cz + (int) Math.round(u * sin + v * cos);
        putAir(chunk, x, y, z);
    }

    private static boolean insideChunk(ChunkAccess chunk, int x, int y, int z) {
        ChunkPos pos = chunk.getPos();
        return x >= pos.getMinBlockX() && x <= pos.getMaxBlockX()
                && z >= pos.getMinBlockZ() && z <= pos.getMaxBlockZ()
                && y >= chunk.getMinBuildHeight() && y < chunk.getMaxBuildHeight();
    }

    private static long hash(int x, int z, long salt) {
        long value = (long) x * 0x9E3779B97F4A7C15L
                + (long) z * 0xC2B2AE3D27D4EB4FL + salt;
        value = (value ^ (value >>> 30)) * 0xBF58476D1CE4E5B9L;
        value = (value ^ (value >>> 27)) * 0x94D049BB133111EBL;
        return value ^ (value >>> 31);
    }
}
