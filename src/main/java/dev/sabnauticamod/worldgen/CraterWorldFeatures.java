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

    private static final BlockState[] SAFE_FLORA = states(
            Blocks.TUBE_CORAL, Blocks.BRAIN_CORAL, Blocks.FIRE_CORAL, Blocks.HORN_CORAL,
            Blocks.BUBBLE_CORAL, Blocks.SEA_PICKLE, Blocks.SEAGRASS, Blocks.KELP,
            ModBlocks.ACID_MUSHROOM.get(), ModBlocks.WRITHING_WEED.get(),
            ModBlocks.REDWORT.get(), ModBlocks.REGRESS_SHELL.get(), ModBlocks.ROUGE_CRADLE.get(),
            ModBlocks.SPECKLED_RATTLER.get(), ModBlocks.SPIKED_HORN_GRASS.get(),
            ModBlocks.SPOTTED_DOCKLEAF.get(), ModBlocks.VEINED_NETTLE.get(),
            ModBlocks.VIOLET_BEAU.get(), ModBlocks.ANCHOR_PODS.get(), ModBlocks.BRINE_LILY.get()
    );
    private static final BlockState[] KELP_FLORA = states(
            ModBlocks.CREEPVINE.get(), ModBlocks.CREEPVINE.get(), ModBlocks.EYE_STALK.get(),
            ModBlocks.BLUE_PALM.get(), ModBlocks.CRAB_CLAW_KELP.get(), ModBlocks.BLOOD_GRASS.get(),
            ModBlocks.SPOTTED_REEDS.get(), Blocks.KELP, Blocks.SEAGRASS
    );
    private static final BlockState[] GRASSY_FLORA = states(
            Blocks.SEAGRASS, Blocks.TUBE_CORAL, Blocks.BRAIN_CORAL, Blocks.DEAD_BRAIN_CORAL,
            ModBlocks.ACID_MUSHROOM.get(), ModBlocks.WRITHING_WEED.get(),
            ModBlocks.REDWORT.get(), ModBlocks.SPECKLED_RATTLER.get(),
            ModBlocks.SPOTTED_DOCKLEAF.get(), ModBlocks.VEINED_NETTLE.get(),
            ModBlocks.VIOLET_BEAU.get(), ModBlocks.TIGER_PLANT.get()
    );
    private static final BlockState[] MUSHROOM_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(), ModBlocks.PURPLE_PINECONE.get(),
            ModBlocks.WRITHING_WEED.get(), ModBlocks.PYGMY_FAN.get(),
            ModBlocks.BLUE_PALM.get(), ModBlocks.PINK_CAP.get(), ModBlocks.CAVE_BUSH.get(),
            ModBlocks.GRUE_CLUSTER.get(), ModBlocks.JORDIS_TUNG.get(),
            Blocks.BROWN_MUSHROOM, Blocks.RED_MUSHROOM, Blocks.BROWN_MUSHROOM_BLOCK
    );
    private static final BlockState[] REEF_FLORA = states(
            Blocks.BRAIN_CORAL, Blocks.BUBBLE_CORAL, Blocks.HORN_CORAL, Blocks.SEA_PICKLE,
            ModBlocks.GEL_SACK.get(), ModBlocks.MEMBRAIN_TREE.get(), ModBlocks.EYE_STALK.get(),
            ModBlocks.ANCHOR_PODS.get(), ModBlocks.CRAB_CLAW_KELP.get(),
            ModBlocks.REDWORT.get(), ModBlocks.REGRESS_SHELL.get(), ModBlocks.ROUGE_CRADLE.get()
    );
    private static final BlockState[] BLOOD_KELP_FLORA = states(
            Blocks.KELP, ModBlocks.BLOODVINE.get(), ModBlocks.BLOODROOT.get(),
            ModBlocks.DEEP_SHROOM.get(), ModBlocks.GHOST_WEED.get(), ModBlocks.GEL_SACK.get(),
            ModBlocks.BLOOD_GRASS.get(), ModBlocks.TREE_LEECH.get(), ModBlocks.VEINED_NETTLE.get()
    );
    private static final BlockState[] LOST_RIVER_FLORA = states(
            Blocks.MOSS_BLOCK, ModBlocks.GHOST_WEED.get(), ModBlocks.DEEP_SHROOM.get(),
            ModBlocks.MEMBRAIN_TREE.get(), ModBlocks.GEL_SACK.get(), ModBlocks.BRINE_LILY.get(),
            ModBlocks.CAVE_BUSH.get(), ModBlocks.SULFUR_PLANT.get(), ModBlocks.GIANT_COVE_TREE.get(),
            ModBlocks.TREE_LEECH.get(), ModBlocks.TREESPAWN.get()
    );
    private static final BlockState[] LAVA_FLORA = states(
            Blocks.MAGMA_BLOCK, Blocks.BLACKSTONE, Blocks.GLOWSTONE,
            ModBlocks.DEEP_SHROOM.get(), ModBlocks.BLOODROOT.get(), ModBlocks.BLOODVINE.get(),
            ModBlocks.SULFUR_PLANT.get(), ModBlocks.DROOPING_STINGERS.get(),
            ModBlocks.TREE_LEECH.get(), Blocks.CRIMSON_ROOTS, Blocks.OBSIDIAN
    );
    private static final BlockState[] BULB_FLORA = states(
            ModBlocks.BULB_BUSH.get(), ModBlocks.PYGMY_FAN.get(), ModBlocks.CAVE_BUSH.get(),
            ModBlocks.VIOLET_BEAU.get(), ModBlocks.SPECKLED_RATTLER.get(),
            Blocks.GLOWSTONE, Blocks.SEA_PICKLE, Blocks.KELP, Blocks.SHROOMLIGHT
    );
    private static final BlockState[] DUNES_FLORA = states(
            Blocks.SAND, Blocks.DEAD_BRAIN_CORAL, ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.SEA_CROWN.get(), ModBlocks.SPIKED_HORN_GRASS.get(),
            ModBlocks.REDWORT.get(), ModBlocks.SPOTTED_DOCKLEAF.get(), ModBlocks.REGRESS_SHELL.get()
    );
    private static final BlockState[] MOUNTAIN_FLORA = states(
            Blocks.STONE, Blocks.GRAVEL, ModBlocks.BLUE_PALM.get(), ModBlocks.PINK_CAP.get(),
            ModBlocks.FERN_PALM.get(), ModBlocks.FURLED_PAPYRUS.get(),
            ModBlocks.SPECKLED_RATTLER.get(), ModBlocks.VOXEL_SHRUB.get()
    );
    private static final BlockState[] UNDERWATER_ISLAND_FLORA = states(
            Blocks.KELP, Blocks.SEAGRASS, ModBlocks.CAVE_BUSH.get(),
            ModBlocks.GEL_SACK.get(), ModBlocks.ANCHOR_PODS.get(), Blocks.TUBE_CORAL
    );
    private static final BlockState[] SEA_TREADER_FLORA = states(
            Blocks.CLAY, Blocks.SEAGRASS, ModBlocks.DEEP_SHROOM.get(),
            ModBlocks.MEMBRAIN_TREE.get(), ModBlocks.GABES_FEATHER.get(),
            ModBlocks.SPIKED_HORN_GRASS.get(), ModBlocks.EYE_STALK.get(),
            ModBlocks.BRINE_LILY.get(), ModBlocks.SPOTTED_REEDS.get()
    );
    private static final BlockState[] CRAG_FLORA = states(
            Blocks.GRAVEL, Blocks.DEAD_BRAIN_CORAL, ModBlocks.PINK_CAP.get(),
            ModBlocks.EYE_STALK.get(), ModBlocks.CAVE_BUSH.get(),
            ModBlocks.REDWORT.get(), ModBlocks.VIOLET_BEAU.get(),
            ModBlocks.SPECKLED_RATTLER.get()
    );
    private static final BlockState[] DEEP_GRAND_REEF_FLORA = states(
            Blocks.MOSS_BLOCK, ModBlocks.GHOST_WEED.get(), ModBlocks.MEMBRAIN_TREE.get(),
            ModBlocks.BLOODROOT.get(), ModBlocks.GEL_SACK.get(), ModBlocks.ANCHOR_PODS.get(),
            ModBlocks.CRAB_CLAW_KELP.get(), ModBlocks.BRINE_LILY.get(),
            Blocks.BROWN_MUSHROOM, Blocks.MUSHROOM_STEM
    );
    private static final BlockState[] NORTHERN_BLOOD_KELP_FLORA = states(
            ModBlocks.BLOODVINE.get(), ModBlocks.DEEP_SHROOM.get(), ModBlocks.GEL_SACK.get(),
            ModBlocks.BLOODROOT.get(), ModBlocks.BLOOD_GRASS.get(), ModBlocks.TREE_LEECH.get(),
            Blocks.KELP, Blocks.SHROOMLIGHT
    );
    private static final BlockState[] BLOOD_KELP_TRENCH_FLORA = states(
            ModBlocks.BLOODVINE.get(), ModBlocks.DEEP_SHROOM.get(), ModBlocks.BLOODROOT.get(),
            ModBlocks.GHOST_WEED.get(), ModBlocks.GEL_SACK.get(), ModBlocks.TREE_LEECH.get(),
            ModBlocks.SULFUR_PLANT.get(), Blocks.MOSS_BLOCK, Blocks.CLAY
    );
    private static final BlockState[] DEEP_SPARSE_REEF_FLORA = states(
            ModBlocks.EYE_STALK.get(), ModBlocks.GEL_SACK.get(), ModBlocks.BLOODROOT.get(),
            ModBlocks.DEEP_SHROOM.get(), ModBlocks.ANCHOR_PODS.get(),
            ModBlocks.MEMBRAIN_TREE.get(), ModBlocks.BRINE_LILY.get(),
            Blocks.GRAVEL, Blocks.CLAY, Blocks.DEAD_BRAIN_CORAL
    );
    private static final BlockState[] CRASH_ZONE_MESAS_FLORA = states(
            Blocks.SEAGRASS, Blocks.BRAIN_CORAL, Blocks.TUBE_CORAL, Blocks.HORN_CORAL,
            ModBlocks.EYE_STALK.get(), ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.TIGER_PLANT.get(), ModBlocks.SPECKLED_RATTLER.get(), Blocks.SAND
    );
    private static final BlockState[] ISLAND_FLORA = states(
            ModBlocks.BULBO_TREE.get(), ModBlocks.CHINESE_POTATO_PLANT.get(),
            ModBlocks.FERN_PALM.get(), ModBlocks.FURLED_PAPYRUS.get(),
            ModBlocks.GABES_FEATHER.get(), ModBlocks.GRUB_BASKET.get(),
            ModBlocks.JAFFA_CUP.get(), ModBlocks.LANTERN_TREE.get(),
            ModBlocks.MARBLEMELON_PLANT.get(), ModBlocks.MING_PLANT.get(),
            ModBlocks.PINK_CAP.get(), ModBlocks.VOXEL_SHRUB.get(),
            ModBlocks.BLUE_PALM.get(), ModBlocks.TREESPAWN.get()
    );
    private static final BlockState[] JELLYSHROOM_CAVE_FLORA = states(
            ModBlocks.JELLYSHROOM.get(), ModBlocks.CAVE_BUSH.get(),
            ModBlocks.SULFUR_PLANT.get(), ModBlocks.DROOPING_STINGERS.get(),
            ModBlocks.ACID_MUSHROOM.get(), ModBlocks.BLUE_PALM.get()
    );
    private static final BlockState[] KELP_CAVE_FLORA = states(
            ModBlocks.EYE_STALK.get(), ModBlocks.CAVE_BUSH.get(),
            ModBlocks.BLUE_PALM.get(), ModBlocks.SULFUR_PLANT.get(),
            ModBlocks.TREE_LEECH.get(), ModBlocks.CRAB_CLAW_KELP.get()
    );
    private static final BlockState[] MUSHROOM_CAVE_FLORA = states(
            ModBlocks.CAVE_BUSH.get(), ModBlocks.PYGMY_FAN.get(),
            ModBlocks.BLUE_PALM.get(), ModBlocks.GRUE_CLUSTER.get(),
            ModBlocks.PURPLE_PINECONE.get(), ModBlocks.JORDIS_TUNG.get()
    );
    private static final BlockState[] SAFE_CAVE_FLORA = states(
            ModBlocks.CAVE_BUSH.get(), ModBlocks.SULFUR_PLANT.get(),
            ModBlocks.BLUE_PALM.get(), ModBlocks.ACID_MUSHROOM.get(),
            ModBlocks.WRITHING_WEED.get()
    );
    private static final BlockState[] GRASSY_CAVE_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(), ModBlocks.WRITHING_WEED.get(),
            ModBlocks.EYE_STALK.get(), ModBlocks.CAVE_BUSH.get(),
            ModBlocks.SULFUR_PLANT.get(), ModBlocks.TIGER_PLANT.get()
    );
    private static final BlockState[] SEA_TREADER_CAVE_FLORA = states(
            ModBlocks.DEEP_SHROOM.get(), ModBlocks.MEMBRAIN_TREE.get(),
            ModBlocks.GABES_FEATHER.get(), ModBlocks.BRINE_LILY.get(),
            ModBlocks.CAVE_BUSH.get(), ModBlocks.SPOTTED_REEDS.get()
    );
    private static final BlockState[] UNDERWATER_ISLAND_CAVE_FLORA = states(
            ModBlocks.CAVE_BUSH.get(), ModBlocks.GEL_SACK.get(),
            ModBlocks.EYE_STALK.get(), ModBlocks.ANCHOR_PODS.get(),
            ModBlocks.REDWORT.get()
    );
    private static final BlockState[] MOUNTAIN_CAVE_FLORA = states(
            ModBlocks.BLUE_PALM.get(), ModBlocks.PINK_CAP.get(),
            ModBlocks.CAVE_BUSH.get(), ModBlocks.SULFUR_PLANT.get(),
            ModBlocks.VOXEL_SHRUB.get()
    );
    private static final BlockState[] BULB_CAVE_FLORA = states(
            ModBlocks.BULB_BUSH.get(), ModBlocks.CAVE_BUSH.get(),
            ModBlocks.PYGMY_FAN.get(), ModBlocks.DROOPING_STINGERS.get(),
            ModBlocks.SPECKLED_RATTLER.get()
    );
    private static final BlockState[] GRAND_REEF_CAVE_FLORA = states(
            ModBlocks.MEMBRAIN_TREE.get(), ModBlocks.ANCHOR_PODS.get(),
            ModBlocks.GEL_SACK.get(), ModBlocks.BRINE_LILY.get(),
            ModBlocks.CRAB_CLAW_KELP.get(), ModBlocks.GHOST_WEED.get()
    );
    private static final BlockState[] DUNES_CAVE_FLORA = states(
            ModBlocks.ACID_MUSHROOM.get(), ModBlocks.SEA_CROWN.get(),
            ModBlocks.SPECKLED_RATTLER.get(), ModBlocks.CAVE_BUSH.get(),
            ModBlocks.SPIKED_HORN_GRASS.get()
    );
    private static final BlockState[] BLOOD_KELP_CAVE_FLORA = states(
            ModBlocks.BLOODROOT.get(), ModBlocks.BLOODVINE.get(),
            ModBlocks.DEEP_SHROOM.get(), ModBlocks.GHOST_WEED.get(),
            ModBlocks.TREE_LEECH.get(), ModBlocks.SULFUR_PLANT.get()
    );

    private static final BlockState[] CRATER_EDGE_FLORA = states(
            ModBlocks.REGRESS_SHELL.get(), ModBlocks.ROUGE_CRADLE.get(),
            ModBlocks.SPECKLED_RATTLER.get(), ModBlocks.SPOTTED_DOCKLEAF.get(),
            ModBlocks.VEINED_NETTLE.get(), ModBlocks.VIOLET_BEAU.get(),
            ModBlocks.ANCHOR_PODS.get(), ModBlocks.CRAB_CLAW_KELP.get()
    );

    private enum SiteKind { POD, WRECK, DEGASI, ARCH, FACILITY, VENT, MUSHROOM_TREE, SEA_CROWN_PATCH }
    private record Site(String id, int x, int z, SiteKind kind) {}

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
            site("lifepod_5", 0, 0, SiteKind.POD),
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
            site("degasi_floating_main", -760, -1115, SiteKind.DEGASI),
            site("degasi_floating_observatory_a", -800, -1055, SiteKind.DEGASI),
            site("degasi_floating_observatory_b", -705, -1165, SiteKind.DEGASI),
            site("degasi_jellyshroom", 113, -360, SiteKind.DEGASI),
            site("degasi_deep_grand_reef", -680, -941, SiteKind.DEGASI),

            // Alien facilities, arches, caches and thermal vents.
            site("quarantine_enforcement_platform", 375, 1106, SiteKind.FACILITY),
            site("mountain_island_principal_arch", 340, 903, SiteKind.ARCH),
            site("floating_island_arch_cache", -662, -1050, SiteKind.ARCH),
            site("underwater_islands_vent", -465, 870, SiteKind.VENT),
            site("qep_underwater_section", 430, 1190, SiteKind.FACILITY),
            site("qep_auxiliary_arch", 384, 1137, SiteKind.ARCH),
            site("mountains_arch_platform", 463, 1353, SiteKind.ARCH),
            site("northeastern_mushroom_vent", 650, 480, SiteKind.VENT),
            site("northwestern_mushroom_arch", -750, 435, SiteKind.ARCH),
            site("northwestern_mushroom_arch_cache", -738, 456, SiteKind.ARCH),
            site("dunes_vent", -1160, -140, SiteKind.VENT),
            site("mountains_vent", 750, 1020, SiteKind.VENT),
            site("deep_sparse_sanctuary", -929, -760, SiteKind.ARCH),
            site("crag_field_arch_cache", -81, -1360, SiteKind.ARCH),
            site("bulb_zone_arch_cache", 1383, 757, SiteKind.ARCH),
            site("crag_field_auxiliary_arch", -52, -1401, SiteKind.ARCH),
            site("deep_sparse_vent", -725, -725, SiteKind.VENT),
            site("bulb_zone_auxiliary_arch", 1356, 693, SiteKind.ARCH),
            site("grand_reef_vent", -940, -1220, SiteKind.VENT),
            site("dunes_sanctuary_cache", -1187, 1130, SiteKind.ARCH),
            site("northern_blood_kelp_cache", -554, 1518, SiteKind.ARCH),
            site("ghost_forest_arch_cache", -931, 991, SiteKind.ARCH),
            site("ghost_forest_auxiliary_arch", -886, 1040, SiteKind.ARCH),
            site("lost_river_laboratory_cache", -1111, -655, SiteKind.FACILITY),
            site("disease_research_facility", -380, 410, SiteKind.FACILITY),
            site("alien_thermal_plant", -75, 5, SiteKind.FACILITY),
            site("thermal_plant_principal_arch", -35, 112, SiteKind.ARCH),
            site("pcf_ghost_forest_arch", 189, -405, SiteKind.ARCH),
            site("pcf_bulb_zone_arch", 327, -279, SiteKind.ARCH),
            site("pcf_mushroom_arch", 357, -313, SiteKind.ARCH),
            site("pcf_crag_field_arch", 169, -367, SiteKind.ARCH),
            site("pcf_moonpool_arch", 336, -478, SiteKind.ARCH),
            site("primary_containment_facility", 200, -222, SiteKind.FACILITY),
            site("pcf_aquarium_arch", 421, -628, SiteKind.ARCH),
            site("pcf_mountains_arch", 273, -360, SiteKind.ARCH),
            site("sea_crown_pcf_aquarium", 433, -623, SiteKind.SEA_CROWN_PATCH),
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

            int baseY = CraterTerrain.floorHeight(site.x(), site.z()) + 1;
            switch (site.kind()) {
                case POD -> buildLifepod(chunk, site, baseY);
                case WRECK -> buildWreck(chunk, site, baseY);
                case DEGASI -> buildDegasiBase(chunk, site, baseY);
                case ARCH -> buildAlienArch(chunk, site, baseY);
                case FACILITY -> buildAlienFacility(chunk, site, baseY);
                case VENT -> buildThermalVent(chunk, site, baseY);
                case MUSHROOM_TREE -> buildMushroomTree(chunk, site.x(), baseY, site.z(), 38);
                case SEA_CROWN_PATCH -> buildSeaCrownPatch(chunk, site.x(), site.z());
            }
        }

        // Aurora is large enough to cross many chunks; each chunk writes only
        // the part of the same deterministic hull that belongs to it.
        buildAurora(chunk, 1_038, -163);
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
                BlockState substrate = substrateFor(region);
                putHard(chunk, x, floorY, z, substrate);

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
        // Decorate a sparse sample of cave-floor cells. The test against the
        // cell below prevents decoration from floating in the cave water.
        if (CraterCaveGeometry.contains(x, y - 1, z)) {
            return;
        }
        if (Math.floorMod(hash(x, z, y * 31L + 0xCA7EL), 113) != 0) {
            return;
        }

        CraterBiomeLayout.Region region = CraterBiomeLayout.at(x, y, z);
        BlockState[] palette = floraFor(region);
        if (palette.length == 0) return;
        int choice = (int) Math.floorMod(hash(x, z, y * 31L + 0xC4AEL), palette.length);
        BlockState caveFlora = palette[choice];
        putReplaceable(chunk, x, y, z, caveFlora);
    }

    private static BlockState substrateFor(CraterBiomeLayout.Region region) {
        return switch (region) {
            case GRASSY_PLATEAUS, DUNES, CRASH_ZONE -> SAND;
            case SPARSE_REEF -> GRAVEL;
            case GRAND_REEF, NORTHERN_BLOOD_KELP, BLOOD_KELP_TRENCH, BLOOD_KELP_CAVES -> CLAY;
            case LOST_RIVER -> MOSS;
            case INACTIVE_LAVA_ZONE, LAVA_LAKES -> Blocks.BLACKSTONE.defaultBlockState();
            case BULB_ZONE, NORTHEASTERN_MUSHROOM_FOREST -> Blocks.PODZOL.defaultBlockState();
            case MOUNTAINS, MOUNTAIN_ISLAND, CRATER_EDGE -> Blocks.STONE.defaultBlockState();
            case UNDERWATER_ISLANDS, FLOATING_ISLAND -> GRAVEL;
            case SEA_TREADERS_PATH -> CLAY;
            case CRAG_FIELD -> GRAVEL;
            case DEEP_GRAND_REEF -> MOSS;
            default -> SAND;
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
            case CRASH_ZONE_MESAS -> 16;
            case FLOATING_ISLAND -> 35;
            case MOUNTAIN_ISLAND -> 25;
            case CRATER_EDGE -> 4;
            case LAVA_LAKES -> 9;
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
            case MUSHROOM_FOREST, NORTHEASTERN_MUSHROOM_FOREST -> MUSHROOM_FLORA;
            case SPARSE_REEF, GRAND_REEF -> REEF_FLORA;
            case DUNES -> DUNES_FLORA;
            case CRASH_ZONE, CRASH_ZONE_MESAS -> CRASH_ZONE_MESAS_FLORA;
            case JELLYSHROOM_CAVES -> JELLYSHROOM_CAVE_FLORA;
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
            case LOST_RIVER -> LOST_RIVER_FLORA;
            case INACTIVE_LAVA_ZONE, LAVA_LAKES -> LAVA_FLORA;
            case BULB_ZONE -> BULB_FLORA;
            case MOUNTAINS -> MOUNTAIN_FLORA;
            case UNDERWATER_ISLANDS -> UNDERWATER_ISLAND_FLORA;
            case SEA_TREADERS_PATH -> SEA_TREADER_FLORA;
            case CRAG_FIELD -> CRAG_FLORA;
            case DEEP_GRAND_REEF -> DEEP_GRAND_REEF_FLORA;
            case NORTHERN_BLOOD_KELP -> NORTHERN_BLOOD_KELP_FLORA;
            case BLOOD_KELP_TRENCH -> BLOOD_KELP_TRENCH_FLORA;
            case DEEP_SPARSE_REEF -> DEEP_SPARSE_REEF_FLORA;
            case FLOATING_ISLAND, MOUNTAIN_ISLAND -> ISLAND_FLORA;
            case CRATER_EDGE -> CRATER_EDGE_FLORA;
        };
    }

    private static void buildSeaCrownPatch(ChunkAccess chunk, int cx, int cz) {
        int[][] offsets = {{0, 0}, {2, 1}, {-2, 2}, {1, -3}, {-3, -1}, {3, -2}};
        BlockState crown = ModBlocks.SEA_CROWN.get().defaultBlockState();
        for (int[] offset : offsets) {
            int x = cx + offset[0];
            int z = cz + offset[1];
            int y = CraterTerrain.floorHeight(x, z) + 1;
            // Landmark flora must replace any random biome palette plant at this site.
            putHard(chunk, x, y, z, crown);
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
            case POD -> 8;
            case WRECK -> 12;
            case DEGASI -> 8;
            case ARCH -> 10;
            case FACILITY -> 15;
            case VENT -> 6;
            case MUSHROOM_TREE -> 12;
            case SEA_CROWN_PATCH -> 8;
        };
    }

    private static Site site(String id, int x, int z, SiteKind kind) {
        return new Site(id, x, z, kind);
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
