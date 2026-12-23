package net.novatores.ohmega.api.common.network.packet.s2c;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.util.codec.OhmegaByteBufCodecs;
import org.jspecify.annotations.NonNull;

/**
 * Synchronises the hidden/visible state of an accessory slot's rendering with a client
 * @param entityId the entity of which the hidden state should be synchronised
 * @param indexes the indexes to synchronise
 * @param values the {@code boolean} states to synchronise the values with, matching order with {@code indexes}
 */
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
