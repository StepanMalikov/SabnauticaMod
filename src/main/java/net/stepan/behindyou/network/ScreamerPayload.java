package net.stepan.behindyou.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import net.stepan.behindyou.BehindYouMod;

public record ScreamerPayload() implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<ScreamerPayload> TYPE =
            new CustomPacketPayload.Type<>(BehindYouMod.id("screamer"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ScreamerPayload> CODEC =
            StreamCodec.unit(new ScreamerPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
