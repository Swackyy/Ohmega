package net.novatores.ohmega.api.common.network.packet.c2s;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

@ApiStatus.Internal
public record SetExtensionVisiblePacket(boolean value) implements CustomPacketPayload {
    public static final Type<@NonNull SetExtensionVisiblePacket> TYPE = new Type<>(Ohmega.id("set_extension_visible"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SetExtensionVisiblePacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, SetExtensionVisiblePacket::value,
            SetExtensionVisiblePacket::new
    );

    @Override
    public @NonNull Type<? extends @NonNull CustomPacketPayload> type() {
        return TYPE;
    }
}
