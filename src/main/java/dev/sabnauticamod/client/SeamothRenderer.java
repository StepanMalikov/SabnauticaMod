package dev.sabnauticamod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.sabnauticamod.vehicle.SeamothEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

/** Dedicated translucent-hull renderer for the Seamoth vehicle. */
public final class SeamothRenderer extends EntityRenderer<SeamothEntity> {
    private final SeamothModel model;

    public SeamothRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new SeamothModel(context.bakeLayer(SeamothModel.LAYER));
        this.shadowRadius = 0.75F;
    }

    @Override
    public void render(SeamothEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.translate(0.0D, 0.05D, 0.0D);
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entity.getYRot()));
        poseStack.mulPose(Axis.XP.rotationDegrees(entity.getXRot()));

        model.setupAnim(entity, 0.0F, 0.0F, entity.tickCount + partialTick,
                entity.getYRot(), entity.getXRot());
        VertexConsumer vertices = buffer.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(entity)));
        model.renderToBuffer(poseStack, vertices, packedLight, OverlayTexture.NO_OVERLAY, 0xFFFFFFFF);
        poseStack.popPose();

        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(SeamothEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("sabnauticamod", "textures/entity/seamoth.png");
    }
}
