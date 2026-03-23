package com.leo.mineguerra.network;

import com.leo.mineguerra.MineGuerra;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record SuperJumpPayload() implements CustomPacketPayload {

    public static final Type<SuperJumpPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MineGuerra.MODID, "super_jump"));

    public static final StreamCodec<FriendlyByteBuf, SuperJumpPayload> STREAM_CODEC =
            StreamCodec.of((buf, val) -> {}, buf -> new SuperJumpPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
