package net.novatores.ohmega.api.common.network.packet.c2s;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;

/**
 * Synchronises the accessory extension's visibility state with the server
 * @param value {@code true} if the extension should be set as being visible, {@code false} otherwise
 */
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
