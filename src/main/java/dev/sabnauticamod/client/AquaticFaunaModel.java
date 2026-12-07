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
        }
    }

    @Override
    public ModelPart root() {
        return root;
    }
}
