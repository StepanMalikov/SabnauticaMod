package net.stepan.behindyou.client;

import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;

import net.stepan.behindyou.BehindYouMod;
import net.stepan.behindyou.entity.ModEntityTypes;
import net.stepan.behindyou.item.ModItems;
import net.stepan.behindyou.network.ScreamerPayload;
import net.stepan.behindyou.network.SummonBehindPayload;

public final class BehindYouClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(ModEntityTypes.SHADOW, ShadowRenderer::new);
        ClientPlayNetworking.registerGlobalReceiver(ScreamerPayload.TYPE, (payload, context) -> ScreamerHud.trigger());
        HudElementRegistry.addLast(BehindYouMod.id("screamer_overlay"), ScreamerHud::render);

        UseEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            if (!level.isClientSide() || hand != InteractionHand.MAIN_HAND
                    || !(entity instanceof Player) || !player.getMainHandItem().is(ModItems.SUMMONING_CHARM)) {
                return InteractionResult.PASS;
            }
            ClientPlayNetworking.send(new SummonBehindPayload(entity.getId()));
            return InteractionResult.SUCCESS;
        });
    }
}
