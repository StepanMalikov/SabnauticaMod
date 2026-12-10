package ru.stepan.behindyou;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;

public final class BehindYouClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.addLast(BehindYouMod.id("jumpscare_overlay"), BehindYouClient::extract);

        ClientPlayNetworking.registerGlobalReceiver(ScarePayload.TYPE, (payload, context) ->
                context.client().execute(() -> show(payload.durationTicks()))
        );
    }

    private static long visibleUntil;

    private static void show(int durationTicks) {
        visibleUntil = Util.getMillis() + Math.max(1, durationTicks) * 50L;
    }

    private static void extract(GuiGraphicsExtractor graphics, DeltaTracker tickCounter) {
        if (Util.getMillis() > visibleUntil) {
            return;
        }

        graphics.nextStratum();
        int width = graphics.guiWidth();
        int height = graphics.guiHeight();
        Identifier texture = BehindYouMod.id("textures/gui/jumpscare.png");
        graphics.fill(0, 0, width, height, 0xFF000000);
        graphics.blit(texture, 0, 0, width, height, 0.0F, 1.0F, 0.0F, 1.0F);
    }
}
