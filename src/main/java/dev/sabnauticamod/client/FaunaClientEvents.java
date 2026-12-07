package dev.sabnauticamod.client;

import dev.sabnauticamod.SubnauticaMod;
import dev.sabnauticamod.fauna.FaunaSpecies;
import dev.sabnauticamod.registry.ModEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = SubnauticaMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class FaunaClientEvents {
    private FaunaClientEvents() {
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        for (FaunaSpecies species : FaunaSpecies.values()) {
            event.registerLayerDefinition(AquaticFaunaModel.layer(species),
                    () -> AquaticFaunaModel.createBodyLayer(species));
        }
        event.registerLayerDefinition(SeamothModel.LAYER, SeamothModel::createLayer);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        for (FaunaSpecies species : FaunaSpecies.values()) {
            event.registerEntityRenderer(ModEntities.entityType(species),
                    context -> new AquaticFaunaRenderer(context, species));
        }
        event.registerEntityRenderer(ModEntities.seamothType(), SeamothRenderer::new);
    }
}
