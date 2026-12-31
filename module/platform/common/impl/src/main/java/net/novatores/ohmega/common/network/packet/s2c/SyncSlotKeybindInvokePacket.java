
package net.novatores.ohmega.common.network.packet.s2c;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;

public record SyncSlotKeybindInvokePacket(int entityId, int index, boolean down) implements CustomPacketPayload {
    public static final Type<@NonNull SyncSlotKeybindInvokePacket> TYPE = new Type<>(Ohmega.id("sync_slot_keybind_invoke"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SyncSlotKeybindInvokePacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, SyncSlotKeybindInvokePacket::entityId,
            ByteBufCodecs.VAR_INT, SyncSlotKeybindInvokePacket::index,
            ByteBufCodecs.BOOL, SyncSlotKeybindInvokePacket::down,
            SyncSlotKeybindInvokePacket::new);

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
