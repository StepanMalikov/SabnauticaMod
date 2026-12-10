package net.stepan.behindyou.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Util;

import net.stepan.behindyou.BehindYouMod;

public final class ScreamerHud {
    private static final Identifier IMAGE = BehindYouMod.id("textures/gui/screamer.png");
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

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level != null && minecraft.player != null) {
            // Play through ClientLevel directly on MASTER so the custom sound is not
            // dependent on the UI sound manager or the ambient/hostile category sliders.
            minecraft.level.playLocalSound(
                    minecraft.player.getX(), minecraft.player.getY(), minecraft.player.getZ(),
                    BehindYouMod.SCREAM, SoundSource.MASTER, 1.0F, 1.0F, false
            );
        }
    }

    public static void render(GuiGraphicsExtractor graphics, DeltaTracker tickCounter) {
        if (Util.getMillis() >= visibleUntil) return;

        int width = graphics.guiWidth();
        int height = graphics.guiHeight();

        // Use normalized UVs to draw the entire original source image over the full screen.
        graphics.blit(IMAGE, 0, 0, width, height, 0.0F, 1.0F, 0.0F, 1.0F);
    }
}
