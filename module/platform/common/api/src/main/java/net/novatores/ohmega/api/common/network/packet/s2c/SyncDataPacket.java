package net.novatores.ohmega.api.common.network.packet.s2c;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

@ApiStatus.Internal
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
