package net.novatores.ohmega.api.common.network.packet.s2c;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.util.codec.OhmegaByteBufCodecs;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

import java.util.List;

// todo: forceOnEquip is always true, probably related to the todo fix in AccessoryData
@ApiStatus.Internal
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
