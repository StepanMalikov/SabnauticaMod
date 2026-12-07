package dev.sabnauticamod.client;

import dev.sabnauticamod.fauna.FaunaSpecies;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.PartDefinition;

/**
 * Species-specific voxel anatomy.  The shared rig supplies joints and swim
 * motion; this catalog supplies the silhouette-defining shapes for every
 * registered creature instead of relying on a family-wide recolour.
 */
public final class FaunaAppearance {
    private FaunaAppearance() {}

    public static float[] proportions(FaunaSpecies species) {
        return switch (species) {
            case PEEPER -> new float[]{1.12F, 1.08F, 0.78F};
            case BLADDERFISH -> new float[]{1.12F, 1.18F, 0.86F};
            case BOOMERANG -> new float[]{1.22F, 0.78F, 1.08F};
            case GARRYFISH -> new float[]{1.12F, 1.04F, 0.92F};
            case HOLEFISH -> new float[]{1.20F, 1.06F, 0.98F};
            case RABBIT_RAY, SKYRAY, CRIMSON_RAY, GHOSTRAY -> new float[]{1.46F, 0.66F, 1.12F};
            case FLOATER, ANCIENT_FLOATER -> new float[]{1.32F, 1.28F, 1.05F};
            case CRASHFISH -> new float[]{1.10F, 1.20F, 0.88F};
            case GASOPOD -> new float[]{1.30F, 1.18F, 0.92F};
            case STALKER, SAND_SHARK, BONESHARK -> new float[]{0.92F, 0.92F, 1.34F};
            case REAPER_LEVIATHAN -> new float[]{0.90F, 0.82F, 1.78F};
            case GHOST_LEVIATHAN, GHOST_LEVIATHAN_JUVENILE ->
                    new float[]{0.82F, 0.90F, 1.52F};
            case CAVE_CRAWLER, BLOOD_CRAWLER -> new float[]{1.22F, 0.86F, 1.02F};
            case BLEEDER -> new float[]{0.80F, 0.78F, 1.32F};
            case HOVERFISH -> new float[]{1.16F, 1.24F, 0.90F};
            case EYEYE -> new float[]{1.04F, 1.10F, 0.82F};
            case HOOPFISH -> new float[]{1.10F, 0.82F, 1.08F};
            case MESMER -> new float[]{1.18F, 1.22F, 0.90F};
            case BITER, BLIGHTER -> new float[]{0.96F, 0.92F, 0.84F};
            case SPADEFISH -> new float[]{1.22F, 0.90F, 0.96F};
            case REGINALD -> new float[]{1.08F, 1.16F, 0.92F};
            case REEFBACK_LEVIATHAN, REEFBACK_JUVENILE -> new float[]{1.32F, 1.12F, 1.30F};
            case ROCKGRUB, LAVA_LARVA -> new float[]{1.12F, 0.78F, 1.08F};
            case WARPER -> new float[]{0.94F, 1.26F, 0.92F};
            case SHUTTLEBUG -> new float[]{1.06F, 0.86F, 1.00F};
            case JELLYRAY -> new float[]{1.28F, 0.90F, 1.10F};
            case CRABSNAKE, AMPEEL, RIVER_PROWLER -> new float[]{0.92F, 0.88F, 1.48F};
            case OCULUS -> new float[]{1.14F, 1.12F, 0.90F};
            case SEA_TREADER -> new float[]{1.16F, 1.38F, 1.18F};
            case CRABSQUID -> new float[]{1.22F, 1.16F, 0.96F};
            case AMOEBOID -> new float[]{1.16F, 1.20F, 1.12F};
            case MAGMARANG -> new float[]{1.12F, 0.82F, 1.04F};
            case LAVA_LIZARD -> new float[]{1.12F, 1.16F, 1.18F};
            case SEA_DRAGON_LEVIATHAN -> new float[]{1.16F, 1.16F, 1.42F};
            case SEA_EMPEROR_LEVIATHAN, SEA_EMPEROR_JUVENILE, SEA_EMPEROR_BABY ->
                    new float[]{1.12F, 1.08F, 1.38F};
            case CUDDLEFISH -> new float[]{1.24F, 1.20F, 0.88F};
            default -> new float[]{1.0F, 1.0F, 1.0F};
        };
    }

    public static void addSpeciesGeometry(PartDefinition body, FaunaSpecies species, float w, float h, float l) {
        switch (species) {
            case SKYRAY -> {
                pair(body, "wing_tip", 0, 76, w * 0.42F, -h * 0.08F, 0, w * 0.44F, 0.9F, l * 0.38F);
                pair(body, "wing_trailing", 16, 76, w * 0.30F, h * 0.05F, l * 0.12F, w * 0.30F, 0.7F, l * 0.26F);
                cube(body, "beak", 32, 76, -0.8F, -0.5F, -l * 0.62F, 1.6F, 1.2F, 2.0F);
                for (int i = 0; i < 3; i++) cube(body, "ray_fin_" + i, 48, 76, -0.6F, -h * 0.48F, -l * 0.2F + i * 2.2F, 1.2F, h * 0.35F, 1.4F);
            }
            case PEEPER -> {
                pair(body, "giant_eye_socket", 0, 80, w * 0.31F, -h * 0.22F, -l * 0.30F, 2.6F, 2.6F, 1.2F);
                pair(body, "eye_lens", 16, 80, w * 0.34F, -h * 0.18F, -l * 0.34F, 1.3F, 1.6F, 1.1F);
                cube(body, "beak", 32, 80, -0.9F, -0.5F, -l * 0.62F, 1.8F, 1.2F, 2.0F);
                cube(body, "nasal_tube", 48, 80, -0.5F, -h * 0.12F, -l * 0.54F, 1.0F, 1.0F, 2.8F);
                pair(body, "eyelid_fin", 64, 80, w * 0.2F, -h * 0.48F, -l * 0.2F, 1.0F, h * 0.48F, 1.2F);
            }
            case BLADDERFISH -> {
                cube(body, "inflated_bladder", 0, 88, -w * 0.32F, -h * 0.52F, l * 0.04F, w * 0.64F, h * 0.42F, l * 0.46F);
                cube(body, "air_nozzle", 18, 88, -0.7F, -h * 0.05F, -l * 0.60F, 1.4F, 1.4F, 2.0F);
                pair(body, "bubble_fin", 36, 88, w * 0.4F, -h * 0.06F, l * 0.08F, w * 0.22F, 1.2F, l * 0.18F);
            }
            case BOOMERANG -> {
                pair(body, "crescent_fin", 0, 96, w * 0.35F, -h * 0.15F, -l * 0.08F, w * 0.36F, 1.0F, l * 0.24F);
                cube(body, "forked_tail_upper", 16, 96, -0.8F, -h * 0.52F, l * 0.42F, 1.6F, h * 0.62F, l * 0.32F);
                cube(body, "forked_tail_lower", 32, 96, -0.8F, h * 0.12F, l * 0.42F, 1.6F, h * 0.40F, l * 0.30F);
            }
            case GARRYFISH -> {
                cube(body, "rounded_forehead", 0, 104, -w * 0.40F, -h * 0.42F, -l * 0.53F, w * 0.80F, h * 0.62F, l * 0.30F);
                pair(body, "cheek_plate", 18, 104, w * 0.37F, h * 0.02F, -l * 0.20F, 1.4F, h * 0.40F, l * 0.38F);
                cube(body, "short_mouth", 36, 104, -w * 0.16F, h * 0.10F, -l * 0.62F, w * 0.32F, 1.0F, 1.5F);
            }
            case HOLEFISH -> {
                pair(body, "gill_ring_front", 0, 112, w * 0.30F, -h * 0.30F, -l * 0.40F, 1.0F, h * 0.72F, 1.0F);
                pair(body, "gill_ring_back", 12, 112, w * 0.30F, -h * 0.30F, -l * 0.15F, 1.0F, h * 0.72F, 1.0F);
                cube(body, "circular_mouth_upper", 24, 112, -w * 0.18F, -h * 0.34F, -l * 0.61F, w * 0.36F, 1.1F, 1.2F);
                cube(body, "circular_mouth_lower", 36, 112, -w * 0.18F, h * 0.08F, -l * 0.61F, w * 0.36F, 1.1F, 1.2F);
            }
            case RABBIT_RAY -> {
                pair(body, "long_wing", 0, 88, w * 0.38F, -0.4F, 0, w * 0.60F, 0.8F, l * 0.62F);
                pair(body, "wing_lobe", 16, 88, w * 0.28F, 0.1F, l * 0.18F, w * 0.36F, 0.8F, l * 0.28F);
                pair(body, "rear_fin", 32, 88, w * 0.18F, -0.3F, l * 0.4F, w * 0.18F, 0.8F, l * 0.34F);
            }
            case FLOATER -> {
                cube(body, "float_sac", 0, 80, -w * 0.38F, -h * 0.54F, -l * 0.24F, w * 0.76F, h * 0.68F, l * 0.72F);
                for (int i = 0; i < 4; i++) cube(body, "floater_tendril_" + i, 20, 80, (i - 1.5F) * 1.4F, h * 0.24F, -l * 0.20F + i * 1.2F, 0.8F, h * 0.65F, 0.9F);
            }
            case CRASHFISH -> {
                for (int i = 0; i < 5; i++) cube(body, "blast_spike_" + i, 0, 88, -w * 0.35F + i * w * 0.17F, -h * 0.66F, -l * 0.05F + (i % 2) * 2.0F, 1.2F, h * 0.42F, 1.4F);
                cube(body, "explosive_forehead", 24, 88, -w * 0.32F, -h * 0.36F, -l * 0.54F, w * 0.64F, h * 0.36F, l * 0.20F);
                pair(body, "warning_fin", 42, 88, w * 0.40F, -h * 0.2F, 0, w * 0.22F, 1.2F, l * 0.26F);
            }
            case GASOPOD -> {
                pair(body, "gas_gland", 0, 96, w * 0.35F, -h * 0.30F, l * 0.12F, w * 0.34F, h * 0.60F, l * 0.36F);
                for (int i = 0; i < 4; i++) cube(body, "gas_tube_" + i, 24, 96, -w * 0.3F + i * w * 0.2F, h * 0.26F, l * 0.3F, 1.0F, h * 0.40F, 1.0F);
                cube(body, "wide_mouth", 40, 96, -w * 0.22F, h * 0.04F, -l * 0.62F, w * 0.44F, 1.4F, 2.0F);
            }
            case STALKER -> {
                cube(body, "long_crocodile_snout", 0, 104, -w * 0.30F, -h * 0.12F, -l * 0.72F, w * 0.60F, h * 0.42F, l * 0.42F);
                for (int i = 0; i < 7; i++) cube(body, "dorsal_plate_" + i, 18, 104, -0.7F, -h * 0.58F, -l * 0.30F + i * l * 0.105F, 1.4F, h * 0.46F, 1.8F);
                pair(body, "pelvic_fin", 36, 104, w * 0.40F, h * 0.12F, l * 0.16F, w * 0.24F, 1.0F, l * 0.20F);
                cube(body, "whale_tail_fluke", 54, 104, -w * 0.55F, -h * 0.18F, l * 0.82F, w * 1.1F, h * 0.36F, 2.2F);
            }
            case SAND_SHARK -> {
                cube(body, "shovel_snout", 0, 112, -w * 0.48F, -h * 0.08F, -l * 0.70F, w * 0.96F, h * 0.30F, l * 0.28F);
                pair(body, "sand_paddle_fin", 20, 112, w * 0.38F, h * 0.10F, -l * 0.1F, w * 0.32F, 1.0F, l * 0.34F);
                for (int i = 0; i < 4; i++) cube(body, "back_ridge_" + i, 40, 112, -0.7F, -h * 0.52F, -l * 0.15F + i * l * 0.12F, 1.4F, h * 0.28F, 1.0F);
            }
            case REAPER_LEVIATHAN -> {
                // Original abyssal-hunter anatomy: a deep chest, narrow caudal
                // peduncle, split dorsal sails and six short sensory feelers.
                cube(body, "reaper_mantle", 0, 88, -w * 0.42F, -h * 0.34F,
                        -l * 0.20F, w * 0.84F, h * 0.68F, l * 0.56F);
                cube(body, "reaper_tail_peduncle", 18, 88, -w * 0.15F, -h * 0.14F,
                        l * 0.30F, w * 0.30F, h * 0.28F, l * 0.58F);
                cube(body, "reaper_brow_shield", 36, 88, -w * 0.40F, -h * 0.45F,
                        -l * 0.56F, w * 0.80F, h * 0.32F, l * 0.28F);
                for (int i = 0; i < 6; i++) {
                    float z = -l * 0.30F + i * l * 0.115F;
                    float sailHeight = h * (i < 2 ? 0.34F : i < 4 ? 0.24F : 0.14F);
                    float sailWidth = i < 2 ? 2.2F : 1.4F;
                    cube(body, "reaper_dorsal_sail_" + i, 54, 88,
                            -sailWidth * 0.5F, -h * 0.48F - sailHeight, z,
                            sailWidth, sailHeight, l * 0.095F);
                }
                pair(body, "reaper_pectoral_fin", 0, 96, w * 0.40F, h * 0.08F,
                        -l * 0.12F, w * 0.42F, 1.0F, l * 0.36F);
                pair(body, "reaper_tail_fluke", 20, 96, w * 0.19F, -h * 0.18F,
                        l * 0.92F, w * 0.32F, h * 0.22F, l * 0.14F);
                for (int i = 0; i < 6; i++) {
                    float side = (i % 2 == 0) ? -1.0F : 1.0F;
                    int row = i / 2;
                    PartDefinition sensor = body.addOrReplaceChild("reaper_sensor_" + i,
                            CubeListBuilder.create().texOffs(44, 96)
                                    .addBox(side > 0 ? 0.0F : -w * 0.13F, -0.55F,
                                            -l * 0.12F, w * 0.13F, 1.1F, l * 0.15F)
                                    .texOffs(64, 96)
                                    .addBox(side > 0 ? w * 0.08F : -w * 0.20F, -0.40F,
                                            -l * 0.22F, w * 0.12F, 0.8F, l * 0.11F),
                            PartPose.offset(side * w * (0.31F + row * 0.025F),
                                    -h * 0.10F + row * h * 0.17F, -l * 0.45F + row * l * 0.08F));
                    sensor.addOrReplaceChild("sensor_tip",
                            CubeListBuilder.create().texOffs(80, 96)
                                    .addBox(-0.55F, -0.55F, -1.4F, 1.1F, 1.1F, 2.0F),
                            PartPose.offset(side * w * 0.09F, 0.0F, -l * 0.16F));
                }
                // Gilled side plates and small tail keels make the silhouette readable at distance.
                for (int i = 0; i < 4; i++) {
                    float z = -l * 0.10F + i * l * 0.11F;
                    pair(body, "reaper_gill_ridge_" + i, 88, 88,
                            w * 0.39F, -h * 0.05F, z, 1.4F, h * 0.24F, l * 0.06F);
                }
            }
            case CAVE_CRAWLER -> {
                cube(body, "respiratory_dome", 0, 96, -w * 0.40F, -h * 0.72F, -l * 0.38F, w * 0.80F, h * 0.54F, l * 0.72F);
                pair(body, "mandible", 18, 96, w * 0.16F, h * 0.10F, -l * 0.62F, 1.2F, 1.8F, 2.2F);
                for (int i = 0; i < 4; i++) cube(body, "crawler_leg_armour_" + i, 34, 96, (i % 2 == 0 ? -1 : 1) * w * 0.34F, h * 0.25F, (i < 2 ? -1 : 1) * l * 0.24F, 1.5F, 1.2F, 2.8F);
            }
            case BLEEDER -> {
                cube(body, "suction_disc", 0, 104, -w * 0.34F, -h * 0.28F, -l * 0.66F, w * 0.68F, h * 0.56F, 1.4F);
                cube(body, "ring_mouth", 16, 104, -w * 0.19F, -h * 0.05F, -l * 0.78F, w * 0.38F, h * 0.18F, 1.0F);
                pair(body, "side_hooks", 32, 104, w * 0.36F, h * 0.10F, -l * 0.22F, 1.1F, 1.4F, 2.8F);
                cube(body, "tapered_worm_tail", 48, 104, -0.8F, -0.5F, l * 0.40F, 1.6F, 1.0F, l * 0.54F);
            }
            case HOVERFISH -> {
                cube(body, "balloon_forebody", 0, 112, -w * 0.44F, -h * 0.46F, -l * 0.34F, w * 0.88F, h * 0.78F, l * 0.70F);
                pair(body, "hover_lobe", 18, 112, w * 0.42F, -h * 0.22F, l * 0.06F, w * 0.22F, h * 0.35F, l * 0.30F);
                cube(body, "chin_barbel", 36, 112, -0.6F, h * 0.30F, -l * 0.58F, 1.2F, 2.2F, 2.2F);
            }
            case EYEYE -> {
                pair(body, "bulging_eye", 0, 80, w * 0.28F, -h * 0.18F, -l * 0.30F, 1.9F, 2.1F, 1.5F);
                cube(body, "tapered_beak", 16, 80, -0.6F, 0, -l * 0.66F, 1.2F, 1.1F, 2.3F);
                pair(body, "eye_ridge", 32, 80, w * 0.28F, -h * 0.42F, -l * 0.15F, 1.2F, h * 0.30F, l * 0.32F);
            }
            case HOOPFISH -> {
                cube(body, "dorsal_hoop_left", 0, 88, -w * 0.42F, -h * 0.58F, -l * 0.02F, 1.2F, h * 1.12F, 1.2F);
                cube(body, "dorsal_hoop_top", 14, 88, -w * 0.42F, -h * 0.58F, -l * 0.02F, w * 0.84F, 1.2F, 1.2F);
                cube(body, "dorsal_hoop_right", 28, 88, w * 0.40F, -h * 0.58F, -l * 0.02F, 1.2F, h * 1.12F, 1.2F);
                cube(body, "tail_ring", 42, 88, -w * 0.30F, -h * 0.40F, l * 0.48F, w * 0.60F, h * 0.80F, 1.2F);
            }
            case MESMER -> {
                for (int i = 0; i < 6; i++) cube(body, "hypnosis_petal_" + i, 0, 96, (float)Math.cos(i * Math.PI / 3.0) * w * 0.42F - 0.6F, (float)Math.sin(i * Math.PI / 3.0) * h * 0.42F - 0.6F, -l * 0.18F, 1.2F, 2.2F, l * 0.34F);
                pair(body, "hypnosis_eye", 18, 96, w * 0.28F, -h * 0.20F, -l * 0.42F, 1.8F, 1.8F, 1.2F);
                cube(body, "inner_stalk_mouth", 36, 96, -0.7F, h * 0.10F, -l * 0.68F, 1.4F, 2.4F, 1.8F);
            }
            case BITER -> {
                cube(body, "oversized_jaw", 0, 104, -w * 0.42F, h * 0.02F, -l * 0.62F, w * 0.84F, h * 0.48F, l * 0.24F);
                for (int i = 0; i < 5; i++) cube(body, "tooth_" + i, 18, 104, -w * 0.32F + i * w * 0.16F, h * 0.02F, -l * 0.72F, 0.8F, 1.8F, 1.0F);
                cube(body, "stalk_lure", 34, 104, -0.4F, -h * 0.58F, -l * 0.18F, 0.8F, h * 0.50F, 0.8F);
            }
            case SPADEFISH -> {
                pair(body, "spade_paddle_fin", 0, 112, w * 0.36F, -h * 0.18F, -l * 0.05F, w * 0.42F, 1.0F, l * 0.48F);
                cube(body, "spade_tail", 18, 112, -w * 0.10F, -h * 0.60F, l * 0.40F, w * 0.20F, h * 1.20F, l * 0.24F);
            }
            case REGINALD -> {
                cube(body, "deep_chest", 0, 80, -w * 0.42F, -h * 0.48F, -l * 0.28F, w * 0.84F, h * 0.90F, l * 0.58F);
                pair(body, "pectoral_fan", 18, 80, w * 0.40F, h * 0.08F, 0, w * 0.30F, 0.9F, l * 0.34F);
                cube(body, "split_tail", 36, 80, -w * 0.30F, -h * 0.42F, l * 0.48F, w * 0.60F, h * 0.84F, 1.4F);
            }
            case REEFBACK_LEVIATHAN -> {
                cube(body, "reefback_carapace", 0, 88, -w * 0.56F, -h * 0.78F, -l * 0.46F, w * 1.12F, h * 0.62F, l * 1.04F);
                for (int i = 0; i < 6; i++) cube(body, "reef_tube_" + i, 18, 88, -w * 0.40F + i * w * 0.16F, -h * 1.04F, -l * 0.24F + (i % 2) * l * 0.20F, 1.8F, h * 0.42F, 2.0F);
                for (int i = 0; i < 8; i++) cube(body, "biolume_bulb_" + i, 36, 88, (i % 2 == 0 ? -1 : 1) * w * 0.45F, h * 0.08F, -l * 0.30F + i * l * 0.08F, 1.8F, 1.8F, 1.8F);
                for (int i = 0; i < 3; i++) cube(body, "reefback_whip_" + i, 54, 88, -2.0F + i * 2.0F, h * 0.26F, l * 0.46F + i * 0.06F, 1.2F, 1.2F, l * 0.70F);
            }
            case ROCKGRUB -> {
                for (int i = 0; i < 4; i++) cube(body, "rockgrub_segment_" + i, 0, 96, -w * 0.40F + i * w * 0.20F, -h * 0.36F, -l * 0.34F + i * l * 0.18F, w * 0.80F, h * 0.72F, l * 0.24F);
                pair(body, "grub_feeler", 18, 96, 0.4F, -h * 0.48F, -l * 0.52F, 0.7F, h * 0.35F, 0.7F);
            }
            case WARPER -> {
                cube(body, "cloak_shell", 0, 104, -w * 0.50F, -h * 0.60F, -l * 0.34F, w, h * 1.02F, l * 0.72F);
                cube(body, "rib_cage", 18, 104, -w * 0.28F, -h * 0.40F, -l * 0.18F, w * 0.56F, h * 0.80F, l * 0.44F);
                pair(body, "warper_spike_arm", 36, 104, w * 0.38F, h * 0.10F, -l * 0.26F, 1.8F, h * 0.24F, l * 0.58F);
                for (int i = 0; i < 6; i++) cube(body, "warper_cloak_tendril_" + i, 54, 104, (i - 2.5F) * 1.1F, h * 0.28F, l * 0.12F + (i % 2) * 1.4F, 0.9F, 1.0F, l * 0.60F);
                pair(body, "warper_biolume_eye", 72, 104, w * 0.20F, -h * 0.24F, -l * 0.52F, 1.2F, 1.2F, 1.0F);
            }
            case SHUTTLEBUG -> {
                for (int i = 0; i < 3; i++) cube(body, "shuttle_rear_flipper_" + i, 0, 112, -w * 0.25F + i * w * 0.25F, -h * 0.20F, l * 0.38F, w * 0.18F, 1.0F, l * 0.48F);
                for (int i = 0; i < 3; i++) cube(body, "shuttle_front_leg_" + i, 18, 112, -w * 0.36F + i * w * 0.32F, h * 0.18F, -l * 0.42F, 1.0F, h * 0.58F, 1.0F);
                cube(body, "shuttle_eye", 36, 112, -0.8F, -h * 0.18F, -l * 0.64F, 1.6F, 1.6F, 1.0F);
            }
            case BONESHARK -> {
                cube(body, "bone_ridge_head", 0, 80, -w * 0.34F, -h * 0.34F, -l * 0.54F, w * 0.68F, h * 0.54F, l * 0.24F);
                for (int i = 0; i < 5; i++) cube(body, "bone_dorsal_spine_" + i, 18, 80, -0.6F, -h * 0.62F, -l * 0.28F + i * l * 0.13F, 1.2F, h * 0.40F, 1.1F);
                pair(body, "bone_pectoral_fin", 36, 80, w * 0.40F, 0, -l * 0.08F, w * 0.34F, 1.0F, l * 0.32F);
            }
            case JELLYRAY -> {
                cube(body, "bell_dome", 0, 88, -w * 0.44F, -h * 0.70F, -l * 0.30F, w * 0.88F, h * 0.78F, l * 0.62F);
                for (int i = 0; i < 6; i++) cube(body, "jelly_frill_" + i, 18, 88, -w * 0.40F + i * w * 0.16F, h * 0.04F, l * 0.05F, 0.8F, h * 0.30F, l * 0.20F);
                for (int i = 0; i < 4; i++) cube(body, "jelly_trailing_tentacle_" + i, 36, 88, -w * 0.24F + i * w * 0.16F, h * 0.22F, l * 0.14F, 0.9F, 1.0F, l * 0.78F);
            }
            case CRABSNAKE -> {
                cube(body, "crab_mandible", 0, 96, -w * 0.25F, h * 0.16F, -l * 0.62F, w * 0.50F, h * 0.30F, 2.0F);
                cube(body, "mushroom_hood", 18, 96, -w * 0.48F, -h * 0.64F, -l * 0.20F, w * 0.96F, h * 0.50F, l * 0.46F);
                for (int i = 0; i < 5; i++) cube(body, "snake_segment_plate_" + i, 36, 96, -w * (0.32F - i * 0.025F), -h * 0.44F, -l * 0.1F + i * l * 0.15F, w * (0.64F - i * 0.05F), h * 0.34F, 1.6F);
            }
            case OCULUS -> {
                pair(body, "oculus_orb_eye", 0, 104, w * 0.28F, -h * 0.14F, -l * 0.36F, 2.0F, 2.0F, 1.4F);
                cube(body, "oculus_lure_stalk", 18, 104, -0.5F, -h * 0.62F, -l * 0.12F, 1.0F, h * 0.46F, 1.0F);
                pair(body, "oculus_fin", 36, 104, w * 0.42F, 0, l * 0.05F, w * 0.22F, h * 0.28F, l * 0.32F);
            }
            case AMPEEL -> {
                for (int i = 0; i < 6; i++) cube(body, "electric_dorsal_ridge_" + i, 0, 112, -0.7F, -h * 0.58F, -l * 0.28F + i * l * 0.11F, 1.4F, h * 0.30F, 1.2F);
                pair(body, "electric_pectoral_fin", 18, 112, w * 0.38F, 0, -l * 0.20F, w * 0.22F, 1.2F, l * 0.30F);
                cube(body, "electric_tail_fan", 36, 112, -w * 0.35F, -h * 0.40F, l * 0.62F, w * 0.70F, h * 0.80F, 1.4F);
            }
            case ANCIENT_FLOATER -> {
                cube(body, "ancient_gas_sac", 0, 80, -w * 0.52F, -h * 0.58F, -l * 0.42F, w * 1.04F, h * 0.94F, l * 0.84F);
                for (int i = 0; i < 6; i++) cube(body, "ancient_anchor_tendril_" + i, 18, 80, -w * 0.40F + i * w * 0.16F, h * 0.30F, l * 0.04F, 1.8F, h * 0.22F, l * 0.94F);
                pair(body, "ancient_side_lobe", 36, 80, w * 0.44F, -h * 0.20F, 0, w * 0.24F, h * 0.70F, l * 0.50F);
            }
            case REEFBACK_JUVENILE -> {
                cube(body, "juvenile_carapace", 0, 88, -w * 0.54F, -h * 0.70F, -l * 0.42F, w * 1.08F, h * 0.55F, l * 0.94F);
                for (int i = 0; i < 4; i++) cube(body, "juvenile_bulb_" + i, 18, 88, -w * 0.42F + i * w * 0.28F, h * 0.04F, -l * 0.22F, 1.5F, 1.5F, 1.5F);
                cube(body, "juvenile_tail_fin", 36, 88, -w * 0.32F, -h * 0.26F, l * 0.54F, w * 0.64F, h * 0.52F, 2.0F);
            }
            case SEA_TREADER -> {
                for (int i = 0; i < 4; i++) cube(body, "treader_hoof_" + i, 0, 96, (i % 2 == 0 ? -1 : 1) * w * 0.34F, h * 0.40F, (i < 2 ? -1 : 1) * l * 0.28F, 2.6F, 2.0F, 2.8F);
                cube(body, "folding_beak_snout", 18, 96, -w * 0.20F, -h * 0.10F, -l * 0.76F, w * 0.40F, h * 0.42F, l * 0.62F);
                pair(body, "treader_feeler", 36, 96, w * 0.34F, h * 0.20F, -l * 0.35F, 1.2F, h * 0.18F, l * 0.78F);
                cube(body, "treader_carapace", 54, 96, -w * 0.45F, -h * 0.58F, -l * 0.20F, w * 0.90F, h * 0.48F, l * 0.72F);
            }
            case CRABSQUID -> {
                cube(body, "translucent_mantle", 0, 104, -w * 0.48F, -h * 0.66F, -l * 0.34F, w * 0.96F, h * 0.78F, l * 0.80F);
                for (int i = 0; i < 4; i++) cube(body, "crabsquid_eye_" + i, 18, 104, -w * 0.34F + (i % 2) * w * 0.42F, -h * 0.26F + (i / 2) * h * 0.24F, -l * 0.58F, 1.8F, 1.8F, 1.2F);
                for (int i = 0; i < 10; i++) cube(body, "crabsquid_arm_" + i, 36, 104, (i % 2 == 0 ? -1 : 1) * w * (0.22F + (i / 2) * 0.035F), h * 0.18F, -l * 0.22F + (i / 2) * l * 0.15F, 1.0F, 1.0F, l * 0.62F);
                pair(body, "crabsquid_claw", 54, 104, w * 0.24F, h * 0.22F, -l * 0.50F, 1.8F, 1.8F, 3.2F);
            }
            case GHOST_LEVIATHAN -> {
                cube(body, "ghost_crown", 0, 112, -w * 0.44F, -h * 0.68F, -l * 0.48F, w * 0.88F, h * 0.54F, l * 0.30F);
                pair(body, "ghost_translucent_fin", 18, 112, w * 0.40F, -h * 0.22F, -l * 0.10F, w * 0.36F, h * 0.46F, l * 0.64F);
                for (int i = 0; i < 6; i++) cube(body, "ghost_rib_glow_" + i, 36, 112, -w * 0.42F + i * w * 0.16F, -h * 0.38F, -l * 0.18F + i * l * 0.13F, 1.2F, h * 0.76F, 1.0F);
                cube(body, "ghost_tail_streamer", 54, 112, -0.8F, -0.4F, l * 0.74F, 1.6F, 0.8F, l * 0.52F);
            }
            case BLIGHTER -> {
                cube(body, "blighter_lure_stalk", 0, 80, -0.45F, -h * 0.66F, -l * 0.36F, 0.9F, h * 0.54F, 0.9F);
                cube(body, "red_lure_bulb", 14, 80, -0.8F, -h * 0.76F, -l * 0.38F, 1.6F, 1.6F, 1.6F);
                cube(body, "blighter_jaw", 30, 80, -w * 0.36F, h * 0.08F, -l * 0.62F, w * 0.72F, h * 0.32F, l * 0.20F);
            }
            case BLOOD_CRAWLER -> {
                cube(body, "blood_shell", 0, 88, -w * 0.44F, -h * 0.58F, -l * 0.32F, w * 0.88F, h * 0.56F, l * 0.68F);
                for (int i = 0; i < 8; i++) cube(body, "blood_leg_" + i, 18, 88, (i % 2 == 0 ? -1 : 1) * w * 0.34F, h * 0.12F, -l * 0.34F + (i / 2) * l * 0.21F, 1.0F, h * 0.72F, 1.2F);
                pair(body, "blood_fang", 36, 88, w * 0.22F, h * 0.10F, -l * 0.60F, 1.0F, 1.8F, 1.8F);
            }
            case SPINEFISH -> {
                for (int i = 0; i < 9; i++) cube(body, "spinefish_spike_" + i, 0, 96, -0.55F, -h * 0.58F, -l * 0.36F + i * l * 0.09F, 1.1F, h * 0.48F, 1.0F);
                cube(body, "spinefish_tail_spike", 18, 96, -0.7F, -h * 0.16F, l * 0.44F, 1.4F, 1.0F, l * 0.30F);
            }
            case GHOSTRAY -> {
                pair(body, "ghostray_wing", 0, 104, w * 0.34F, -0.3F, -l * 0.12F, w * 0.68F, 0.7F, l * 0.58F);
                pair(body, "ghostray_trailing_fin", 18, 104, w * 0.26F, 0.1F, l * 0.20F, w * 0.42F, 0.8F, l * 0.46F);
                cube(body, "ghostray_tail", 36, 104, -0.7F, -0.4F, l * 0.52F, 1.4F, 0.8F, l * 0.62F);
            }
            case AMOEBOID -> {
                cube(body, "amoeba_outer_membrane", 0, 112, -w * 0.50F, -h * 0.55F, -l * 0.50F, w, h, l);
                for (int i = 0; i < 6; i++) cube(body, "amoeba_pseudopod_" + i, 18, 112, (float)Math.cos(i * Math.PI / 3.0) * w * 0.38F - 0.6F, (float)Math.sin(i * Math.PI / 3.0) * h * 0.34F, -l * 0.18F + (i % 2) * l * 0.16F, 1.2F, 1.2F, l * 0.36F);
                cube(body, "amoeba_core", 36, 112, -w * 0.22F, -h * 0.22F, -l * 0.22F, w * 0.44F, h * 0.44F, l * 0.44F);
            }
            case RIVER_PROWLER -> {
                cube(body, "prowler_narrow_snout", 0, 80, -w * 0.26F, -h * 0.12F, -l * 0.68F, w * 0.52F, h * 0.28F, l * 0.48F);
                for (int i = 0; i < 5; i++) cube(body, "prowler_side_ridge_" + i, 18, 80, -w * 0.44F, -h * 0.18F, -l * 0.22F + i * l * 0.12F, 1.0F, h * 0.34F, 1.4F);
                pair(body, "prowler_paddle_fin", 36, 80, w * 0.40F, h * 0.04F, -l * 0.08F, w * 0.22F, 0.9F, l * 0.36F);
            }
            case GHOST_LEVIATHAN_JUVENILE -> {
                cube(body, "juvenile_ghost_head", 0, 88, -w * 0.42F, -h * 0.50F, -l * 0.58F, w * 0.84F, h * 0.72F, l * 0.30F);
                pair(body, "juvenile_ghost_fin", 18, 88, w * 0.40F, -h * 0.12F, -l * 0.10F, w * 0.30F, h * 0.38F, l * 0.62F);
                for (int i = 0; i < 4; i++) cube(body, "juvenile_ghost_ridge_" + i, 36, 88, -0.6F, -h * 0.54F, -l * 0.12F + i * l * 0.17F, 1.2F, h * 0.32F, 1.2F);
            }
            case LAVA_LARVA -> {
                cube(body, "lava_sucker_disc", 0, 96, -w * 0.34F, -h * 0.32F, -l * 0.58F, w * 0.68F, h * 0.56F, 1.2F);
                for (int i = 0; i < 4; i++) cube(body, "lava_larva_segment_" + i, 18, 96, -w * 0.40F + i * w * 0.20F, -h * 0.30F, -l * 0.30F + i * l * 0.18F, w * 0.80F, h * 0.60F, l * 0.24F);
                cube(body, "lava_glow_core", 36, 96, -0.7F, -0.7F, -0.2F, 1.4F, 1.4F, 1.4F);
            }
            case CRIMSON_RAY -> {
                pair(body, "crimson_wing", 0, 104, w * 0.34F, -0.3F, -l * 0.12F, w * 0.72F, 0.8F, l * 0.62F);
                pair(body, "crimson_rear_lobe", 18, 104, w * 0.22F, 0.1F, l * 0.16F, w * 0.38F, 0.8F, l * 0.34F);
                cube(body, "crimson_tail", 36, 104, -0.6F, -0.3F, l * 0.48F, 1.2F, 0.6F, l * 0.66F);
            }
            case RED_EYEYE -> {
                pair(body, "red_eye_ring", 0, 112, w * 0.30F, -h * 0.20F, -l * 0.34F, 1.8F, 1.8F, 1.2F);
                cube(body, "red_eyeye_beak", 18, 112, -0.7F, 0, -l * 0.64F, 1.4F, 1.1F, 2.0F);
                pair(body, "red_eyeye_fin", 36, 112, w * 0.40F, 0, 0, w * 0.18F, h * 0.34F, l * 0.32F);
            }
            case MAGMARANG -> {
                pair(body, "magmarang_crescent_fin", 0, 80, w * 0.34F, -h * 0.12F, 0, w * 0.38F, 0.9F, l * 0.28F);
                cube(body, "magmarang_tail_fork_upper", 18, 80, -0.7F, -h * 0.52F, l * 0.42F, 1.4F, h * 0.58F, l * 0.32F);
                cube(body, "magmarang_tail_fork_lower", 36, 80, -0.7F, h * 0.12F, l * 0.42F, 1.4F, h * 0.42F, l * 0.30F);
            }
            case LAVA_LIZARD -> {
                cube(body, "lava_lizard_armour_back", 0, 88, -w * 0.48F, -h * 0.64F, -l * 0.36F, w * 0.96F, h * 0.46F, l * 0.82F);
                for (int i = 0; i < 6; i++) cube(body, "lava_lizard_spike_" + i, 18, 88, -0.7F, -h * 0.82F, -l * 0.28F + i * l * 0.10F, 1.4F, h * 0.36F, 1.4F);
                pair(body, "lava_lizard_foreclaw", 36, 88, w * 0.32F, h * 0.30F, -l * 0.38F, 2.0F, 1.6F, 2.8F);
                cube(body, "lava_lizard_tail", 54, 88, -w * 0.16F, -h * 0.12F, l * 0.44F, w * 0.32F, h * 0.24F, l * 0.52F);
            }
            case SEA_DRAGON_LEVIATHAN -> {
                cube(body, "dragon_armoured_head", 0, 96, -w * 0.48F, -h * 0.50F, -l * 0.66F, w * 0.96F, h * 0.86F, l * 0.36F);
                pair(body, "dragon_horn", 18, 96, w * 0.32F, -h * 0.68F, -l * 0.48F, 2.4F, h * 0.56F, 2.2F);
                pair(body, "dragon_forearm", 36, 96, w * 0.40F, h * 0.20F, -l * 0.22F, 2.2F, h * 0.70F, l * 0.28F);
                for (int i = 0; i < 5; i++) cube(body, "dragon_frill_" + i, 54, 96, -w * 0.48F + i * w * 0.20F, -h * 0.38F, -l * 0.04F + i * l * 0.04F, w * 0.16F, h * 0.62F, 1.2F);
                cube(body, "dragon_tail_blade", 72, 96, -w * 0.30F, -h * 0.44F, l * 0.78F, w * 0.60F, h * 0.88F, 2.0F);
            }
            case SEA_EMPEROR_LEVIATHAN -> {
                cube(body, "emperor_crown", 0, 104, -w * 0.46F, -h * 0.74F, -l * 0.48F, w * 0.92F, h * 0.56F, l * 0.36F);
                pair(body, "emperor_feeler", 18, 104, w * 0.36F, -h * 0.12F, -l * 0.52F, 1.4F, h * 0.26F, l * 0.82F);
                pair(body, "emperor_scythe_fin", 36, 104, w * 0.44F, -h * 0.28F, -l * 0.12F, w * 0.24F, h * 0.78F, l * 0.42F);
                for (int i = 0; i < 5; i++) cube(body, "emperor_biolume_frill_" + i, 54, 104, -w * 0.42F + i * w * 0.21F, -h * 0.18F, l * 0.20F + i * 1.0F, 1.4F, h * 0.42F, 1.6F);
            }
            case SEA_EMPEROR_BABY -> {
                cube(body, "baby_emperor_crown", 0, 112, -w * 0.44F, -h * 0.62F, -l * 0.44F, w * 0.88F, h * 0.50F, l * 0.34F);
                pair(body, "baby_emperor_feeler", 18, 112, w * 0.32F, -h * 0.05F, -l * 0.48F, 0.8F, h * 0.20F, l * 0.64F);
                pair(body, "baby_emperor_fin", 36, 112, w * 0.40F, -h * 0.14F, 0, w * 0.20F, h * 0.48F, l * 0.32F);
            }
            case SEA_EMPEROR_JUVENILE -> {
                cube(body, "juvenile_emperor_crown", 0, 80, -w * 0.46F, -h * 0.68F, -l * 0.46F, w * 0.92F, h * 0.52F, l * 0.32F);
                pair(body, "juvenile_emperor_feeler", 18, 80, w * 0.34F, -h * 0.08F, -l * 0.50F, 1.0F, h * 0.22F, l * 0.72F);
                pair(body, "juvenile_emperor_fin", 36, 80, w * 0.42F, -h * 0.20F, -l * 0.08F, w * 0.22F, h * 0.58F, l * 0.36F);
            }
            case CUDDLEFISH -> {
                cube(body, "cuddle_round_mantle", 0, 88, -w * 0.48F, -h * 0.48F, -l * 0.35F, w * 0.96F, h * 0.86F, l * 0.76F);
                for (int i = 0; i < 5; i++) cube(body, "cuddle_arm_" + i, 18, 88, -w * 0.34F + i * w * 0.17F, h * 0.26F, l * 0.12F + (i % 2) * 0.6F, 1.1F, h * 0.20F, l * 0.50F);
                pair(body, "cuddle_cheek", 36, 88, w * 0.30F, -h * 0.12F, -l * 0.42F, 1.5F, 1.5F, 1.0F);
                cube(body, "cuddle_beak", 54, 88, -0.6F, h * 0.12F, -l * 0.62F, 1.2F, 1.0F, 1.6F);
            }
        }
    }

    private static void cube(PartDefinition parent, String name, int u, int v,
                             float x, float y, float z, float dx, float dy, float dz) {
        parent.addOrReplaceChild(name, CubeListBuilder.create().texOffs(u, v)
                .addBox(x, y, z, Math.max(0.5F, dx), Math.max(0.5F, dy), Math.max(0.5F, dz)), PartPose.ZERO);
    }

    private static void pair(PartDefinition parent, String name, int u, int v, float x,
                             float y, float z, float dx, float dy, float dz) {
        cube(parent, name + "_left", u, v, -x - dx, y, z, dx, dy, dz);
        cube(parent, name + "_right", u, v, x, y, z, dx, dy, dz);
    }
}
