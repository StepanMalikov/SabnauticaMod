package dev.sabnauticamod.client;

import com.mojang.blaze3d.shaders.FogShape;
import dev.sabnauticamod.SubnauticaMod;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ViewportEvent;

/** Biome-aware underwater colour and visibility for all 4546B regions. */
@EventBusSubscriber(modid = SubnauticaMod.MOD_ID, bus = EventBusSubscriber.Bus.GAME, value = Dist.CLIENT)
public final class OceanVisualEvents {
    private OceanVisualEvents() {
    }

    private static boolean isSubnauticaDimension() {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft.level != null && minecraft.level.dimension().equals(SubnauticaMod.SUBNAUTICA_LEVEL);
    }

    private static BlockPos cameraBlockPos(Camera camera) {
        var position = camera.getPosition();
        return BlockPos.containing(position.x, position.y, position.z);
    }

    private static String biomePath(Camera camera) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) return "";
        return minecraft.level.getBiome(cameraBlockPos(camera)).unwrapKey()
                .map(key -> key.location().getPath()).orElse("");
    }

    @SubscribeEvent
    public static void computeFogColor(ViewportEvent.ComputeFogColor event) {
        if (!isSubnauticaDimension() || event.getCamera().getFluidInCamera() != FogType.WATER) return;
        Minecraft minecraft = Minecraft.getInstance();
        int color = minecraft.level.getBiome(cameraBlockPos(event.getCamera())).value().getWaterFogColor();
        event.setRed(((color >> 16) & 0xFF) / 255.0F);
        event.setGreen(((color >> 8) & 0xFF) / 255.0F);
        event.setBlue((color & 0xFF) / 255.0F);
    }

    @SubscribeEvent
    public static void renderFog(ViewportEvent.RenderFog event) {
        if (!isSubnauticaDimension() || event.getType() != FogType.WATER) return;
        String biome = biomePath(event.getCamera());
        float farPlane = switch (biome) {
            case "safe_shallows" -> 142.0F;
            case "kelp_forest" -> 72.0F;
            case "kelp_forest_caves" -> 32.0F;
            case "jellyshroom_caves" -> 28.0F;
            case "grassy_plateaus" -> 88.0F;
            case "grassy_plateaus_caves" -> 30.0F;
            case "mushroom_forest", "northeastern_mushroom_forest" -> 68.0F;
            case "mushroom_forest_caves" -> 26.0F;
            case "sparse_reef", "crag_field" -> 92.0F;
            case "grand_reef" -> 64.0F;
            case "grand_reef_caves" -> 28.0F;
            case "deep_grand_reef" -> 42.0F;
            case "deep_sparse_reef" -> 50.0F;
            case "dunes" -> 112.0F;
            case "dunes_caves" -> 24.0F;
            case "crash_zone" -> 86.0F;
            case "crash_zone_mesas" -> 78.0F;
            case "bulb_zone" -> 60.0F;
            case "bulb_zone_caves" -> 25.0F;
            case "mountains", "mountain_island" -> 56.0F;
            case "mountains_caves" -> 26.0F;
            case "underwater_islands" -> 62.0F;
            case "underwater_islands_caves" -> 28.0F;
            case "floating_island" -> 72.0F;
            case "sea_treaders_path" -> 58.0F;
            case "sea_treaders_tunnel_caves" -> 25.0F;
            case "northern_blood_kelp" -> 38.0F;
            case "blood_kelp_trench", "blood_kelp_caves" -> 28.0F;
            case "lost_river" -> 34.0F;
            case "inactive_lava_zone" -> 22.0F;
            case "lava_lakes" -> 16.0F;
            case "crater_edge" -> 24.0F;
            case "safe_shallows_caves" -> 34.0F;
            default -> 76.0F;
        };
        event.setNearPlaneDistance(2.0F);
        event.setFarPlaneDistance(farPlane);
        event.setFogShape(FogShape.SPHERE);
        event.setCanceled(true);
    }
}
