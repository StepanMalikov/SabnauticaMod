package dev.sabnauticamod;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import dev.sabnauticamod.registry.ModBlocks;
import dev.sabnauticamod.registry.ModEntities;
import dev.sabnauticamod.fauna.FaunaSpecies;
import dev.sabnauticamod.fauna.AquaticFaunaEntity;
import dev.sabnauticamod.registry.ModItems;
import dev.sabnauticamod.scan.ScanLedger;
import dev.sabnauticamod.worldgen.CraterBiomeSource;
import dev.sabnauticamod.worldgen.CraterChunkGenerator;
import dev.sabnauticamod.worldgen.CraterTerrain;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Main entry point for the Subnautica Mod.
 */
@Mod(SubnauticaMod.MOD_ID)
public final class SubnauticaMod {
    public static final String MOD_ID = "sabnauticamod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final ResourceKey<Level> SUBNAUTICA_LEVEL = ResourceKey.create(
            Registries.DIMENSION,
            ResourceLocation.fromNamespaceAndPath(MOD_ID, "4546b")
    );

    public static final DeferredRegister<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATORS =
            DeferredRegister.create(BuiltInRegistries.CHUNK_GENERATOR, MOD_ID);
    public static final DeferredRegister<MapCodec<? extends BiomeSource>> BIOME_SOURCES =
            DeferredRegister.create(BuiltInRegistries.BIOME_SOURCE, MOD_ID);

    static {
        CHUNK_GENERATORS.register("crater", () -> CraterChunkGenerator.CODEC);
        BIOME_SOURCES.register("crater", () -> CraterBiomeSource.CODEC);
    }

    public SubnauticaMod(IEventBus modEventBus) {
        CHUNK_GENERATORS.register(modEventBus);
        BIOME_SOURCES.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModEntities.register(modEventBus);
        ModItems.register(modEventBus);
        NeoForge.EVENT_BUS.register(this);
        LOGGER.info("Subnautica Mod loaded: 4546B crater, regional biomes, cave network and scanner registered.");
    }

    /**
     * Optional headless integration check used by CI. It verifies the
     * dimension, generated center column, biome selections, cave blocks and
     * the persistent scan-ledger format on a real NeoForge dedicated server.
     */
    @SubscribeEvent
    public void onServerStarted(ServerStartedEvent event) {
        if (!Boolean.getBoolean("sabnauticamod.smokeTest")) {
            return;
        }

        MinecraftServer server = event.getServer();
        String result;

        try {
            assertFloraRegistrations();
            assertKelpPartRegistrations();
            assertFaunaRegistrations();
            assertSeamothRegistrations();
            assertBiomeSubstrateRegistrations();

            ServerLevel subnautica = server.getLevel(SUBNAUTICA_LEVEL);
            if (subnautica == null) {
                throw new IllegalStateException("Dimension sabnauticamod:4546b was not registered by the server.");
            }

            int floorY = CraterTerrain.floorHeight(0, 0);
            BlockPos floorPos = new BlockPos(0, floorY, 0);
            subnautica.getChunkAt(floorPos);

            if (!subnautica.getBlockState(floorPos).is(ModBlocks.SAFE_SHALLOWS_FLOOR.get())) {
                throw new IllegalStateException("Expected the Safe Shallows substrate at crater center floor Y=" + floorY
                        + ", found " + subnautica.getBlockState(floorPos));
            }

            BlockPos waterPos = new BlockPos(25, CraterTerrain.floorHeight(25, 0) + 4, 0);
            if (!subnautica.getBlockState(waterPos).is(Blocks.WATER)) {
                throw new IllegalStateException("Expected water at Y=40 in the central basin away from Lifepod 5, found "
                        + subnautica.getBlockState(waterPos));
            }

            assertFaunaFactoriesAndSpawn(subnautica);

            BlockPos airPos = new BlockPos(0, 70, 0);
            if (!subnautica.getBlockState(airPos).isAir()) {
                throw new IllegalStateException("Expected air above sea level at Y=70, found "
                        + subnautica.getBlockState(airPos));
            }

            assertBiome(subnautica, new BlockPos(0, 40, 0), "safe_shallows");
            assertSafeShallowsStartGeneration(subnautica);
            assertBiome(subnautica, new BlockPos(-300, 40, 250), "kelp_forest");
            assertKelpForestGeneration(subnautica);
            assertBiome(subnautica, new BlockPos(350, 40, 80), "grassy_plateaus");
            assertBiome(subnautica, new BlockPos(-870, 40, 580), "mushroom_forest");
            assertBiome(subnautica, new BlockPos(650, 40, 480), "northeastern_mushroom_forest");
            assertBiome(subnautica, new BlockPos(-730, 40, -770), "sparse_reef");
            // Sample well inside the Grand Reef, away from the Floating Island biome edge.
            assertBiome(subnautica, new BlockPos(-800, 40, -1350), "grand_reef");
            assertBiome(subnautica, new BlockPos(-1400, 40, 100), "dunes");
            assertBiome(subnautica, new BlockPos(1100, 40, 80), "crash_zone");
            assertBiome(subnautica, new BlockPos(110, -135, -370), "jellyshroom_caves");
            assertBiome(subnautica, new BlockPos(-1112, -155, -696), "lost_river");
            assertBiome(subnautica, new BlockPos(-50, -165, 110), "inactive_lava_zone");
            assertBiome(subnautica, new BlockPos(1180, 40, 760), "bulb_zone");
            assertBiome(subnautica, new BlockPos(1050, 40, 1330), "mountains");
            assertBiome(subnautica, new BlockPos(-100, 40, 850), "underwater_islands");
            assertBiome(subnautica, new BlockPos(-1400, 40, -780), "sea_treaders_path");
            assertBiome(subnautica, new BlockPos(-50, 40, -1300), "crag_field");
            assertBiome(subnautica, new BlockPos(-680, -120, -950), "deep_grand_reef");
            assertBiome(subnautica, new BlockPos(-570, 40, 1390), "northern_blood_kelp");
            assertBiome(subnautica, new BlockPos(-1050, 40, -470), "blood_kelp_trench");
            assertBiome(subnautica, new BlockPos(-900, -100, -760), "deep_sparse_reef");
            assertBiome(subnautica, new BlockPos(650, 40, -1000), "crash_zone_mesas");
            assertBiome(subnautica, new BlockPos(-732, 70, -1096), "floating_island");
            assertBiome(subnautica, new BlockPos(359, 70, 1037), "mountain_island");
            assertBiome(subnautica, new BlockPos(2400, 40, 0), "crater_edge");
            assertBiome(subnautica, new BlockPos(-300, -92, 250), "kelp_forest_caves");
            assertBiome(subnautica, new BlockPos(-870, -112, 580), "mushroom_forest_caves");
            assertBiome(subnautica, new BlockPos(-50, -58, 10), "safe_shallows_caves");
            assertBiome(subnautica, new BlockPos(330, -108, 40), "grassy_plateaus_caves");
            assertBiome(subnautica, new BlockPos(-1550, -145, -780), "sea_treaders_tunnel_caves");
            assertBiome(subnautica, new BlockPos(-120, -125, 850), "underwater_islands_caves");
            assertBiome(subnautica, new BlockPos(1050, -126, 1240), "mountains_caves");
            assertBiome(subnautica, new BlockPos(1150, -130, 750), "bulb_zone_caves");
            assertBiome(subnautica, new BlockPos(-800, -132, -1250), "grand_reef_caves");
            assertBiome(subnautica, new BlockPos(-1400, -126, 100), "dunes_caves");
            assertBiome(subnautica, new BlockPos(-1050, -135, -470), "blood_kelp_caves");
            assertBiome(subnautica, new BlockPos(190, -185, -386), "jellyshroom_caves");

            BlockPos jellyshroom = new BlockPos(110, -132, -370);
            BlockPos jellyshroomPassage = new BlockPos(185, -136, -415);
            BlockPos jellyshroomShaft = new BlockPos(110, -50, -370);
            // Sample the chamber wall away from the Lost River laboratory landmark.
            BlockPos lostRiver = new BlockPos(-1_200, -150, -655);
            BlockPos lostRiverPassage = new BlockPos(-775, -152, -350);
            BlockPos lostRiverShaft = new BlockPos(-1_200, -105, -655);
            BlockPos lavaZone = new BlockPos(-220, -162, 40);
            BlockPos lavaPassage = new BlockPos(35, -168, 45);
            BlockPos lavaShaft = new BlockPos(-75, -85, 5);
            // The structure core is intentionally solid; sample water in the
            // surrounding aquarium volume rather than inside its central column.
            BlockPos primaryContainmentCore = new BlockPos(200, -183, -222);
            BlockPos primaryContainmentAquarium = new BlockPos(225, -183, -222);
            BlockPos primaryContainmentPassage = new BlockPos(180, -184, -190);

            assertCaveWater(subnautica, jellyshroom, "Jellyshroom Caves chamber");
            assertCaveWater(subnautica, jellyshroomPassage, "Jellyshroom connecting passage");
            assertCaveWater(subnautica, jellyshroomShaft, "Jellyshroom access shaft");
            assertCaveWater(subnautica, lostRiver, "Lost River chamber");
            assertCaveWater(subnautica, lostRiverPassage, "Lost River connecting passage");
            assertCaveWater(subnautica, lostRiverShaft, "Lost River access shaft");
            assertCaveWater(subnautica, lavaZone, "Lava Zone chamber");
            assertCaveWater(subnautica, lavaPassage, "Lava Zone connecting passage");
            assertCaveWater(subnautica, lavaShaft, "Lava Zone access shaft");
            assertGeneratedBlock(subnautica, primaryContainmentCore,
                    Blocks.DARK_PRISMARINE, "Primary Containment Facility central structure");
            assertCaveWater(subnautica, primaryContainmentAquarium, "Primary Containment Facility aquarium water");
            assertCaveWater(subnautica, primaryContainmentPassage, "Primary Containment Facility passage");

            assertBiome(subnautica, jellyshroom, "jellyshroom_caves");
            assertBiome(subnautica, lostRiver, "lost_river");
            assertBiome(subnautica, lavaZone, "inactive_lava_zone");
            assertBiome(subnautica, primaryContainmentAquarium, "lava_lakes");
            assertBiome(subnautica, new BlockPos(-625, -150, 285), "lost_river");
            assertBiome(subnautica, new BlockPos(-920, -150, 425), "lost_river");
            assertBiome(subnautica, new BlockPos(-705, -152, -260), "lost_river");
            assertBiome(subnautica, new BlockPos(-1_070, -150, -568), "lost_river");
            assertBiome(subnautica, new BlockPos(-931, -148, 991), "lost_river");
            assertBiome(subnautica, new BlockPos(712, -145, 965), "lost_river");
            assertBiome(subnautica, new BlockPos(1_166, -142, 889), "lost_river");
            assertBiome(subnautica, new BlockPos(270, -143, 688), "lost_river");
            assertBiome(subnautica, new BlockPos(-705, -140, 1_090), "lost_river");
            assertBiome(subnautica, new BlockPos(-1_220, -145, -325), "lost_river");
            assertBiome(subnautica, new BlockPos(-1_137, -145, -446), "lost_river");
            assertBiome(subnautica, new BlockPos(-725, -118, 0), "jellyshroom_caves");
            assertBiome(subnautica, new BlockPos(-495, -123, 15), "jellyshroom_caves");
            assertBiome(subnautica, new BlockPos(-360, -130, -225), "jellyshroom_caves");
            assertBiome(subnautica, new BlockPos(-1_260, -145, -680), "sea_treaders_tunnel_caves");
            assertBiome(subnautica, new BlockPos(-1_200, -145, -830), "sea_treaders_tunnel_caves");

            int lifepodBase = CraterTerrain.SEA_LEVEL - 2;
            assertGeneratedBlock(subnautica, new BlockPos(0, lifepodBase + 7, 0),
                    Blocks.LANTERN, "Lifepod 5 beacon");
            int wreckBase = CraterTerrain.floorHeight(366, -203) + 1;
            assertGeneratedBlock(subnautica, new BlockPos(366, wreckBase, -203),
                    Blocks.IRON_BLOCK, "Safe Shallows wreck hull");
            int archBase = CraterTerrain.floorHeight(340, 903) + 1;
            assertGeneratedBlock(subnautica, new BlockPos(340, archBase + 12, 903),
                    Blocks.SEA_LANTERN, "Mountain Island alien arch");
            int floatingArchBase = CraterTerrain.floorHeight(-662, -1050) + 1;
            assertGeneratedBlock(subnautica, new BlockPos(-662, floatingArchBase + 12, -1050),
                    Blocks.SEA_LANTERN, "Floating Island alien arch cache");
            int mushroomArchBase = CraterTerrain.floorHeight(-803, 409) + 1;
            assertGeneratedBlock(subnautica, new BlockPos(-803, mushroomArchBase + 12, 409),
                    Blocks.SEA_LANTERN, "Northwestern Mushroom Forest alien arch");
            int mushroomCacheBase = CraterTerrain.floorHeight(-750, 435) + 1;
            assertGeneratedBlock(subnautica, new BlockPos(-750, mushroomCacheBase + 12, 435),
                    Blocks.SEA_LANTERN, "Northwestern Mushroom Forest arch cache");
            int cragArchBase = CraterTerrain.floorHeight(-81, -1360) + 1;
            assertGeneratedBlock(subnautica, new BlockPos(-81, cragArchBase + 12, -1360),
                    Blocks.SEA_LANTERN, "Crag Field arch cache");
            int bulbArchBase = CraterTerrain.floorHeight(1383, 757) + 1;
            assertGeneratedBlock(subnautica, new BlockPos(1383, bulbArchBase + 12, 757),
                    Blocks.SEA_LANTERN, "Bulb Zone arch cache");
            assertGeneratedBlock(subnautica, new BlockPos(-1187, -120, 1130),
                    Blocks.SEA_LANTERN, "Dunes sanctuary cache");
            assertGeneratedBlock(subnautica, new BlockPos(-35, -148, 112),
                    Blocks.SEA_LANTERN, "Thermal Plant principal arch");
            int qepBase = CraterTerrain.floorHeight(375, 1106) + 1;
            assertGeneratedBlock(subnautica, new BlockPos(375, qepBase + 17, 1106),
                    Blocks.DARK_PRISMARINE, "Quarantine Enforcement Platform tower");
            assertGeneratedBlock(subnautica, new BlockPos(440, -27, 1190),
                    Blocks.DARK_PRISMARINE, "Quarantine Enforcement Platform underwater section");
            BlockPos qepWater = new BlockPos(450, -32, 1190);
            if (!subnautica.getBlockState(qepWater).is(Blocks.WATER)) {
                throw new IllegalStateException("Quarantine Enforcement Platform underwater section must be surrounded by water at " + qepWater);
            }
            int mushroomBase = CraterTerrain.floorHeight(-870, 580) + 1;
            assertGeneratedBlock(subnautica, new BlockPos(-870, mushroomBase + 39, 580),
                    Blocks.BROWN_MUSHROOM_BLOCK, "Northwestern Giant Tree Mushroom cap");
            int seaCrownBase = -183;
            BlockPos seaCrownPos = new BlockPos(250, seaCrownBase, -222);
            assertGeneratedBlock(subnautica, seaCrownPos,
                    ModBlocks.SEA_CROWN.get(), "Primary Containment Facility Sea Crown patch");
            if (!subnautica.getBlockState(seaCrownPos).getFluidState().is(Fluids.WATER)) {
                throw new IllegalStateException("Sea Crown patch must remain waterlogged at " + seaCrownPos);
            }
            int dockleafX = 246;
            int dockleafZ = -220;
            int dockleafY = seaCrownBase;
            BlockPos dockleafPos = new BlockPos(dockleafX, dockleafY, dockleafZ);
            assertGeneratedBlock(subnautica, dockleafPos,
                    ModBlocks.SPOTTED_DOCKLEAF.get(), "Primary Containment Facility Spotted Dockleaf patch");
            if (!subnautica.getBlockState(dockleafPos).getFluidState().is(Fluids.WATER)) {
                throw new IllegalStateException("Spotted Dockleaf patch must remain waterlogged at " + dockleafPos);
            }
            int auroraBase = CraterTerrain.SEA_LEVEL - 9;
            // Sample the outer starboard hull, not the corridor floor beneath the ship centre.
            assertGeneratedBlock(subnautica, new BlockPos(1_040, auroraBase, -144),
                    Blocks.LIGHT_GRAY_CONCRETE, "Aurora outer hull panel");

            // Check the interior medium of major structures, not only their outer shells.
            assertInteriorAir(subnautica, new BlockPos(0, lifepodBase + 2, 0), "Lifepod 5 cabin");
            // Sample the free volume above the habitat's interior support walkway.
            assertInteriorAir(subnautica,
                    new BlockPos(-800, CraterTerrain.floorHeight(-800, -1055) + 4, -1055),
                    "Floating Island Degasi main habitat");
            assertInteriorAir(subnautica, new BlockPos(367, qepBase + 4, 1106),
                    "Quarantine Platform upper foyer");
            assertInteriorAir(subnautica, new BlockPos(425, -25, 1190),
                    "Quarantine Platform underwater airlock");
            assertInteriorWater(subnautica, new BlockPos(-252, -137, 316),
                    "Disease Research Facility flooded laboratory");
            assertInteriorAir(subnautica, new BlockPos(-70, -160, 5),
                    "Alien Thermal Plant generator hall");
            assertInteriorAir(subnautica, new BlockPos(208, -182, -222),
                    "Primary Containment Facility Antechamber");
            assertInteriorWater(subnautica, new BlockPos(216, -181, -207),
                    "Primary Containment Facility aquarium");
            assertInteriorAir(subnautica, new BlockPos(1_040, auroraBase + 2, -160),
                    "Aurora central hallway");
            assertInteriorWater(subnautica, new BlockPos(1_100, auroraBase + 7, -129),
                    "Aurora drive compartment");

            verifyScanLedger();

            result = "PASS: dimension and crater column loaded; all 37 biome selections and 37 custom substrate blocks; "
                    + "water checks in 4 cave chambers, 4 connecting passages and 3 access shafts; "
                    + "50 custom flora blocks and items; shallow Safe Shallows Lifepod 5 basin and coral reef checks; "
                    + "dense Kelp Forest Creepvine stalk/frond/glowing seed-cluster checks; "
                    + "53 fauna entity types and attributes; Lifepod 5, wreck, alien arch, QEP tower, Giant Tree Mushroom, Sea Crown and Spotted Dockleaf PCF flora checks, and Aurora block checks; "
                    + "persistent scanner-ledger checks passed.";
            LOGGER.info("{}", result);
        } catch (Exception exception) {
            result = "FAIL: " + exception.getClass().getSimpleName() + ": " + exception.getMessage();
            LOGGER.error("4546B dedicated-server smoke test failed.", exception);
        }

        writeSmokeResult(result);
        server.halt(false);
    }


    private static void assertFaunaFactoriesAndSpawn(ServerLevel level) {
        for (FaunaSpecies species : FaunaSpecies.values()) {
            AquaticFaunaEntity entity = ModEntities.entityType(species).create(level);
            if (entity == null) {
                throw new IllegalStateException("Entity factory returned null for " + species.id());
            }
            entity.discard();
        }

        AquaticFaunaEntity peeper = ModEntities.entityType(FaunaSpecies.PEEPER).create(level);
        if (peeper == null) {
            throw new IllegalStateException("Peeper factory returned null.");
        }
        peeper.moveTo(20.5D, 40.0D, 0.5D, 0.0F, 0.0F);
        if (!level.addFreshEntity(peeper)) {
            throw new IllegalStateException("Peeper entity could not be inserted into generated ocean water.");
        }
        peeper.discard();
    }

    private static void assertFaunaRegistrations() {
        for (FaunaSpecies species : FaunaSpecies.values()) {
            ResourceLocation key = ResourceLocation.fromNamespaceAndPath(MOD_ID, species.id());
            if (!BuiltInRegistries.ENTITY_TYPE.containsKey(key)) throw new IllegalStateException("Missing fauna entity " + key);
        }
    }

    private static void assertSeamothRegistrations() {
        ResourceLocation entityKey = ResourceLocation.fromNamespaceAndPath(MOD_ID, "seamoth");
        ResourceLocation itemKey = ResourceLocation.fromNamespaceAndPath(MOD_ID, "seamoth");
        if (!BuiltInRegistries.ENTITY_TYPE.containsKey(entityKey)) {
            throw new IllegalStateException("Missing Seamoth vehicle entity " + entityKey);
        }
        if (!BuiltInRegistries.ITEM.containsKey(itemKey)) {
            throw new IllegalStateException("Missing Seamoth deployment item " + itemKey);
        }
        var vehicle = dev.sabnauticamod.registry.ModEntities.seamothType().create(
                net.minecraft.server.MinecraftServer.getServer().getLevel(SUBNAUTICA_LEVEL));
        if (vehicle == null) {
            throw new IllegalStateException("Seamoth entity factory returned null.");
        }
        if (vehicle.getPower() != 15_400 || vehicle.getHull() != 300) {
            throw new IllegalStateException("Seamoth defaults must provide a charged power cell and full hull.");
        }
        vehicle.discard();
    }

    private static void assertFloraRegistrations() {
        for (String plantId : java.util.List.of(
                "creepvine",
                "acid_mushroom",
                "jellyshroom",
                "bulb_bush",
                "bloodvine",
                "gel_sack",
                "ghost_weed",
                "sea_crown",
                "purple_pinecone",
                "deep_shroom",
                "bloodroot",
                "eye_stalk",
                "membrain_tree",
                "writhing_weed",
                "pygmy_fan",
                "blue_palm",
                "bulbo_tree",
                "cave_bush",
                "chinese_potato_plant",
                "fern_palm",
                "furled_papyrus",
                "gabes_feather",
                "grub_basket",
                "jaffa_cup",
                "lantern_tree",
                "marblemelon_plant",
                "ming_plant",
                "pink_cap",
                "redwort",
                "regress_shell",
                "rouge_cradle",
                "speckled_rattler",
                "spiked_horn_grass",
                "spotted_dockleaf",
                "sulfur_plant",
                "veined_nettle",
                "violet_beau",
                "voxel_shrub",
                "anchor_pods",
                "blood_grass",
                "brine_lily",
                "crab_claw_kelp",
                "giant_cove_tree",
                "tree_leech",
                "drooping_stingers",
                "tiger_plant",
                "grue_cluster",
                "jordis_tung",
                "spotted_reeds",
                "treespawn"
        )) {
            ResourceLocation key = ResourceLocation.fromNamespaceAndPath(MOD_ID, plantId);
            if (!BuiltInRegistries.BLOCK.containsKey(key)) {
                throw new IllegalStateException("Missing registered flora block " + key);
            }
            if (!BuiltInRegistries.ITEM.containsKey(key)) {
                throw new IllegalStateException("Missing registered flora item " + key);
            }
        }
    }

    private static void assertSafeShallowsStartGeneration(ServerLevel level) {
        int centreFloor = CraterTerrain.floorHeight(0, 0);
        if (centreFloor < 40 || centreFloor > 54) {
            throw new IllegalStateException("Safe Shallows start basin should remain shallow; floor Y=" + centreFloor);
        }
        int coralBlocks = 0;
        int coralFans = 0;
        int[][] reefSamples = {{-60, -30}, {52, 48}, {-115, 60}, {140, -30}};
        for (int[] sample : reefSamples) {
            for (int x = sample[0] - 16; x <= sample[0] + 16; x++) {
                for (int z = sample[1] - 16; z <= sample[1] + 16; z++) {
                    int floorY = CraterTerrain.floorHeight(x, z);
                    for (int y = floorY + 1; y <= Math.min(CraterTerrain.SEA_LEVEL - 1, floorY + 10); y++) {
                        var state = level.getBlockState(new BlockPos(x, y, z));
                        if (state.is(Blocks.TUBE_CORAL_BLOCK) || state.is(Blocks.BRAIN_CORAL_BLOCK)
                                || state.is(Blocks.FIRE_CORAL_BLOCK) || state.is(Blocks.HORN_CORAL_BLOCK)
                                || state.is(Blocks.BUBBLE_CORAL_BLOCK)) coralBlocks++;
                        if (state.is(Blocks.TUBE_CORAL_FAN) || state.is(Blocks.BRAIN_CORAL_FAN)
                                || state.is(Blocks.FIRE_CORAL_FAN) || state.is(Blocks.HORN_CORAL_FAN)
                                || state.is(Blocks.BUBBLE_CORAL_FAN)) coralFans++;
                    }
                }
            }
        }
        if (coralBlocks < 70 || coralFans < 8) {
            throw new IllegalStateException("Safe Shallows should generate coral outcrops and attached fans; "
                    + "found coral blocks=" + coralBlocks + ", fans=" + coralFans);
        }
        // Keep the immediate player landing zone open, sandy and free of reef structures.
        for (int x = -18; x <= 18; x++) {
            for (int z = -18; z <= 18; z++) {
                int floorY = CraterTerrain.floorHeight(x, z);
                for (int y = floorY + 1; y <= Math.min(CraterTerrain.SEA_LEVEL - 1, floorY + 8); y++) {
                    var state = level.getBlockState(new BlockPos(x, y, z));
                    if (state.is(Blocks.TUBE_CORAL_BLOCK) || state.is(Blocks.BRAIN_CORAL_BLOCK)
                            || state.is(Blocks.FIRE_CORAL_BLOCK) || state.is(Blocks.HORN_CORAL_BLOCK)
                            || state.is(Blocks.BUBBLE_CORAL_BLOCK) || state.is(Blocks.TUBE_CORAL_FAN)
                            || state.is(Blocks.BRAIN_CORAL_FAN) || state.is(Blocks.FIRE_CORAL_FAN)
                            || state.is(Blocks.HORN_CORAL_FAN) || state.is(Blocks.BUBBLE_CORAL_FAN)) {
                        throw new IllegalStateException("Lifepod 5 landing basin must remain open at " + new BlockPos(x, y, z));
                    }
                }
            }
        }
    }

    private static void assertKelpPartRegistrations() {
        for (String partId : java.util.List.of("creepvine_frond", "creepvine_seed_cluster")) {
            ResourceLocation key = ResourceLocation.fromNamespaceAndPath(MOD_ID, partId);
            if (!BuiltInRegistries.BLOCK.containsKey(key)) {
                throw new IllegalStateException("Missing Kelp Forest component block " + key);
            }
        }
    }

    private static void assertKelpForestGeneration(ServerLevel level) {
        int stalks = 0;
        int fronds = 0;
        int seedClusters = 0;
        for (int x = -325; x <= -275; x++) {
            for (int z = 225; z <= 275; z++) {
                int floorY = CraterTerrain.floorHeight(x, z);
                for (int y = floorY + 1; y < CraterTerrain.SEA_LEVEL; y++) {
                    var state = level.getBlockState(new BlockPos(x, y, z));
                    if (state.is(ModBlocks.CREEPVINE.get())) stalks++;
                    else if (state.is(ModBlocks.CREEPVINE_FROND.get())) fronds++;
                    else if (state.is(ModBlocks.CREEPVINE_SEED_CLUSTER.get())) seedClusters++;
                }
            }
        }
        if (stalks < 120 || fronds < 40 || seedClusters < 1) {
            throw new IllegalStateException("Kelp Forest needs dense Creepvine stems, layered fronds and glowing seed clusters; "
                    + "found stalks=" + stalks + ", fronds=" + fronds + ", seed clusters=" + seedClusters);
        }
    }

    private static void assertBiomeSubstrateRegistrations() {
        for (String substrateId : java.util.List.of(
                "safe_shallows_floor",
                "kelp_forest_floor",
                "grassy_plateaus_floor",
                "mushroom_forest_floor",
                "northeastern_mushroom_forest_floor",
                "sparse_reef_floor",
                "grand_reef_floor",
                "dunes_floor",
                "crash_zone_floor",
                "jellyshroom_caves_floor",
                "lost_river_floor",
                "inactive_lava_zone_floor",
                "bulb_zone_floor",
                "mountains_floor",
                "underwater_islands_floor",
                "sea_treaders_path_floor",
                "crag_field_floor",
                "deep_grand_reef_floor",
                "northern_blood_kelp_floor",
                "blood_kelp_trench_floor",
                "deep_sparse_reef_floor",
                "crash_zone_mesas_floor",
                "floating_island_soil",
                "mountain_island_soil",
                "crater_edge_floor",
                "kelp_forest_caves_floor",
                "mushroom_forest_caves_floor",
                "safe_shallows_caves_floor",
                "grassy_plateaus_caves_floor",
                "sea_treaders_tunnel_caves_floor",
                "underwater_islands_caves_floor",
                "mountains_caves_floor",
                "bulb_zone_caves_floor",
                "grand_reef_caves_floor",
                "dunes_caves_floor",
                "blood_kelp_caves_floor",
                "lava_lakes_floor"
        )) {
            ResourceLocation key = ResourceLocation.fromNamespaceAndPath(MOD_ID, substrateId);
            if (!BuiltInRegistries.BLOCK.containsKey(key)) {
                throw new IllegalStateException("Missing registered biome substrate block " + key);
            }
            if (!BuiltInRegistries.ITEM.containsKey(key)) {
                throw new IllegalStateException("Missing registered biome substrate item " + key);
            }
        }
    }

    private static void verifyScanLedger() {
        CompoundTag playerData = new CompoundTag();
        ResourceLocation stone = ResourceLocation.fromNamespaceAndPath("minecraft", "stone");
        ResourceLocation salmon = ResourceLocation.fromNamespaceAndPath("minecraft", "salmon");

        if (!ScanLedger.record(playerData, "block", stone)) {
            throw new IllegalStateException("A new block scan was not recorded.");
        }
        if (ScanLedger.record(playerData, "block", stone)) {
            throw new IllegalStateException("A duplicate block scan was incorrectly counted as new.");
        }
        if (!ScanLedger.record(playerData, "entity", salmon)) {
            throw new IllegalStateException("A new entity scan was not recorded.");
        }
        if (ScanLedger.count(playerData) != 2) {
            throw new IllegalStateException("Scanner ledger should contain two discoveries.");
        }

        CompoundTag reloadedData = playerData.copy();
        if (!ScanLedger.contains(reloadedData, "block", stone)
                || !ScanLedger.contains(reloadedData, "entity", salmon)) {
            throw new IllegalStateException("Scanner ledger discoveries did not survive an NBT copy.");
        }
    }

    private static void assertBiome(ServerLevel level, BlockPos pos, String biomeId) {
        ResourceLocation expected = ResourceLocation.fromNamespaceAndPath(MOD_ID, biomeId);
        ResourceLocation actual = level.registryAccess()
                .registryOrThrow(Registries.BIOME)
                .getKey(level.getBiome(pos).value());
        if (!expected.equals(actual)) {
            throw new IllegalStateException("Expected biome " + expected + " at " + pos + ", found " + actual);
        }
    }

    private static void assertGeneratedBlock(
            ServerLevel level,
            BlockPos pos,
            net.minecraft.world.level.block.Block expected,
            String featureName
    ) {
        level.getChunkAt(pos);
        if (!level.getBlockState(pos).is(expected)) {
            throw new IllegalStateException(featureName + " should generate " + expected
                    + " at " + pos + ", found " + level.getBlockState(pos));
        }
    }

    private static void assertInteriorAir(ServerLevel level, BlockPos pos, String structureName) {
        level.getChunkAt(pos);
        if (!level.getBlockState(pos).isAir()) {
            throw new IllegalStateException(structureName + " should be dry/air-filled at " + pos
                    + ", found " + level.getBlockState(pos));
        }
    }

    private static void assertInteriorWater(ServerLevel level, BlockPos pos, String structureName) {
        level.getChunkAt(pos);
        if (!level.getBlockState(pos).getFluidState().is(Fluids.WATER)) {
            throw new IllegalStateException(structureName + " should be flooded at " + pos
                    + ", found " + level.getBlockState(pos));
        }
    }

    private static void assertCaveWater(ServerLevel level, BlockPos pos, String caveName) {
        level.getChunkAt(pos);
        if (!level.getBlockState(pos).getFluidState().is(Fluids.WATER)) {
            throw new IllegalStateException(caveName + " should contain water at " + pos
                    + ", found " + level.getBlockState(pos));
        }
    }

    private static void writeSmokeResult(String result) {
        String resultFile = System.getProperty("sabnauticamod.smokeResult");
        if (resultFile == null || resultFile.isBlank()) {
            LOGGER.error("Smoke-test result path was not configured; result: {}", result);
            return;
        }

        try {
            Path path = Path.of(resultFile);
            Path parent = path.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.writeString(path, result + System.lineSeparator(), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            LOGGER.error("Could not write dedicated-server smoke-test result.", exception);
        }
    }
}
