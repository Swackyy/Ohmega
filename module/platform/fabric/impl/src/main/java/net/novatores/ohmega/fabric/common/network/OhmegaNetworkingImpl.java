package net.novatores.ohmega.fabric.common.network;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.novatores.ohmega.api.common.network.OhmegaNetworking;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaNetworkingImpl implements OhmegaNetworking.Service {
    @Override
    public void sendS2C(@NonNull ServerPlayer receiver, @NonNull CustomPacketPayload packet) {
        ServerPlayNetworking.send(receiver, packet);
    }
}
