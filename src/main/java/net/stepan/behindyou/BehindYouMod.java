package net.stepan.behindyou;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

import net.stepan.behindyou.entity.ModEntityTypes;
import net.stepan.behindyou.item.ModItems;
import net.stepan.behindyou.network.ScreamerPayload;
import net.stepan.behindyou.network.SummonBehindPayload;

public final class BehindYouMod implements ModInitializer {
    public static final String MOD_ID = "behindyou";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final SoundEvent BREATH = SoundEvent.createVariableRangeEvent(id("breath"));
    public static final SoundEvent SCREAM = SoundEvent.createVariableRangeEvent(id("scream"));

    @Override
    public void onInitialize() {
        Registry.register(BuiltInRegistries.SOUND_EVENT, id("breath"), BREATH);
        Registry.register(BuiltInRegistries.SOUND_EVENT, id("scream"), SCREAM);
        PayloadTypeRegistry.clientboundPlay().register(ScreamerPayload.TYPE, ScreamerPayload.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(SummonBehindPayload.TYPE, SummonBehindPayload.CODEC);
        ModEntityTypes.initialize();
        ModItems.initialize();
        HorrorController.initialize();
        LOGGER.info("Behind You loaded. Keep building. Something is watching.");
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
