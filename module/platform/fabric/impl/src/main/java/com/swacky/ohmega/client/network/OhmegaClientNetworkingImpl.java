package com.swacky.ohmega.client.network;

import com.swacky.ohmega.api.client.network.OhmegaClientNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

@SuppressWarnings("unused")
public final class OhmegaClientNetworkingImpl implements OhmegaClientNetworking.Service {
    @Override
    public void sendC2S(CustomPacketPayload packet) {
        ClientPlayNetworking.send(packet);
    }
}
