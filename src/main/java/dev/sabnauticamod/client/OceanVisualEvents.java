package dev.sabnauticamod.client;

import com.mojang.blaze3d.shaders.FogShape;
import dev.sabnauticamod.SubnauticaMod;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ViewportEvent;

/** Clearer turquoise underwater visuals, restricted to the 4546B dimension. */
@EventBusSubscriber(modid = SubnauticaMod.MOD_ID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class OceanVisualEvents {
    private OceanVisualEvents() {
    }

    private static boolean isSubnauticaDimension() {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft.level != null && minecraft.level.dimension().equals(SubnauticaMod.SUBNAUTICA_LEVEL);
    }

    @SubscribeEvent
    public static void computeFogColor(ViewportEvent.ComputeFogColor event) {
        if (!isSubnauticaDimension() || event.getCamera().getFluidInCamera() != FogType.WATER) return;
        event.setRed(0.43F);
        event.setGreen(0.78F);
        event.setBlue(0.84F);
    }

    @SubscribeEvent
    public static void renderFog(ViewportEvent.RenderFog event) {
        if (!isSubnauticaDimension() || event.getType() != FogType.WATER) return;
        event.setNearPlaneDistance(10.0F);
        event.setFarPlaneDistance(120.0F);
        event.setFogShape(FogShape.SPHERE);
        event.setCanceled(true);
    }
}
