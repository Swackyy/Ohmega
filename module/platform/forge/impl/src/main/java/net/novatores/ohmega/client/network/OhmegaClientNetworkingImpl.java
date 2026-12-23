package net.novatores.ohmega.client.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraftforge.network.PacketDistributor;
import net.novatores.ohmega.api.client.network.OhmegaClientNetworking;
import net.novatores.ohmega.common.network.OhmegaNetworkingImpl;

@SuppressWarnings("unused")
public final class OhmegaClientNetworkingImpl implements OhmegaClientNetworking.Service {
    @Override
    public void sendC2S(CustomPacketPayload packet) {
        OhmegaNetworkingImpl.channel.send(packet, PacketDistributor.SERVER.noArg());
    }
}
