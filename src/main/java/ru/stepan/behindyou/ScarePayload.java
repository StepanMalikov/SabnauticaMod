package ru.stepan.behindyou;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record ScarePayload(int durationTicks) implements CustomPacketPayload {
    public static final Type<ScarePayload> TYPE =
            new Type<>(BehindYouMod.id("jumpscare"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ScarePayload> CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.INT,
                    ScarePayload::durationTicks,
                    ScarePayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
