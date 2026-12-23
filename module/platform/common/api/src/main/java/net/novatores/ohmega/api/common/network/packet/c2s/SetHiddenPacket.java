package net.novatores.ohmega.api.common.network.packet.c2s;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;

/**
 * Synchronises the hidden/visible state of an accessory slot's rendering with the server
 * @param index the index of the slot to synchronise the state for
 * @param value {@code true} if the slot should be set as being hidden, {@code false} otherwise
 */
public record SetHiddenPacket(int index, boolean value) implements CustomPacketPayload {
    public static final Type<@NonNull SetHiddenPacket> TYPE = new Type<>(Ohmega.id("set_hidden"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SetHiddenPacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, SetHiddenPacket::index,
            ByteBufCodecs.BOOL, SetHiddenPacket::value,
            SetHiddenPacket::new);

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
