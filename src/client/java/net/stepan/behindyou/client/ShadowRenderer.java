package net.stepan.behindyou.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;

import net.stepan.behindyou.BehindYouMod;
import net.stepan.behindyou.entity.ShadowEntity;

public final class ShadowRenderer extends MobRenderer<ShadowEntity, HumanoidRenderState, HumanoidModel<HumanoidRenderState>> {
    private static final Identifier TEXTURE = BehindYouMod.id("textures/entity/shadow.png");

    public ShadowRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanoidModel<>(context.bakeLayer(EntityModelLayers.PLAYER)), 0.0F);
    }

    @Override
    public HumanoidRenderState createRenderState() {
        return new HumanoidRenderState();
    }

    @Override
    public Identifier getTextureLocation(HumanoidRenderState state) {
        return TEXTURE;
    }
}
