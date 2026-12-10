package net.stepan.behindyou.client;

import net.minecraft.client.renderer.entity.EntityRenderers;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;

import net.stepan.behindyou.BehindYouMod;
import net.stepan.behindyou.entity.ModEntityTypes;
import net.stepan.behindyou.network.ScreamerPayload;

public final class BehindYouClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(ModEntityTypes.SHADOW, ShadowRenderer::new);
        ClientPlayNetworking.registerGlobalReceiver(ScreamerPayload.TYPE, (payload, context) -> ScreamerHud.trigger());
        HudElementRegistry.addLast(BehindYouMod.id("screamer_overlay"), ScreamerHud::render);
    }
}
