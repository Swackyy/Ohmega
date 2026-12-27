package net.novatores.ohmega.api.common.network.packet.s2c;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.util.codec.OhmegaByteBufCodecs;
import org.jspecify.annotations.NonNull;

import java.util.Optional;

/**
 * Synchronises the provided slots to a client.
 * Contains some additional logic which is bundled into the chosen {@link Action}.
 * Depending on the {@code action}, only specific fields may be required
 * @param entityId the entity holding the slots to synchronise
 * @param action the action to use for applying changes
 * @param data general integer data, usage depends on the given {@code action}
 * @param accessoryType general {@link AccessoryType}, or {@link Optional#empty()} if unneeded for the passed {@code action}
 * @param context information surrounding the slot synchronisation
 */
public record SyncSlotsPacket(int entityId, Action action, int[] data, Optional<AccessoryType> accessoryType, AccessoryContext context) implements
        CustomPacketPayload {
    public static final Type<@NonNull SyncSlotsPacket> TYPE = new Type<>(Ohmega.id("sync_slots"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SyncSlotsPacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, SyncSlotsPacket::entityId,
            Action.STREAM_CODEC, SyncSlotsPacket::action,
            OhmegaByteBufCodecs.VAR_INT_ARRAY, SyncSlotsPacket::data,
            ByteBufCodecs.optional(AccessoryType.STREAM_CODEC), SyncSlotsPacket::accessoryType,
            AccessoryContext.STREAM_CODEC, SyncSlotsPacket::context,
            SyncSlotsPacket::new);

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public enum Action {
        CLEAR,
        CLEAR_ALL,
        DEFAULT,
        INHERIT,
        INSERT,
        REMOVE,
        SET;

        private static final Action[] VALUES = values();

        public static final @NonNull StreamCodec<ByteBuf, Action> STREAM_CODEC = ByteBufCodecs.idMapper(
                ordinal -> VALUES[ordinal],
                Action::ordinal);
    }
}
