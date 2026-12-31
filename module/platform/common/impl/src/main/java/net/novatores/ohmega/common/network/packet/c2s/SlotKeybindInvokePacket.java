package net.novatores.ohmega.common.network.packet.c2s;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;

public record SlotKeybindInvokePacket(int index, boolean down) implements CustomPacketPayload {
    public static final Type<@NonNull SlotKeybindInvokePacket> TYPE = new Type<>(Ohmega.id("slot_keybind_invoke"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SlotKeybindInvokePacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, SlotKeybindInvokePacket::index,
            ByteBufCodecs.BOOL, SlotKeybindInvokePacket::down,
            SlotKeybindInvokePacket::new);

    @Override
    public @NonNull Type<? extends @NonNull CustomPacketPayload> type() {
        return TYPE;
    }
}
