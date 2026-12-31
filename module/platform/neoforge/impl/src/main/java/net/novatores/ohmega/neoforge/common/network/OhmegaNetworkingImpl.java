package net.novatores.ohmega.neoforge.common.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.novatores.ohmega.api.common.network.OhmegaNetworking;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaNetworkingImpl implements OhmegaNetworking.Service {
    @Override
    public void sendS2C(@NonNull ServerPlayer receiver, @NonNull CustomPacketPayload packet) {
        PacketDistributor.sendToPlayer(receiver, packet);
    }
}
