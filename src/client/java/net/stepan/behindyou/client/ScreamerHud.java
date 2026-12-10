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
    private static final int IMAGE_WIDTH = 1470;
    private static final int IMAGE_HEIGHT = 1466;
    private static final long SCREAMER_DURATION_MS = 1350L;
    private static final long REPLAY_COOLDOWN_MS = 4500L;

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

        Minecraft minecraft = Minecraft.getInstance();
        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();

        // Preserve the supplied image's square aspect ratio and use its real texture dimensions.
        graphics.fill(0, 0, screenWidth, screenHeight, 0xFF08060D);
        float scale = Math.min(screenWidth / (float) IMAGE_WIDTH, screenHeight / (float) IMAGE_HEIGHT);
        int drawWidth = Math.max(1, Math.round(IMAGE_WIDTH * scale));
        int drawHeight = Math.max(1, Math.round(IMAGE_HEIGHT * scale));
        int x = (screenWidth - drawWidth) / 2;
        int y = (screenHeight - drawHeight) / 2;

        graphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE, x, y, 0, 0,
                drawWidth, drawHeight, IMAGE_WIDTH, IMAGE_HEIGHT);
    }
}
