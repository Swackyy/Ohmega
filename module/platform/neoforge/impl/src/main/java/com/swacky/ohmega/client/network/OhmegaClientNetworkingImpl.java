package com.swacky.ohmega.client.network;

import com.swacky.ohmega.api.client.network.OhmegaClientNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

@SuppressWarnings("unused")
public final class OhmegaClientNetworkingImpl implements OhmegaClientNetworking.Service {
    @Override
    public void sendC2S(CustomPacketPayload packet) {
        ClientPacketListener connection = Minecraft.getInstance().getConnection();

        if (connection != null) {
            connection.send(packet);
        } else {
            throw new NullPointerException("Minecraft#getConnection returned a null pointer");
        }
    }
}
