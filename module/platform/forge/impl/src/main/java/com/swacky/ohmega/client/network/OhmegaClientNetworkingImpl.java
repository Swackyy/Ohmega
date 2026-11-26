package com.swacky.ohmega.client.network;

import com.swacky.ohmega.api.client.network.OhmegaClientNetworking;
import com.swacky.ohmega.common.network.OhmegaNetworkingImpl;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraftforge.network.PacketDistributor;

@SuppressWarnings("unused")
public final class OhmegaClientNetworkingImpl implements OhmegaClientNetworking.Service {
    @Override
    public void sendC2S(CustomPacketPayload packet) {
        OhmegaNetworkingImpl.channel.send(packet, PacketDistributor.SERVER.noArg());
    }
}
