package com.swacky.ohmega.common.network;

import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.network.packet.c2s.KeybindUsePacket;
import com.swacky.ohmega.api.common.network.packet.c2s.SetExtensionVisiblePacket;
import com.swacky.ohmega.api.common.network.packet.c2s.SetHiddenPacket;
import com.swacky.ohmega.api.common.network.OhmegaNetworking;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncDataPacket;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncHiddenPacket;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncKeybindUsePacket;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncSlotsPacket;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncStacksPacket;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncTypesPacket;
import com.swacky.ohmega.client.network.OhmegaClientPacketHandlers;
import net.minecraft.client.multiplayer.ClientConfigurationPacketListenerImpl;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;

import java.util.Objects;

@SuppressWarnings("unused")
public final class OhmegaNetworkingImpl implements OhmegaNetworking.Service {
    public static SimpleChannel channel;

    @Override
    public void sendS2C(ServerPlayer receiver, CustomPacketPayload packet) {
        channel.send(packet, PacketDistributor.PLAYER.with(receiver));
    }

    public static void bootstrap() {
        SimpleChannel net = ChannelBuilder
                .named(Ohmega.id("network"))
                .networkProtocolVersion(1)
                .clientAcceptedVersions((_, _) -> true)
                .serverAcceptedVersions((_, _) -> true)
                .simpleChannel();

        // C2S
        net.play().serverbound().addMain(KeybindUsePacket.class, KeybindUsePacket.CODEC, (packet, context) ->
                OhmegaPacketHandlers.handleKeybindUse(packet, Objects.requireNonNull(context.getSender())));
        net.play().serverbound().addMain(SetExtensionVisiblePacket.class, SetExtensionVisiblePacket.CODEC, (packet, context) ->
                OhmegaPacketHandlers.handleSetExtensionVisible(packet, Objects.requireNonNull(context.getSender())));
        net.play().serverbound().addMain(SetHiddenPacket.class, SetHiddenPacket.CODEC, (packet, context) ->
                OhmegaPacketHandlers.handleSetHidden(packet, Objects.requireNonNull(context.getSender())));

        // S2C
        net.play().clientbound().addMain(SyncDataPacket.class, SyncDataPacket.CODEC, (packet, _) ->
                OhmegaClientPacketHandlers.handleSyncData(packet));
        net.play().clientbound().addMain(SyncHiddenPacket.class, SyncHiddenPacket.CODEC, (packet, _) ->
                OhmegaClientPacketHandlers.handleSyncHidden(packet));
        net.play().clientbound().addMain(SyncKeybindUsePacket.class, SyncKeybindUsePacket.CODEC, (packet, _) ->
                OhmegaClientPacketHandlers.handleSyncKeybindUse(packet));
        net.play().clientbound().addMain(SyncSlotsPacket.class, SyncSlotsPacket.CODEC, (packet, _) ->
                OhmegaClientPacketHandlers.handleSyncSlots(packet));
        net.play().clientbound().addMain(SyncStacksPacket.class, SyncStacksPacket.CODEC, (packet, _) ->
                OhmegaClientPacketHandlers.handleSyncStacks(packet));
        net.configuration().clientbound().addMain(SyncTypesPacket.class, SyncTypesPacket.CODEC, (packet, context) -> {
            if (context.getConnection().getPacketListener() instanceof ClientConfigurationPacketListenerImpl listener) {
                OhmegaClientPacketHandlers.handleSyncTypes(packet, listener.receivedRegistries);
            }
        });

        OhmegaNetworkingImpl.channel = net.build();
    }

    public static void send(Connection connection, CustomPacketPayload packet) {
        channel.send(packet, connection);
    }
}
