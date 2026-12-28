package net.novatores.ohmega.api.common.network.packet.s2c;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import org.jspecify.annotations.NonNull;

/**
 * Synchronises the attached accessory data for an entity with a client and sets the client's slots
 * @param entityId the entity of which the accessory data is attached
 * @param data the attached {@link AccessoryData} instance
 * @param startIndex the start index of which to synchronise entries
 */
public record SyncDataPacket(int entityId, AccessoryData data, int startIndex) implements CustomPacketPayload {
    public static final Type<@NonNull SyncDataPacket> TYPE = new Type<>(Ohmega.id("sync_data"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SyncDataPacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, SyncDataPacket::entityId,
            AccessoryData.STREAM_CODEC, SyncDataPacket::data,
            ByteBufCodecs.VAR_INT, SyncDataPacket::startIndex,
            SyncDataPacket::new);

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
