package dev.sabnauticamod.client;

import dev.sabnauticamod.SubnauticaMod;
import dev.sabnauticamod.fauna.AquaticFaunaEntity;
import dev.sabnauticamod.fauna.FaunaSpecies;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.ArrayList;
import java.util.List;

/**
 * Articulated voxel rigs for the Subnautica fauna roster.
 * Body proportions, head details, fins, legs, tentacles and segmented tails
 * are selected by creature family and species-specific anatomy.
 */
public final class AquaticFaunaModel extends HierarchicalModel<AquaticFaunaEntity> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart jaw;
    private final ModelPart tail;
    private final ModelPart leftFin;
    private final ModelPart rightFin;
    private final ModelPart dorsal;
    private final ModelPart gillLeft;
    private final ModelPart gillRight;
    private final ModelPart crestLeft;
    private final ModelPart crestRight;
    private final ModelPart clawLeft;
    private final ModelPart clawRight;
    private final List<ModelPart> limbs = new ArrayList<>();
    private final List<ModelPart> segments = new ArrayList<>();
    private final List<ModelPart> hunterFeelers = new ArrayList<>();
    private final List<ModelPart> reaperMandibles = new ArrayList<>();
    private final List<ModelPart> reaperVentralFins = new ArrayList<>();
    private final FaunaSpecies species;

    public AquaticFaunaModel(ModelPart root, FaunaSpecies species) {
        this.root = root;
        this.species = species;
        body = root.getChild("body");
        head = body.getChild("head");
        jaw = head.getChild("jaw");
        tail = body.getChild("tail");
        leftFin = body.getChild("left_fin");
        rightFin = body.getChild("right_fin");
        dorsal = body.getChild("dorsal");
        gillLeft = body.getChild("gill_left");
        gillRight = body.getChild("gill_right");
        crestLeft = body.getChild("crest_left");
        crestRight = body.getChild("crest_right");
        clawLeft = body.getChild("claw_left");
        clawRight = body.getChild("claw_right");
        for (int i = 0; i < 8; i++) limbs.add(body.getChild("limb_" + i));
        for (int i = 0; i < 3; i++) segments.add(body.getChild("segment_" + i));
        if (species == FaunaSpecies.REAPER_LEVIATHAN) {
            for (int i = 0; i < 6; i++) hunterFeelers.add(body.getChild("reaper_sensor_" + i));
            for (int i = 0; i < 4; i++) reaperMandibles.add(head.getChild("reaper_mandible_" + i));
            reaperVentralFins.add(body.getChild("reaper_ventral_fin_left"));
            reaperVentralFins.add(body.getChild("reaper_ventral_fin_right"));
        }
    }

    public static ModelLayerLocation layer(FaunaSpecies species) {
        return new ModelLayerLocation(
                ResourceLocation.fromNamespaceAndPath(SubnauticaMod.MOD_ID, species.id()), "main");
    }

    public static LayerDefinition createBodyLayer(FaunaSpecies species) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        float w, h, l;
        switch (species.shape()) {
            case FISH -> { w = 4; h = 3; l = 7; }
            case RAY -> { w = 8; h = 2; l = 7; }
            case SHARK -> { w = 6; h = 4.5F; l = 12; }
            case LEVIATHAN -> { w = 12; h = 8; l = 22; }
            case CRAWLER -> { w = 5; h = 3.5F; l = 6; }
            case JELLY -> { w = 8; h = 3; l = 8; }
            case SERPENT -> { w = 6; h = 4.5F; l = 12; }
            case SQUID -> { w = 8; h = 6; l = 9; }
            case FLOATING -> { w = 10; h = 8; l = 10; }
            case DRAGON -> { w = 14; h = 10; l = 24; }
            case EMPEROR -> { w = 13; h = 9; l = 20; }
            case LIZARD -> { w = 8; h = 6; l = 12; }
            case LARVA -> { w = 4; h = 3; l = 5; }
            case AMOEBOID -> { w = 7; h = 6; l = 7; }
            default -> throw new IllegalStateException("Unhandled fauna shape: " + species.shape());
        }

        CubeListBuilder core = CubeListBuilder.create().texOffs(0, 0);
        if (species == FaunaSpecies.REAPER_LEVIATHAN) {
            core.addBox(-w * 0.42F, -h * 0.34F, -l * 0.68F,
                    w * 0.84F, h * 0.68F, l * 1.36F);
        } else {
            core.addBox(-w / 2, -h / 2, -l / 2, w, h, l);
        }
        PartDefinition body = root.addOrReplaceChild("body", core, PartPose.offset(0, 16, 0));
        float[] anatomyScale = FaunaAppearance.proportions(species);
        w *= anatomyScale[0];
        h *= anatomyScale[1];
        l *= anatomyScale[2];

        // The Reaper has a dedicated silhouette rig. Do not layer the generic
        // rectangular fish body underneath it.
        if (species == FaunaSpecies.REAPER_LEVIATHAN) {
            return createReaperBodyLayer(mesh, w, h, l);
        }

        float hw = w * 0.82F;
        float hh = Math.max(2, h * 0.82F);
        float hl = Math.max(2, l * 0.34F);

        PartDefinition head = body.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 32).addBox(-hw / 2, -hh / 2, -hl, hw, hh, hl),
                PartPose.offset(0, 0, -l / 2 + 1));
        // Large, readable voxel eyes and a separate jaw make fish faces visible at game distance.
        float eyeSize = species == FaunaSpecies.REAPER_LEVIATHAN ? 2.2F : 1.0F;
        head.addOrReplaceChild("eye_left",
                CubeListBuilder.create().texOffs(112, 0).addBox(-eyeSize / 2, -eyeSize / 2,
                        -0.5F, eyeSize, eyeSize, 1.0F),
                PartPose.offset(-hw * 0.28F, -hh * 0.12F, -hl + 0.25F));
        head.addOrReplaceChild("eye_right",
                CubeListBuilder.create().texOffs(112, 0).mirror().addBox(-eyeSize / 2, -eyeSize / 2,
                        -0.5F, eyeSize, eyeSize, 1.0F).mirror(false),
                PartPose.offset(hw * 0.28F, -hh * 0.12F, -hl + 0.25F));
        if (species == FaunaSpecies.REAPER_LEVIATHAN) {
            for (int side : new int[]{-1, 1}) {
                head.addOrReplaceChild("secondary_eye_" + side,
                        CubeListBuilder.create().texOffs(112, 4)
                                .addBox(-0.8F, -0.8F, -0.5F, 1.6F, 1.6F, 1.0F),
                        PartPose.offset(side * hw * 0.39F, hh * 0.12F, -hl * 0.82F));
            }
        }
        PartDefinition jaw = head.addOrReplaceChild("jaw",
                CubeListBuilder.create().texOffs(112, 12).addBox(-hw * 0.28F, 0, -hl * 0.42F,
                        hw * 0.56F, Math.max(1, hh * 0.2F), Math.max(1, hl * 0.55F)),
                PartPose.offset(0, hh * 0.28F, 0));
        if (species == FaunaSpecies.REAPER_LEVIATHAN) {
            for (int i = 0; i < 7; i++) {
                float toothX = (i - 3) * hw * 0.075F;
                head.addOrReplaceChild("upper_tooth_" + i,
                        CubeListBuilder.create().texOffs(96, 112)
                                .addBox(-0.35F, -0.15F, -0.55F, 0.7F, 1.2F, 0.8F),
                        PartPose.offset(toothX, hh * 0.17F, -hl * 0.43F));
                jaw.addOrReplaceChild("lower_tooth_" + i,
                        CubeListBuilder.create().texOffs(96, 112)
                                .addBox(-0.35F, -0.65F, -0.45F, 0.7F, 1.1F, 0.8F),
                        PartPose.offset(toothX, 0.0F, -hl * 0.23F));
            }
        }

        PartDefinition tail = body.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(40, 0).addBox(-Math.max(1, w * 0.18F), -h * 0.2F, 0,
                        Math.max(2, w * 0.36F), Math.max(2, h * 0.4F), Math.max(3, l * 0.48F)),
                PartPose.offset(0, 0, l / 2 - 1));
        tail.addOrReplaceChild("tail_fin",
                CubeListBuilder.create().texOffs(64, 24).addBox(-w * 0.35F, -h * 0.55F,
                        Math.max(2, l * 0.38F), w * 0.7F, h * 1.1F, 1.5F), PartPose.ZERO);

        float fw = species.shape() == FaunaSpecies.Shape.RAY ? w * 0.95F : w * 0.45F;
        float fh = species.shape() == FaunaSpecies.Shape.RAY ? 1.2F : Math.max(1, h * 0.24F);
        float fl = species.shape() == FaunaSpecies.Shape.RAY ? l * 0.48F : Math.max(2, l * 0.28F);
        body.addOrReplaceChild("left_fin",
                CubeListBuilder.create().texOffs(0, 72).addBox(0, -fh / 2, -fl / 2, fw, fh, fl),
                PartPose.offset(w / 2 - 0.5F, 0, 0));
        body.addOrReplaceChild("right_fin",
                CubeListBuilder.create().texOffs(0, 72).mirror().addBox(-fw, -fh / 2, -fl / 2, fw, fh, fl).mirror(false),
                PartPose.offset(-w / 2 + 0.5F, 0, 0));
        body.addOrReplaceChild("dorsal",
                CubeListBuilder.create().texOffs(32, 72).addBox(-0.8F, -h * 0.95F, -l * 0.12F,
                        1.6F, Math.max(1.5F, h * 0.65F), Math.max(2, l * 0.22F)), PartPose.ZERO);
        body.addOrReplaceChild("gill_left",
                CubeListBuilder.create().texOffs(80, 0).addBox(-0.5F, -h * 0.22F, -1, 1, Math.max(1, h * 0.42F), 2),
                PartPose.offset(w * 0.42F, 0, -l * 0.12F));
        body.addOrReplaceChild("gill_right",
                CubeListBuilder.create().texOffs(80, 0).mirror().addBox(-0.5F, -h * 0.22F, -1, 1, Math.max(1, h * 0.42F), 2).mirror(false),
                PartPose.offset(-w * 0.42F, 0, -l * 0.12F));

        // Crests distinguish leviathans and dragon-like species; claws give squid-like fauna a silhouette.
        float crestHeight = species.shape() == FaunaSpecies.Shape.DRAGON ? 4.0F
                : species.shape() == FaunaSpecies.Shape.EMPEROR ? 3.0F
                : species.shape() == FaunaSpecies.Shape.LEVIATHAN ? 2.2F : 0.8F;
        body.addOrReplaceChild("crest_left",
                CubeListBuilder.create().texOffs(80, 48).addBox(0, -crestHeight, -1, 1.4F, crestHeight, 3),
                PartPose.offset(w * 0.28F, -h * 0.2F, -l * 0.12F));
        body.addOrReplaceChild("crest_right",
                CubeListBuilder.create().texOffs(80, 48).mirror().addBox(-1.4F, -crestHeight, -1, 1.4F, crestHeight, 3).mirror(false),
                PartPose.offset(-w * 0.28F, -h * 0.2F, -l * 0.12F));
        float clawLength = species.shape() == FaunaSpecies.Shape.SQUID ? l * 0.65F : 1.0F;
        body.addOrReplaceChild("claw_left",
                CubeListBuilder.create().texOffs(104, 48).addBox(-0.6F, 0, 0, 1.2F, 1.2F, clawLength),
                PartPose.offset(w * 0.34F, h * 0.25F, -l * 0.1F));
        body.addOrReplaceChild("claw_right",
                CubeListBuilder.create().texOffs(104, 48).mirror().addBox(-0.6F, 0, 0, 1.2F, 1.2F, clawLength).mirror(false),
                PartPose.offset(-w * 0.34F, h * 0.25F, -l * 0.1F));

        int limbCount = switch (species.shape()) {
            case CRAWLER, LIZARD -> 4;
            case DRAGON, EMPEROR -> 4;
            case JELLY, FLOATING -> 6;
            case SQUID -> 8;
            default -> 0;
        };
        for (int i = 0; i < 8; i++) {
            CubeListBuilder limb = CubeListBuilder.create();
            if (i < limbCount) {
                if (species.shape() == FaunaSpecies.Shape.CRAWLER || species.shape() == FaunaSpecies.Shape.LIZARD
                        || species.shape() == FaunaSpecies.Shape.DRAGON || species.shape() == FaunaSpecies.Shape.EMPEROR) {
                    limb.texOffs(0, 96).addBox(-0.65F, 0, -0.65F, 1.3F, Math.max(2, h * 0.75F), 1.3F);
                } else {
                    limb.texOffs(20, 96).addBox(-0.65F, 0, -0.65F, 1.3F, Math.max(4, l * 0.62F), 1.3F);
                }
            }
            float side = i % 2 == 0 ? -1 : 1;
            float row = i / 2 - 1;
            body.addOrReplaceChild("limb_" + i, limb,
                    PartPose.offset(side * w * 0.33F, h * 0.15F, row * l * 0.25F));
        }

        for (int i = 0; i < 3; i++) {
            CubeListBuilder segment = CubeListBuilder.create();
            if (species.shape() == FaunaSpecies.Shape.SERPENT || species.shape() == FaunaSpecies.Shape.LEVIATHAN
                    || species.shape() == FaunaSpecies.Shape.DRAGON || species.shape() == FaunaSpecies.Shape.EMPEROR) {
                float sw = w * (0.78F - i * 0.13F);
                float sh = h * (0.78F - i * 0.13F);
                segment.texOffs(40, 96).addBox(-sw / 2, -sh / 2, 0, sw, sh, Math.max(2, l * 0.22F));
            }
            body.addOrReplaceChild("segment_" + i, segment,
                    PartPose.offset(0, 0, l * 0.18F + i * l * 0.22F));
        }

        FaunaAppearance.addSpeciesGeometry(body, species, w, h, l);

        return LayerDefinition.create(mesh, 128, 128);
    }


    /**
     * Dedicated long-bodied predator rig. The torso is built from overlapping
     * tapered sections rather than one oversized cuboid; the head, jaw, fins,
     * dorsal ridge and four frontal appendages all have independent pivots.
     */
    /**
     * Dense voxel anatomy for the Reaper. Each torso cross-section is built
     * from seven overlapping blocks; the head has over twenty shaping blocks,
     * plus four independently animated red jaw horns and paired ventral fins.
     */
    private static LayerDefinition createReaperBodyLayer(MeshDefinition mesh, float w, float h, float l) {
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

        // Six stepped cross-sections, seven voxels each, give the torso
        // width through the shoulders and chest and taper it into the tail.
        float[] starts = {-0.43F, -0.19F, 0.05F, 0.29F, 0.53F, 0.75F};
        float[] lengths = {0.30F, 0.30F, 0.30F, 0.29F, 0.25F, 0.22F};
        float[] widths  = {0.62F, 0.82F, 0.86F, 0.72F, 0.52F, 0.29F};
        float[] heights = {0.70F, 0.90F, 0.94F, 0.78F, 0.56F, 0.32F};
        for (int i = 0; i < starts.length; i++) {
            float sw = w * widths[i];
            float sh = h * heights[i];
            float z = l * starts[i];
            float dz = l * lengths[i];
            reaperBox(body, "torso_" + i + "_core", 0, 0,
                    -sw * 0.40F, -sh * 0.36F, z, sw * 0.80F, sh * 0.72F, dz, PartPose.ZERO);
            reaperBox(body, "torso_" + i + "_back", 32, 0,
                    -sw * 0.31F, -sh * 0.50F, z + dz * 0.08F,
                    sw * 0.62F, sh * 0.22F, dz * 0.78F, PartPose.ZERO);
            reaperBox(body, "torso_" + i + "_belly", 0, 60,
                    -sw * 0.30F, sh * 0.25F, z + dz * 0.12F,
                    sw * 0.60F, sh * 0.25F, dz * 0.76F, PartPose.ZERO);
            reaperBox(body, "torso_" + i + "_left_upper", 48, 0,
                    -sw * 0.50F, -sh * 0.22F, z + dz * 0.12F,
                    sw * 0.22F, sh * 0.36F, dz * 0.72F, PartPose.ZERO);
            reaperBox(body, "torso_" + i + "_right_upper", 48, 0,
                    sw * 0.28F, -sh * 0.22F, z + dz * 0.12F,
                    sw * 0.22F, sh * 0.36F, dz * 0.72F, PartPose.ZERO);
            reaperBox(body, "torso_" + i + "_left_lower", 0, 60,
                    -sw * 0.43F, sh * 0.05F, z + dz * 0.18F,
                    sw * 0.18F, sh * 0.30F, dz * 0.64F, PartPose.ZERO);
            reaperBox(body, "torso_" + i + "_right_lower", 0, 60,
                    sw * 0.25F, sh * 0.05F, z + dz * 0.18F,
                    sw * 0.18F, sh * 0.30F, dz * 0.64F, PartPose.ZERO);
        }

        // Wide, separately pivoted head. All these blocks overlap to make a
        // sculpted skull rather than a single box attached to a thin body.
        PartDefinition head = body.addOrReplaceChild("head",
                CubeListBuilder.create(), PartPose.offset(0.0F, -h * 0.035F, -l * 0.43F));
        reaperBox(head, "head_cranium_core", 64, 0,
                -w * 0.30F, -h * 0.29F, -l * 0.12F,
                w * 0.60F, h * 0.58F, l * 0.26F, PartPose.ZERO);
        reaperBox(head, "head_forehead_top", 64, 20,
                -w * 0.22F, -h * 0.40F, -l * 0.15F,
                w * 0.44F, h * 0.18F, l * 0.22F, PartPose.ZERO);
        reaperBox(head, "head_forehead_center", 64, 40,
                -w * 0.15F, -h * 0.32F, -l * 0.26F,
                w * 0.30F, h * 0.16F, l * 0.18F, PartPose.ZERO);
        reaperBox(head, "head_brow_left", 88, 0,
                -w * 0.33F, -h * 0.22F, -l * 0.13F,
                w * 0.16F, h * 0.20F, l * 0.22F, PartPose.ZERO);
        reaperBox(head, "head_brow_right", 88, 0,
                w * 0.17F, -h * 0.22F, -l * 0.13F,
                w * 0.16F, h * 0.20F, l * 0.22F, PartPose.ZERO);
        reaperBox(head, "head_cheek_left", 88, 24,
                -w * 0.34F, -h * 0.015F, -l * 0.07F,
                w * 0.18F, h * 0.30F, l * 0.19F, PartPose.ZERO);
        reaperBox(head, "head_cheek_right", 88, 24,
                w * 0.16F, -h * 0.015F, -l * 0.07F,
                w * 0.18F, h * 0.30F, l * 0.19F, PartPose.ZERO);
        reaperBox(head, "head_temple_left", 88, 48,
                -w * 0.31F, -h * 0.19F, -l * 0.02F,
                w * 0.15F, h * 0.24F, l * 0.17F, PartPose.ZERO);
        reaperBox(head, "head_temple_right", 88, 48,
                w * 0.16F, -h * 0.19F, -l * 0.02F,
                w * 0.15F, h * 0.24F, l * 0.17F, PartPose.ZERO);

        // A clearly projecting snout: bridge, middle, pointed end and lower lip.
        reaperBox(head, "head_rostrum_bridge", 64, 64,
                -w * 0.20F, -h * 0.11F, -l * 0.30F,
                w * 0.40F, h * 0.24F, l * 0.20F, PartPose.ZERO);
        reaperBox(head, "head_rostrum_mid", 64, 84,
                -w * 0.15F, -h * 0.075F, -l * 0.43F,
                w * 0.30F, h * 0.16F, l * 0.17F, PartPose.ZERO);
        reaperBox(head, "head_rostrum_tip", 88, 72,
                -w * 0.09F, -h * 0.035F, -l * 0.51F,
                w * 0.18F, h * 0.09F, l * 0.12F, PartPose.ZERO);
        reaperBox(head, "head_lower_rostrum", 88, 88,
                -w * 0.14F, h * 0.14F, -l * 0.32F,
                w * 0.28F, h * 0.12F, l * 0.22F, PartPose.ZERO);

        // Eye sockets, amber irises and tiny highlights.
        for (int side : new int[]{-1, 1}) {
            float eyeX = side * w * 0.245F;
            reaperBox(head, "eye_socket_" + side, 104, 0,
                    eyeX - 1.15F, -h * 0.12F, -l * 0.095F,
                    2.3F, 2.3F, 1.2F, PartPose.ZERO);
            reaperBox(head, "eye_iris_" + side, 112, 0,
                    eyeX - 0.62F, -h * 0.095F, -l * 0.105F,
                    1.25F, 1.25F, 0.7F, PartPose.ZERO);
            reaperBox(head, "eye_glint_" + side, 120, 0,
                    eyeX - 0.28F, -h * 0.075F, -l * 0.112F,
                    0.55F, 0.55F, 0.4F, PartPose.ZERO);
        }

        // Lower jaw is also segmented and independently animated.
        PartDefinition jaw = head.addOrReplaceChild("jaw",
                CubeListBuilder.create(), PartPose.offset(0.0F, h * 0.15F, -l * 0.075F));
        reaperBox(jaw, "jaw_chin_core", 88, 24,
                -w * 0.18F, -h * 0.005F, -l * 0.22F,
                w * 0.36F, h * 0.13F, l * 0.21F, PartPose.ZERO);
        reaperBox(jaw, "jaw_chin_front", 88, 48,
                -w * 0.13F, -h * 0.02F, -l * 0.34F,
                w * 0.26F, h * 0.10F, l * 0.14F, PartPose.ZERO);
        reaperBox(jaw, "jaw_left_plate", 88, 64,
                -w * 0.25F, -h * 0.005F, -l * 0.16F,
                w * 0.12F, h * 0.16F, l * 0.19F, PartPose.ZERO);
        reaperBox(jaw, "jaw_right_plate", 88, 64,
                w * 0.13F, -h * 0.005F, -l * 0.16F,
                w * 0.12F, h * 0.16F, l * 0.19F, PartPose.ZERO);
        for (int i = 0; i < 9; i++) {
            float toothX = (i - 4) * w * 0.035F;
            jaw.addOrReplaceChild("lower_tooth_" + i,
                    CubeListBuilder.create().texOffs(112, 16)
                            .addBox(-0.4F, -0.55F, -0.13F, 0.8F, 1.25F, 0.8F),
                    PartPose.offset(toothX, -h * 0.015F, -l * 0.24F));
            head.addOrReplaceChild("upper_tooth_" + i,
                    CubeListBuilder.create().texOffs(112, 16)
                            .addBox(-0.4F, -0.65F, -0.13F, 0.8F, 1.25F, 0.8F),
                    PartPose.offset(toothX, h * 0.095F, -l * 0.30F));
        }

        // Four large red forward horns / jaw tendrils, two upper and two lower.
        for (int i = 0; i < 4; i++) {
            int side = (i % 2 == 0) ? -1 : 1;
            int row = i / 2;
            float y = row == 0 ? -h * 0.055F : h * 0.16F;
            float hornLength = l * (row == 0 ? 0.28F : 0.24F);
            PartDefinition horn = head.addOrReplaceChild("reaper_mandible_" + i,
                    CubeListBuilder.create(), PartPose.offsetAndRotation(
                            side * w * 0.20F, y, -l * 0.10F,
                            row == 0 ? -0.04F : 0.12F,
                            side * (row == 0 ? -0.22F : 0.25F),
                            side * (row == 0 ? 0.25F : 0.52F)));
            reaperBox(horn, "horn_root_" + i, 0, 104,
                    side < 0 ? -w * 0.045F : 0.0F, -0.85F, -hornLength * 0.24F,
                    w * 0.09F, 1.7F, hornLength * 0.42F, PartPose.ZERO);
            reaperBox(horn, "horn_middle_" + i, 32, 104,
                    side < 0 ? -w * 0.032F : 0.0F, -0.62F, -hornLength * 0.58F,
                    w * 0.064F, 1.24F, hornLength * 0.38F, PartPose.ZERO);
            reaperBox(horn, "horn_tip_" + i, 48, 104,
                    side < 0 ? -w * 0.018F : 0.0F, -0.40F, -hornLength * 0.88F,
                    w * 0.036F, 0.8F, hornLength * 0.22F, PartPose.ZERO);
        }

        // The red cranial crest sweeps back from the crown.
        PartDefinition headCrest = head.addOrReplaceChild("reaper_head_crest",
                CubeListBuilder.create(), PartPose.offset(0.0F, -h * 0.28F, -l * 0.02F));
        reaperBox(headCrest, "head_crest_root", 0, 104,
                -w * 0.055F, -h * 0.12F, -l * 0.05F,
                w * 0.11F, h * 0.25F, l * 0.20F, PartPose.ZERO);
        reaperBox(headCrest, "head_crest_middle", 32, 104,
                -w * 0.038F, -h * 0.22F, l * 0.08F,
                w * 0.076F, h * 0.22F, l * 0.23F, PartPose.offsetAndRotation(0, 0, 0, -0.08F, 0, 0.02F));
        reaperBox(headCrest, "head_crest_tip", 48, 104,
                -w * 0.018F, -h * 0.37F, l * 0.28F,
                w * 0.036F, h * 0.18F, l * 0.18F, PartPose.ZERO);

        // Two long red fins on the underside, extending backward on each side.
        PartDefinition ventralLeft = body.addOrReplaceChild("reaper_ventral_fin_left",
                CubeListBuilder.create(), PartPose.offsetAndRotation(
                        -w * 0.17F, h * 0.27F, -l * 0.01F, 0.10F, -0.08F, -0.20F));
        PartDefinition ventralRight = body.addOrReplaceChild("reaper_ventral_fin_right",
                CubeListBuilder.create(), PartPose.offsetAndRotation(
                        w * 0.17F, h * 0.27F, -l * 0.01F, -0.10F, 0.08F, 0.20F));
        for (int i = 0; i < 2; i++) {
            PartDefinition fin = i == 0 ? ventralLeft : ventralRight;
            float side = i == 0 ? -1.0F : 1.0F;
            reaperBox(fin, "ventral_fin_root_" + i, 0, 104,
                    side < 0 ? -w * 0.06F : 0.0F, -0.45F, 0.0F,
                    w * 0.12F, 0.9F, l * 0.22F, PartPose.ZERO);
            reaperBox(fin, "ventral_fin_mid_" + i, 32, 104,
                    side < 0 ? -w * 0.045F : w * 0.015F, -0.34F, l * 0.17F,
                    w * 0.09F, 0.68F, l * 0.27F, PartPose.ZERO);
            reaperBox(fin, "ventral_fin_tip_" + i, 48, 104,
                    side < 0 ? -w * 0.022F : w * 0.012F, -0.22F, l * 0.40F,
                    w * 0.044F, 0.44F, l * 0.20F, PartPose.ZERO);
        }

        // Nine narrow dorsal blades form a red spine, tapering at both ends.
        PartDefinition dorsal = body.addOrReplaceChild("dorsal",
                CubeListBuilder.create(), PartPose.ZERO);
        for (int i = 0; i < 11; i++) {
            float z = -l * 0.37F + i * l * 0.095F;
            float height = h * (i < 2 ? 0.34F : i < 5 ? 0.26F : i < 8 ? 0.17F : 0.10F);
            float thickness = i < 2 ? 0.62F : 0.46F;
            PartDefinition blade = dorsal.addOrReplaceChild("reaper_red_dorsal_" + i,
                    CubeListBuilder.create(), PartPose.offset(0.0F, -h * 0.34F, z));
            reaperBox(blade, "dorsal_root_" + i, 0, 104,
                    -thickness * 0.50F, -height * 0.12F, -l * 0.07F,
                    thickness, height * 0.50F, l * 0.14F, PartPose.ZERO);
            reaperBox(blade, "dorsal_mid_" + i, 32, 104,
                    -thickness * 0.32F, -height * 0.58F, -l * 0.04F,
                    thickness * 0.64F, height * 0.54F, l * 0.08F, PartPose.ZERO);
            reaperBox(blade, "dorsal_tip_" + i, 48, 104,
                    -thickness * 0.14F, -height, -l * 0.018F,
                    thickness * 0.28F, height * 0.48F, l * 0.036F, PartPose.ZERO);
        }

        // Long, narrow flexible tail.
        PartDefinition tail = body.addOrReplaceChild("tail",
                CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, l * 0.96F));
        reaperBox(tail, "tail_peduncle_base", 0, 40,
                -w * 0.12F, -h * 0.12F, 0.0F,
                w * 0.24F, h * 0.24F, l * 0.32F, PartPose.ZERO);
        reaperBox(tail, "tail_peduncle_mid", 32, 40,
                -w * 0.075F, -h * 0.08F, l * 0.27F,
                w * 0.15F, h * 0.16F, l * 0.34F, PartPose.ZERO);
        reaperBox(tail, "tail_peduncle_tip", 48, 40,
                -w * 0.04F, -h * 0.045F, l * 0.56F,
                w * 0.08F, h * 0.09F, l * 0.30F, PartPose.ZERO);
        reaperBox(tail, "tail_fluke_upper", 0, 104,
                -w * 0.035F, -h * 0.26F, l * 0.75F,
                w * 0.07F, h * 0.38F, l * 0.24F, PartPose.ZERO);
        reaperBox(tail, "tail_fluke_lower", 32, 104,
                -w * 0.035F, h * 0.04F, l * 0.75F,
                w * 0.07F, h * 0.32F, l * 0.24F, PartPose.ZERO);

        // Required model-part names for the common model class.
        body.addOrReplaceChild("crest_left", CubeListBuilder.create(), PartPose.ZERO);
        body.addOrReplaceChild("crest_right", CubeListBuilder.create(), PartPose.ZERO);
        body.addOrReplaceChild("gill_left", CubeListBuilder.create(), PartPose.ZERO);
        body.addOrReplaceChild("gill_right", CubeListBuilder.create(), PartPose.ZERO);
        body.addOrReplaceChild("claw_left", CubeListBuilder.create(), PartPose.ZERO);
        body.addOrReplaceChild("claw_right", CubeListBuilder.create(), PartPose.ZERO);
        for (int i = 0; i < 6; i++) {
            PartDefinition sensor = body.addOrReplaceChild("reaper_sensor_" + i,
                    CubeListBuilder.create(), PartPose.offset(
                            (i % 2 == 0 ? -1.0F : 1.0F) * w * 0.32F,
                            -h * 0.08F + (i / 2) * h * 0.13F,
                            -l * 0.02F + (i / 2) * l * 0.15F));
            reaperBox(sensor, "sensor_base_" + i, 104, 88,
                    (i % 2 == 0 ? -w * 0.07F : 0.0F), -0.45F, -l * 0.035F,
                    w * 0.07F, 0.9F, l * 0.07F, PartPose.ZERO);
            reaperBox(sensor, "sensor_tip_" + i, 112, 88,
                    (i % 2 == 0 ? -w * 0.035F : 0.0F), -0.30F, -l * 0.085F,
                    w * 0.035F, 0.6F, l * 0.06F, PartPose.ZERO);
        }
        for (int i = 0; i < 8; i++) {
            body.addOrReplaceChild("limb_" + i, CubeListBuilder.create(), PartPose.ZERO);
        }
        for (int i = 0; i < 3; i++) {
            body.addOrReplaceChild("segment_" + i, CubeListBuilder.create(),
                    PartPose.offset(0.0F, 0.0F, l * (0.25F + i * 0.23F)));
        }
        return LayerDefinition.create(mesh, 128, 128);
    }

    private static PartDefinition reaperBox(PartDefinition parent, String name, int u, int v,
                                             float x, float y, float z,
                                             float dx, float dy, float dz, PartPose pose) {
        return parent.addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(u, v)
                        .addBox(x, y, z, Math.max(0.5F, dx), Math.max(0.5F, dy), Math.max(0.5F, dz)),
                pose);
    }

    @Override
    public void setupAnim(AquaticFaunaEntity entity, float limbSwing, float limbSwingAmount,
                          float age, float yaw, float pitch) {
        float speed = switch (species.shape()) {
            case FISH, SHARK, RAY -> 0.23F;
            case SERPENT, SQUID -> 0.15F;
            case LEVIATHAN, DRAGON, EMPEROR -> 0.075F;
            default -> 0.12F;
        };
        float phase = age * speed;
        float amplitude = species.aggressive() ? 0.42F : 0.25F;
        body.y = 16 + Mth.sin(phase * 0.7F) * 0.35F;
        body.yRot = Mth.sin(phase) * amplitude * 0.18F;
        head.xRot = Mth.sin(phase * 0.5F) * 0.05F;
        jaw.xRot = species.aggressive() ? (0.08F + Mth.sin(phase * 1.7F) * 0.08F) : 0.025F;
        tail.yRot = Mth.sin(phase) * amplitude;
        tail.xRot = Mth.cos(phase * 0.8F) * 0.04F;
        leftFin.zRot = Mth.sin(phase * 1.2F) * (species.shape() == FaunaSpecies.Shape.RAY ? 0.55F : 0.42F);
        rightFin.zRot = -leftFin.zRot;
        dorsal.zRot = Mth.sin(phase * 0.5F) * 0.035F;
        gillLeft.xRot = Mth.sin(phase * 1.4F) * 0.08F;
        gillRight.xRot = -gillLeft.xRot;
        crestLeft.zRot = Mth.sin(phase * 0.8F) * 0.04F;
        crestRight.zRot = -crestLeft.zRot;
        clawLeft.xRot = Mth.sin(phase * 0.9F) * (species.shape() == FaunaSpecies.Shape.SQUID ? 0.3F : 0.04F);
        clawRight.xRot = -clawLeft.xRot;

        for (int i = 0; i < limbs.size(); i++) {
            ModelPart limb = limbs.get(i);
            limb.xRot = Mth.sin(phase + i * 0.7F)
                    * (species.shape() == FaunaSpecies.Shape.SQUID ? 0.32F : 0.18F);
            limb.zRot = Mth.cos(phase + i * 0.7F) * 0.12F * (i % 2 == 0 ? 1 : -1);
        }
        for (int i = 0; i < segments.size(); i++) {
            segments.get(i).yRot = Mth.sin(phase - i * 0.65F) * 0.08F;
        }
        if (species == FaunaSpecies.REAPER_LEVIATHAN) {
            byte state = entity.reaperAnimationState();
            for (int i = 0; i < hunterFeelers.size(); i++) {
                ModelPart feeler = hunterFeelers.get(i);
                float side = (i % 2 == 0) ? -1.0F : 1.0F;
                float wave = Mth.sin(phase * 0.8F + i * 0.7F) * 0.08F;
                feeler.xRot = 0.12F + wave + (state == 2 ? 0.18F : 0.0F);
                feeler.yRot = side * (0.08F + wave + (state == 1 ? 0.07F : 0.0F));
                feeler.zRot = side * (0.05F + wave * 0.5F);
            }
            head.xRot = Mth.sin(phase * 0.45F) * 0.045F + (state == 2 ? 0.12F : 0.0F);
            jaw.xRot = state == 2 ? 0.32F : 0.06F + Mth.sin(phase * 1.2F) * 0.035F;
            tail.yRot = Mth.sin(phase * 0.85F) * 0.48F;
            leftFin.zRot = 0.08F + Mth.sin(phase * 0.72F) * 0.24F;
            rightFin.zRot = -leftFin.zRot;
            dorsal.zRot = Mth.sin(phase * 0.52F) * 0.035F;
            for (int i = 0; i < reaperVentralFins.size(); i++) {
                ModelPart ventralFin = reaperVentralFins.get(i);
                float side = i == 0 ? -1.0F : 1.0F;
                ventralFin.yRot = side * (0.06F + Mth.sin(phase * 0.65F + i) * 0.10F);
                ventralFin.zRot = side * (0.18F + Mth.sin(phase * 0.90F + i) * 0.09F);
                ventralFin.xRot = Mth.sin(phase * 0.55F + i) * 0.045F;
            }
            for (int i = 0; i < reaperMandibles.size(); i++) {
                ModelPart mandible = reaperMandibles.get(i);
                float side = (i % 2 == 0) ? -1.0F : 1.0F;
                float row = i / 2;
                float motion = Mth.sin(phase * 0.9F + i * 0.65F) * 0.055F;
                mandible.yRot = side * (0.20F + motion + (state == 2 ? 0.12F : 0.0F));
                mandible.zRot = side * ((row == 0 ? 0.25F : 0.44F) + motion);
                mandible.xRot = Mth.sin(phase * 0.7F + i) * 0.035F
                        + (state == 2 ? (row == 0 ? -0.12F : 0.18F) : 0.0F);
            }
            for (int i = 0; i < segments.size(); i++) {
                segments.get(i).yRot = Mth.sin(phase * 0.82F - i * 0.52F) * 0.10F;
            }
        }
    }

    @Override
    public ModelPart root() {
        return root;
    }
}
