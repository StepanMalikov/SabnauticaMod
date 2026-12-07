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
 * Low-poly Seamoth vehicle rig guided by the original vehicle's silhouette:
 * a compact rounded one-seat pressure pod, raised aqua canopy, swept stabilizer
 * foils, twin aft propulsion nacelles, nose lamps and a starboard equipment bay.
 * The model targets an approximately 3 x 1.5 x 1 m envelope.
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

        // The hull is built in stepped cross-sections to avoid a rectangular boat silhouette.
        root.addOrReplaceChild("hull",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-6.0F, -3.0F, -16.0F, 12.0F, 7.0F, 30.0F)
                        .texOffs(0, 40).addBox(-8.0F, -2.0F, -12.0F, 16.0F, 6.0F, 22.0F)
                        .texOffs(0, 72).addBox(-5.0F, 3.0F, -10.0F, 10.0F, 3.0F, 23.0F)
                        // Rounded-in nose taper.
                        .texOffs(64, 0).addBox(-5.0F, -2.0F, -23.0F, 10.0F, 6.0F, 9.0F)
                        .texOffs(64, 18).addBox(-3.5F, -1.0F, -26.0F, 7.0F, 4.0F, 4.0F)
                        // Lower keel and side armour lips.
                        .texOffs(64, 34).addBox(-4.0F, 5.0F, -7.0F, 8.0F, 2.0F, 20.0F)
                        .texOffs(64, 58).addBox(-8.5F, -1.0F, -8.0F, 1.5F, 4.0F, 17.0F)
                        .texOffs(64, 58).addBox(7.0F, -1.0F, -8.0F, 1.5F, 4.0F, 17.0F),
                PartPose.ZERO);

        // Raised single-pilot cockpit: dark protective rim, curved stepped glass and rear spine.
        root.addOrReplaceChild("canopy",
                CubeListBuilder.create()
                        .texOffs(0, 96).addBox(-6.0F, -8.0F, -13.0F, 12.0F, 5.0F, 19.0F)
                        .texOffs(64, 82).addBox(-5.0F, -10.0F, -10.0F, 10.0F, 4.0F, 13.0F)
                        .texOffs(64, 102).addBox(-4.0F, -11.0F, -6.0F, 8.0F, 2.0F, 8.0F)
                        .texOffs(0, 122).addBox(-5.5F, -7.0F, -14.0F, 11.0F, 1.5F, 20.0F),
                PartPose.ZERO);

        // Short swept hydrofoils with reinforced outboard tips.
        root.addOrReplaceChild("left_foil",
                CubeListBuilder.create()
                        .texOffs(0, 24).addBox(-22.0F, -0.5F, -1.0F, 15.0F, 2.0F, 17.0F)
                        .texOffs(32, 24).addBox(-24.0F, 0.0F, 8.0F, 7.0F, 2.0F, 7.0F)
                        .texOffs(32, 34).addBox(-18.0F, -1.0F, 2.0F, 10.0F, 1.0F, 9.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("right_foil",
                CubeListBuilder.create().mirror()
                        .texOffs(0, 24).addBox(7.0F, -0.5F, -1.0F, 15.0F, 2.0F, 17.0F)
                        .texOffs(32, 24).addBox(17.0F, 0.0F, 8.0F, 7.0F, 2.0F, 7.0F)
                        .texOffs(32, 34).addBox(8.0F, -1.0F, 2.0F, 10.0F, 1.0F, 9.0F).mirror(false),
                PartPose.ZERO);

        // Independent aft propulsion pods, mounted outside the passenger hull.
        root.addOrReplaceChild("left_thruster",
                CubeListBuilder.create()
                        .texOffs(88, 0).addBox(-11.0F, -2.5F, 8.0F, 6.0F, 5.0F, 14.0F)
                        .texOffs(88, 20).addBox(-10.0F, -1.5F, 21.0F, 4.0F, 3.0F, 2.0F)
                        .texOffs(88, 28).addBox(-10.0F, -3.5F, 11.0F, 4.0F, 1.0F, 8.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("right_thruster",
                CubeListBuilder.create().mirror()
                        .texOffs(88, 0).addBox(5.0F, -2.5F, 8.0F, 6.0F, 5.0F, 14.0F)
                        .texOffs(88, 20).addBox(6.0F, -1.5F, 21.0F, 4.0F, 3.0F, 2.0F)
                        .texOffs(88, 28).addBox(6.0F, -3.5F, 11.0F, 4.0F, 1.0F, 8.0F).mirror(false),
                PartPose.ZERO);

        // Starboard equipment bay, front running lights and hull warning strips.
        root.addOrReplaceChild("upgrade_panel",
                CubeListBuilder.create()
                        .texOffs(104, 40).addBox(8.0F, -3.0F, -5.0F, 2.0F, 6.0F, 12.0F)
                        .texOffs(104, 60).addBox(9.0F, -1.5F, -2.0F, 1.0F, 3.0F, 6.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("front_lights",
                CubeListBuilder.create().texOffs(104, 80)
                        .addBox(-5.0F, -1.0F, -26.5F, 3.0F, 2.0F, 1.0F)
                        .addBox(2.0F, -1.0F, -26.5F, 3.0F, 2.0F, 1.0F),
                PartPose.ZERO);
        root.addOrReplaceChild("warning_strips",
                CubeListBuilder.create().texOffs(104, 88)
                        .addBox(-7.0F, -2.0F, 0.0F, 1.0F, 1.0F, 7.0F)
                        .addBox(6.0F, -2.0F, 0.0F, 1.0F, 1.0F, 7.0F),
                PartPose.ZERO);

        return LayerDefinition.create(mesh, 128, 128);
    }

    @Override
    public void setupAnim(SeamothEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        float idle = Mth.sin(ageInTicks * 0.075F);
        canopy.y = -0.15F + idle * 0.10F;
        leftFoil.zRot = idle * 0.012F;
        rightFoil.zRot = -leftFoil.zRot;
        leftThruster.yRot = Mth.sin(ageInTicks * 0.12F) * 0.018F;
        rightThruster.yRot = -leftThruster.yRot;
    }

    @Override
    public ModelPart root() {
        return root;
    }
}
