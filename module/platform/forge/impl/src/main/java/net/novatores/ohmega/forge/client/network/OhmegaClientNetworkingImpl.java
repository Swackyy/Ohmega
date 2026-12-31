package net.novatores.ohmega.forge.client.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraftforge.network.PacketDistributor;
import net.novatores.ohmega.api.client.network.OhmegaClientNetworking;
import net.novatores.ohmega.forge.common.network.OhmegaNetworkingImpl;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaClientNetworkingImpl implements OhmegaClientNetworking.Service {
    @Override
    public void sendC2S(@NonNull CustomPacketPayload packet) {
        OhmegaNetworkingImpl.channel.send(packet, PacketDistributor.SERVER.noArg());
    }
}
