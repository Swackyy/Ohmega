package net.novatores.ohmega.api.common.network.packet.s2c;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.item.IAccessory;
import net.novatores.ohmega.api.common.util.codec.OhmegaByteBufCodecs;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * Synchronises the provided {@link ItemStack} indexes to a client
 * @param entityId the entity holding the data to synchronise
 * @param indexes the indexes to synchronise
 * @param stacks the {@link ItemStack}s to synchronise with, matching order with {@code indexes}
 * @param forceOnEquip {@code true} if {@link IAccessory#onEquip(LivingEntity, ItemStack, AccessoryContext)} should always be called,
 *                                 regardless of other information, {@code false} otherwise
 */
// todo: forceOnEquip is always true, probably related to the todo fix in AccessoryData
public record SyncStacksPacket(int entityId, int[] indexes, List<ItemStack> stacks, boolean forceOnEquip) implements CustomPacketPayload {
    public static final Type<@NonNull SyncStacksPacket> TYPE = new Type<>(Ohmega.id("sync_stacks"));
    public static final StreamCodec<RegistryFriendlyByteBuf, SyncStacksPacket> CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, SyncStacksPacket::entityId,
            OhmegaByteBufCodecs.VAR_INT_ARRAY, SyncStacksPacket::indexes,
            ItemStack.OPTIONAL_LIST_STREAM_CODEC, SyncStacksPacket::stacks,
            ByteBufCodecs.BOOL, SyncStacksPacket::forceOnEquip,
            SyncStacksPacket::new);

    @Override
    public @NonNull Type<? extends @NonNull CustomPacketPayload> type() {
        return TYPE;
    }
}
