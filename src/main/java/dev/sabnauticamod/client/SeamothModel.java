package dev.sabnauticamod.client;

import dev.sabnauticamod.SubnauticaMod;
import dev.sabnauticamod.vehicle.SeamothEntity;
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

/**
 * Dedicated Seamoth rig: tapered nose, raised transparent canopy, swept side
 * foils, twin rear thrusters, lateral upgrade housing and front lamps.
 * Model units are authored around the game's roughly 3 x 1.5 x 1 m silhouette.
 */
public final class SeamothModel extends HierarchicalModel<SeamothEntity> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(SubnauticaMod.MOD_ID, "seamoth"), "main");

    private final ModelPart root;
    private final ModelPart canopy;
    private final ModelPart leftFoil;
    private final ModelPart rightFoil;
    private final ModelPart leftThruster;
    private final ModelPart rightThruster;

    public SeamothModel(ModelPart root) {
        this.root = root;
        this.canopy = root.getChild("canopy");
        this.leftFoil = root.getChild("left_foil");
        this.rightFoil = root.getChild("right_foil");
        this.leftThruster = root.getChild("left_thruster");
        this.rightThruster = root.getChild("right_thruster");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Main white pressure hull, pointed forward end and dark underside keel.
        root.addOrReplaceChild("hull",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-7.0F, -5.0F, -20.0F, 14.0F, 10.0F, 39.0F)
                        .texOffs(0, 54).addBox(-5.0F, -3.0F, -28.0F, 10.0F, 7.0F, 12.0F)
                        .texOffs(0, 78).addBox(-5.0F, 3.0F, -15.0F, 10.0F, 3.0F, 29.0F)
                        .texOffs(48, 0).addBox(-8.0F, -2.0F, -10.0F, 16.0F, 5.0F, 20.0F),
                PartPose.ZERO);

        // Raised aqua cockpit dome with a dark rim and rear spine.
        root.addOrReplaceChild("canopy",
                CubeListBuilder.create()
                        .texOffs(72, 0).addBox(-5.0F, -10.0F, -13.0F, 10.0F, 8.0F, 21.0F)
                        .texOffs(72, 34).addBox(-6.0F, -7.0F, -14.0F, 12.0F, 2.0F, 22.0F)
                        .texOffs(72, 62).addBox(-4.0F, -11.0F, -5.0F, 8.0F, 2.0F, 10.0F),
                PartPose.ZERO);

        // Short, swept stabilizer foils on both sides.
        root.addOrReplaceChild("left_foil",
                CubeListBuilder.create()
                        .texOffs(0, 96).addBox(-21.0F, -1.0F, -2.0F, 15.0F, 3.0F, 18.0F)
                        .texOffs(0, 118).addBox(-23.0F, 0.0F, 7.0F, 7.0F, 2.0F, 8.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("right_foil",
                CubeListBuilder.create().mirror()
                        .texOffs(0, 96).addBox(6.0F, -1.0F, -2.0F, 15.0F, 3.0F, 18.0F)
                        .texOffs(0, 118).addBox(16.0F, 0.0F, 7.0F, 7.0F, 2.0F, 8.0F).mirror(false),
                PartPose.ZERO);

        // Twin rear propulsion pods, bright exhaust rings and side upgrade panel.
        root.addOrReplaceChild("left_thruster",
                CubeListBuilder.create()
                        .texOffs(48, 90).addBox(-8.0F, -2.5F, 12.0F, 5.0F, 5.0F, 11.0F)
                        .texOffs(80, 90).addBox(-7.0F, -1.5F, 21.0F, 3.0F, 3.0F, 2.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("right_thruster",
                CubeListBuilder.create().mirror()
                        .texOffs(48, 90).addBox(3.0F, -2.5F, 12.0F, 5.0F, 5.0F, 11.0F)
                        .texOffs(80, 90).addBox(4.0F, -1.5F, 21.0F, 3.0F, 3.0F, 2.0F).mirror(false),
                PartPose.ZERO);

        root.addOrReplaceChild("upgrade_panel",
                CubeListBuilder.create().texOffs(96, 96)
                        .addBox(7.0F, -3.0F, -2.0F, 2.0F, 6.0F, 11.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("front_lights",
                CubeListBuilder.create().texOffs(104, 0)
                        .addBox(-5.0F, -1.5F, -28.5F, 3.0F, 3.0F, 1.0F)
                        .addBox(2.0F, -1.5F, -28.5F, 3.0F, 3.0F, 1.0F),
                PartPose.ZERO);

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(SeamothEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float idle = Mth.sin(ageInTicks * 0.075F);
        canopy.y = -0.15F + idle * 0.15F;
        leftFoil.zRot = idle * 0.018F;
        rightFoil.zRot = -leftFoil.zRot;
        leftThruster.yRot = Mth.sin(ageInTicks * 0.12F) * 0.025F;
        rightThruster.yRot = -leftThruster.yRot;
    }

    @Override
    public ModelPart root() {
        return root;
    }
}
