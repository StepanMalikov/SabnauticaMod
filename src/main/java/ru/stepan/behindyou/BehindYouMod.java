package ru.stepan.behindyou;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.resources.Identifier;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public final class BehindYouMod implements ModInitializer {
    public static final String MOD_ID = "behindyou";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.clientboundPlay().register(ScarePayload.TYPE, ScarePayload.CODEC);
        HorrorController.register();
        LOGGER.info("BEHIND YOU initialized");
    }
}
