package net.stepan.behindyou.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

import net.stepan.behindyou.BehindYouMod;

public final class ScreamerHud {
    private static final Identifier IMAGE = BehindYouMod.id("textures/gui/screamer.png");
    private static final int IMAGE_WIDTH = 1280;
    private static final int IMAGE_HEIGHT = 720;
    private static final long SCREAMER_DURATION_MS = 1350L;
    private static final long REPLAY_COOLDOWN_MS = 5000L;

    private static volatile long visibleUntil;
    private static long nextTriggerAt;

    private ScreamerHud() {}

    public static void trigger() {
        long now = Util.getMillis();
        if (now < nextTriggerAt) return;

        nextTriggerAt = now + REPLAY_COOLDOWN_MS;
        visibleUntil = now + SCREAMER_DURATION_MS;
        Minecraft.getInstance().getSoundManager()
                .play(SimpleSoundInstance.forUI(BehindYouMod.SCREAM, 1.0F));
    }

    public static void render(GuiGraphicsExtractor graphics, DeltaTracker tickCounter) {
        if (Util.getMillis() >= visibleUntil) return;

        int screenWidth = graphics.guiWidth();
        int screenHeight = graphics.guiHeight();

        // Draw the complete 16:9 source texture, scaled to the entire GUI.
        graphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE,
                0, 0, 0.0F, 0.0F,
                screenWidth, screenHeight,
                IMAGE_WIDTH, IMAGE_HEIGHT,
                IMAGE_WIDTH, IMAGE_HEIGHT);
    }
}
