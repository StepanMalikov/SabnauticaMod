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
    private static LayerDefinition createReaperBodyLayer(MeshDefinition mesh, float w, float h, float l) {
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create(), PartPose.offset(0.0F, 16.0F, 0.0F));

        // Front shoulder, barrel and narrowing rear trunk form a fish-like profile.
        reaperBox(body, "reaper_front_trunk", 0, 0,
                -w * 0.34F, -h * 0.32F, -l * 0.34F,
                w * 0.68F, h * 0.64F, l * 0.60F, PartPose.ZERO);
        reaperBox(body, "reaper_mid_trunk", 0, 20,
                -w * 0.29F, -h * 0.27F, l * 0.18F,
                w * 0.58F, h * 0.54F, l * 0.38F, PartPose.ZERO);
        reaperBox(body, "reaper_rear_trunk", 0, 40,
                -w * 0.19F, -h * 0.18F, l * 0.48F,
                w * 0.38F, h * 0.36F, l * 0.34F, PartPose.ZERO);
        reaperBox(body, "reaper_tail_root", 40, 0,
                -w * 0.105F, -h * 0.105F, l * 0.72F,
                w * 0.21F, h * 0.21F, l * 0.42F, PartPose.ZERO);

        // A separate light ventral surface gives the body a clear two-tone read.
        reaperBox(body, "reaper_ventral_keel", 0, 60,
                -w * 0.235F, h * 0.19F, -l * 0.22F,
                w * 0.47F, h * 0.11F, l * 0.73F, PartPose.ZERO);

        PartDefinition head = body.addOrReplaceChild("head",
                CubeListBuilder.create(), PartPose.offset(0.0F, -h * 0.025F, -l * 0.43F));
        reaperBox(head, "reaper_skull", 64, 0,
                -w * 0.285F, -h * 0.25F, -l * 0.14F,
                w * 0.57F, h * 0.50F, l * 0.24F, PartPose.ZERO);
        reaperBox(head, "reaper_upper_muzzle", 64, 24,
                -w * 0.205F, -h * 0.145F, -l * 0.30F,
                w * 0.41F, h * 0.25F, l * 0.20F, PartPose.ZERO);
        reaperBox(head, "reaper_lower_muzzle", 64, 44,
                -w * 0.18F, h * 0.055F, -l * 0.28F,
                w * 0.36F, h * 0.16F, l * 0.18F, PartPose.ZERO);

        // Dark eye sockets and bright irises sit on the two sides of the head.
        for (int side : new int[]{-1, 1}) {
            float eyeX = side * w * 0.255F;
            reaperBox(head, "reaper_eye_socket_" + side, 104, 0,
                    eyeX - 1.0F, -h * 0.075F, -l * 0.105F,
                    2.0F, 2.0F, 1.4F, PartPose.ZERO);
            reaperBox(head, "reaper_eye_glint_" + side, 112, 0,
                    eyeX - 0.38F, -h * 0.055F, -l * 0.112F,
                    0.76F, 0.76F, 0.55F, PartPose.ZERO);
        }

        PartDefinition jaw = head.addOrReplaceChild("jaw",
                CubeListBuilder.create().texOffs(88, 24)
                        .addBox(-w * 0.18F, 0.0F, -l * 0.19F,
                                w * 0.36F, h * 0.12F, l * 0.19F),
                PartPose.offset(0.0F, h * 0.14F, -l * 0.055F));
        for (int i = 0; i < 7; i++) {
            float toothX = (i - 3) * w * 0.045F;
            jaw.addOrReplaceChild("reaper_lower_tooth_" + i,
                    CubeListBuilder.create().texOffs(112, 16)
                            .addBox(-0.45F, -0.65F, -0.16F, 0.9F, 1.35F, 0.9F),
                    PartPose.offset(toothX, 0.0F, -l * 0.13F));
            head.addOrReplaceChild("reaper_upper_tooth_" + i,
                    CubeListBuilder.create().texOffs(112, 16)
                            .addBox(-0.45F, -0.65F, -0.16F, 0.9F, 1.35F, 0.9F),
                    PartPose.offset(toothX, h * 0.105F, -l * 0.25F));
        }

        // Four independent jaw tendrils flare outward from the front of the skull.
        for (int i = 0; i < 4; i++) {
            int side = (i % 2 == 0) ? -1 : 1;
            int row = i / 2;
            float y = row == 0 ? -h * 0.005F : h * 0.12F;
            float length = l * (row == 0 ? 0.22F : 0.18F);
            float roll = side * (row == 0 ? 0.28F : 0.48F);
            float yaw = side * (row == 0 ? -0.24F : 0.32F);
            PartDefinition mandible = head.addOrReplaceChild("reaper_mandible_" + i,
                    CubeListBuilder.create().texOffs(0, 88)
                            .addBox(-w * 0.055F, -0.9F, -length,
                                    w * 0.11F, 1.8F, length),
                    PartPose.offset(side * w * 0.17F, y, -l * 0.06F)
                            .withRotation(0.0F, yaw, roll));
            mandible.addOrReplaceChild("reaper_mandible_tip",
                    CubeListBuilder.create().texOffs(24, 88)
                            .addBox(-w * 0.035F, -0.65F, -length * 0.18F,
                                    w * 0.07F, 1.3F, length * 0.20F),
                    PartPose.offset(0.0F, 0.0F, -length * 0.82F));
        }

        // Long, narrow paired pectoral fins. Their broad bases taper into tips.
        PartDefinition leftFin = body.addOrReplaceChild("left_fin",
                CubeListBuilder.create(), PartPose.offset(w * 0.26F, h * 0.08F, -l * 0.10F));
        reaperBox(leftFin, "reaper_pectoral_base_l", 32, 88,
                0.0F, -0.7F, -l * 0.11F, w * 0.35F, 1.4F, l * 0.28F,
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.02F, 0.0F, 0.08F));
        reaperBox(leftFin, "reaper_pectoral_tip_l", 48, 88,
                w * 0.27F, -0.45F, -l * 0.01F, w * 0.18F, 0.9F, l * 0.18F,
                PartPose.offsetAndRotation(w * 0.05F, 0.0F, 0.0F, 0.0F, 0.12F, 0.10F));
        PartDefinition rightFin = body.addOrReplaceChild("right_fin",
                CubeListBuilder.create(), PartPose.offset(-w * 0.26F, h * 0.08F, -l * 0.10F));
        reaperBox(rightFin, "reaper_pectoral_base_r", 32, 88,
                -w * 0.35F, -0.7F, -l * 0.11F, w * 0.35F, 1.4F, l * 0.28F,
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.02F, 0.0F, -0.08F));
        reaperBox(rightFin, "reaper_pectoral_tip_r", 48, 88,
                -w * 0.45F, -0.45F, -l * 0.01F, w * 0.18F, 0.9F, l * 0.18F,
                PartPose.offsetAndRotation(-w * 0.05F, 0.0F, 0.0F, 0.0F, -0.12F, -0.10F));

        // Rear stabilisers and tail fork are kept separate from the flexible tail.
        PartDefinition tail = body.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(56, 64)
                        .addBox(-w * 0.085F, -h * 0.08F, 0.0F,
                                w * 0.17F, h * 0.16F, l * 0.42F),
                PartPose.offset(0.0F, 0.0F, l * 0.98F));
        reaperBox(tail, "reaper_tail_fluke_upper", 80, 64,
                -w * 0.07F, -h * 0.22F, l * 0.29F,
                w * 0.14F, h * 0.38F, l * 0.13F, PartPose.ZERO);
        reaperBox(tail, "reaper_tail_fluke_lower", 96, 64,
                -w * 0.07F, -h * 0.16F, l * 0.29F,
                w * 0.14F, h * 0.34F, l * 0.13F, PartPose.ZERO);

        PartDefinition dorsal = body.addOrReplaceChild("dorsal",
                CubeListBuilder.create(), PartPose.ZERO);
        for (int i = 0; i < 7; i++) {
            float z = -l * 0.34F + i * l * 0.13F;
            float height = h * (i < 2 ? 0.60F : i < 4 ? 0.40F : 0.18F);
            float thickness = i < 2 ? 2.4F : 1.5F;
            reaperBox(dorsal, "reaper_red_dorsal_" + i, 0, 108,
                    -thickness * 0.5F, -h * 0.29F - height, z,
                    thickness, height, l * 0.115F,
                    PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F,
                            (i - 3) * 0.018F, (i < 2 ? -0.10F : 0.04F)));
        }

        // Secondary ventral and tail fins keep the silhouette from reading as a box.
        PartDefinition crestLeft = body.addOrReplaceChild("crest_left",
                CubeListBuilder.create().texOffs(32, 108)
                        .addBox(0.0F, 0.0F, 0.0F, w * 0.17F, 1.2F, l * 0.12F),
                PartPose.offset(w * 0.19F, h * 0.17F, l * 0.44F));
        PartDefinition crestRight = body.addOrReplaceChild("crest_right",
                CubeListBuilder.create().texOffs(32, 108).mirror()
                        .addBox(-w * 0.17F, 0.0F, 0.0F, w * 0.17F, 1.2F, l * 0.12F).mirror(false),
                PartPose.offset(-w * 0.19F, h * 0.17F, l * 0.44F));
        PartDefinition gillLeft = body.addOrReplaceChild("gill_left",
                CubeListBuilder.create().texOffs(80, 96)
                        .addBox(0.0F, -h * 0.10F, -0.7F, w * 0.025F, h * 0.20F, 1.4F),
                PartPose.offset(w * 0.30F, 0.0F, -l * 0.18F));
        PartDefinition gillRight = body.addOrReplaceChild("gill_right",
                CubeListBuilder.create().texOffs(80, 96).mirror()
                        .addBox(-w * 0.025F, -h * 0.10F, -0.7F, w * 0.025F, h * 0.20F, 1.4F).mirror(false),
                PartPose.offset(-w * 0.30F, 0.0F, -l * 0.18F));
        PartDefinition clawLeft = body.addOrReplaceChild("claw_left",
                CubeListBuilder.create().texOffs(88, 96)
                        .addBox(0.0F, -0.5F, -l * 0.09F, w * 0.10F, 1.0F, l * 0.18F),
                PartPose.offset(w * 0.19F, h * 0.22F, -l * 0.04F));
        PartDefinition clawRight = body.addOrReplaceChild("claw_right",
                CubeListBuilder.create().texOffs(88, 96).mirror()
                        .addBox(-w * 0.10F, -0.5F, -l * 0.09F, w * 0.10F, 1.0F, l * 0.18F).mirror(false),
                PartPose.offset(-w * 0.19F, h * 0.22F, -l * 0.04F));

        // Six subtle sensory ridges sit along the flanks, away from the jaw tendrils.
        for (int i = 0; i < 6; i++) {
            int side = (i % 2 == 0) ? -1 : 1;
            int row = i / 2;
            PartDefinition sensor = body.addOrReplaceChild("reaper_sensor_" + i,
                    CubeListBuilder.create().texOffs(104, 88)
                            .addBox(side > 0 ? 0.0F : -w * 0.09F, -0.45F, -l * 0.045F,
                                    w * 0.09F, 0.9F, l * 0.09F),
                    PartPose.offset(side * w * 0.285F, -h * 0.04F + row * h * 0.12F,
                            -l * 0.02F + row * l * 0.17F));
            sensor.addOrReplaceChild("reaper_sensor_tip",
                    CubeListBuilder.create().texOffs(112, 88)
                            .addBox(-0.4F, -0.35F, -l * 0.055F, 0.8F, 0.7F, l * 0.06F),
                    PartPose.ZERO);
        }

        // These are retained for the shared articulated-model constructor.
        for (int i = 0; i < 8; i++) {
            body.addOrReplaceChild("limb_" + i, CubeListBuilder.create(), PartPose.ZERO);
        }
        for (int i = 0; i < 3; i++) {
            body.addOrReplaceChild("segment_" + i, CubeListBuilder.create(),
                    PartPose.offset(0.0F, 0.0F, l * (0.50F + i * 0.14F)));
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
