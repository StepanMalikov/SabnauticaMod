package net.stepan.behindyou.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import net.stepan.behindyou.BehindYouMod;

public record SummonBehindPayload(int targetEntityId) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<SummonBehindPayload> TYPE =
            new CustomPacketPayload.Type<>(BehindYouMod.id("summon_behind"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SummonBehindPayload> CODEC =
            StreamCodec.composite(ByteBufCodecs.VAR_INT, SummonBehindPayload::targetEntityId, SummonBehindPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
