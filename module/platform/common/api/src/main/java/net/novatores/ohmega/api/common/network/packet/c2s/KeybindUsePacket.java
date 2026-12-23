package net.novatores.ohmega.api.common.network.packet.c2s;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;

/**
 * Synchronises key-bind usage for an accessory to the server
 * @param index slot index corresponding to the used key-bind
 */
public record KeybindUsePacket(int index) implements CustomPacketPayload {
    public static final Type<@NonNull KeybindUsePacket> TYPE = new Type<>(Ohmega.id("keybind_use"));
    public static final StreamCodec<RegistryFriendlyByteBuf, KeybindUsePacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, KeybindUsePacket::index,
            KeybindUsePacket::new);

    @Override
    public @NonNull Type<? extends @NonNull CustomPacketPayload> type() {
        return TYPE;
    }
}
