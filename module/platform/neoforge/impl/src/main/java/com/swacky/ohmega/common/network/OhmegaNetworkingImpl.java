package com.swacky.ohmega.common.network;

import com.swacky.ohmega.api.common.network.OhmegaNetworking;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;

@SuppressWarnings("unused")
public final class OhmegaNetworkingImpl implements OhmegaNetworking.Service {
    @Override
    public void sendS2C(ServerPlayer receiver, CustomPacketPayload packet) {
        PacketDistributor.sendToPlayer(receiver, packet);
    }
}
