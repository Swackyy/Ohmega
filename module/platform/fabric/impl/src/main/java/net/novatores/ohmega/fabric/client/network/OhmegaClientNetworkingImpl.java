package net.novatores.ohmega.fabric.client.network;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.client.network.OhmegaClientNetworking;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaClientNetworkingImpl implements OhmegaClientNetworking.Service {
    @Override
    public void sendC2S(@NonNull CustomPacketPayload packet) {
        ClientPlayNetworking.send(packet);
    }
}
