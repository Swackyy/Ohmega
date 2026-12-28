package net.novatores.ohmega.common.network.packet.s2c;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.util.codec.OhmegaByteBufCodecs;
import org.jspecify.annotations.NonNull;

public record SyncHiddenPacket(int entityId, int[] indexes, boolean[] values) implements CustomPacketPayload {
    public static final Type<@NonNull SyncHiddenPacket> TYPE = new Type<>(Ohmega.id("sync_hidden"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SyncHiddenPacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, SyncHiddenPacket::entityId,
            OhmegaByteBufCodecs.VAR_INT_ARRAY, SyncHiddenPacket::indexes,
            OhmegaByteBufCodecs.BOOLEAN_ARRAY, SyncHiddenPacket::values,
            SyncHiddenPacket::new);

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
