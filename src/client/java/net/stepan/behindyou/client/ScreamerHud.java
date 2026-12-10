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
    private static volatile long visibleUntil;

    private ScreamerHud() {}

    public static void trigger() {
        visibleUntil = Util.getMillis() + 1350L;
        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(BehindYouMod.SCREAM, 1.0F));
    }

    public static void render(GuiGraphicsExtractor graphics, DeltaTracker tickCounter) {
        if (Util.getMillis() >= visibleUntil) return;
        Minecraft minecraft = Minecraft.getInstance();
        int width = minecraft.getWindow().getGuiScaledWidth();
        int height = minecraft.getWindow().getGuiScaledHeight();
        graphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE, 0, 0, 0, 0, width, height, 256, 144);
    }
}
