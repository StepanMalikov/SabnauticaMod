package dev.sabnauticamod.client;
import dev.sabnauticamod.SubnauticaMod;
import dev.sabnauticamod.fauna.FaunaSpecies;
import dev.sabnauticamod.registry.ModEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
@EventBusSubscriber(modid=SubnauticaMod.MOD_ID,bus=EventBusSubscriber.Bus.MOD,value=Dist.CLIENT)
public final class FaunaClientEvents{
    private FaunaClientEvents(){}
    @SubscribeEvent public static void layers(EntityRenderersEvent.RegisterLayerDefinitions e){for(FaunaSpecies s:FaunaSpecies.values())e.registerLayerDefinition(AquaticFaunaModel.layer(s),()->AquaticFaunaModel.createBodyLayer(s));}
    @SubscribeEvent public static void renderers(EntityRenderersEvent.RegisterRenderers e){for(FaunaSpecies s:FaunaSpecies.values())e.registerEntityRenderer(ModEntities.entityType(s),c->new AquaticFaunaRenderer(c,s));}
}
