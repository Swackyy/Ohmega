package net.novatores.ohmega.api.common.network.packet.s2c;

import io.netty.buffer.Unpooled;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.accessorytype.AccessoryTypeManager;
import org.jspecify.annotations.NonNull;

/**
 * Synchronises the registered {@link AccessoryType}s with a client.
 * <p>
 * There are some obvious shenanigans going on here, please ignore them
 * @param data raw {@code byte} encoded data of the accessory types to synchronise
 */
public record SyncTypesPacket(byte[] data) implements CustomPacketPayload {
    public static final Type<@NonNull SyncTypesPacket> TYPE = new Type<>(Ohmega.id("sync_types"));
    public static final StreamCodec<FriendlyByteBuf, SyncTypesPacket> CODEC = CustomPacketPayload.codec(
            (packet, buf) -> buf.writeByteArray(packet.data),
            buf -> new SyncTypesPacket(buf.readByteArray())
    );

    public SyncTypesPacket(RegistryAccess lookup) {
        RegistryFriendlyByteBuf buf = new RegistryFriendlyByteBuf(Unpooled.buffer(), lookup);

        AccessoryType.LIST_INITIALISER_STREAM_CODEC.encode(buf, AccessoryTypeManager.getTypes());

        byte[] data = new byte[buf.readableBytes()];

        buf.readBytes(data);
        this(data);
    }

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
