package dev.sabnauticamod.client;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.sabnauticamod.fauna.AquaticFaunaEntity;
import dev.sabnauticamod.fauna.FaunaSpecies;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
public final class AquaticFaunaRenderer extends MobRenderer<AquaticFaunaEntity,AquaticFaunaModel>{
    private final FaunaSpecies species;
    public AquaticFaunaRenderer(EntityRendererProvider.Context c,FaunaSpecies s){super(c,new AquaticFaunaModel(c.bakeLayer(AquaticFaunaModel.layer(s)),s),Math.max(0.25F,s.width()*0.22F));species=s;}
    @Override protected void scale(AquaticFaunaEntity e,PoseStack pose,float partial){float s=species.renderScale();pose.scale(s,s,s);}
    @Override public ResourceLocation getTextureLocation(AquaticFaunaEntity e){return species.texture();}
}
