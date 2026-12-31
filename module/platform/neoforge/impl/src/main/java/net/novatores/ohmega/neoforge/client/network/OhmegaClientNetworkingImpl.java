package net.novatores.ohmega.neoforge.client.network;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.novatores.ohmega.api.client.network.OhmegaClientNetworking;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaClientNetworkingImpl implements OhmegaClientNetworking.Service {
    @Override
    public void sendC2S(@NonNull CustomPacketPayload packet) {
        ClientPacketListener connection = Minecraft.getInstance().getConnection();

        if (connection != null) {
            connection.send(packet);
        } else {
            throw new NullPointerException("Minecraft#getConnection returned a null pointer");
        }
    }
}
