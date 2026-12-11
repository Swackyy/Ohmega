package com.swacky.ohmega.common.network;

import com.swacky.ohmega.api.common.config.OhmegaServerConfig;
import com.swacky.ohmega.api.common.dataattachment.AccessoryData;
import com.swacky.ohmega.api.common.init.OhmegaDataAttachments;
import com.swacky.ohmega.api.common.item.Accessories;
import com.swacky.ohmega.api.common.item.Accessory;
import com.swacky.ohmega.api.common.menu.IAccessoryMenu;
import com.swacky.ohmega.api.common.network.packet.c2s.KeybindUsePacket;
import com.swacky.ohmega.api.common.network.packet.c2s.SetExtensionVisiblePacket;
import com.swacky.ohmega.api.common.network.packet.c2s.SetHiddenPacket;
import com.swacky.ohmega.api.common.network.OhmegaNetworking;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncHiddenPacket;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncKeybindUsePacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public final class OhmegaPacketHandlers {
    public static void handleKeybindUse(KeybindUsePacket packet, ServerPlayer player) {
        int index = packet.index();
        AccessoryData data = OhmegaDataAttachments.getData(player);

        if (index < data.size()) {
            ItemStack stack = data.getEntry(index).getStack();

            if (!stack.isEmpty()) {
                Accessory accessory = Accessories.get(stack.getItem());

                if (accessory != null) {
                    accessory.onKeybindUse(player, stack);
                }

                for (ServerPlayer receiver : player.level().getPlayers(player0 -> player0 != player)) {
                    OhmegaNetworking.sendS2C(receiver, new SyncKeybindUsePacket(player.getId(), index));
                }
            }
        }
    }

    public static void handleSetExtensionVisible(SetExtensionVisiblePacket packet, ServerPlayer player) {
        if (player.containerMenu instanceof IAccessoryMenu accessoryMenu) {
            accessoryMenu.setAccessoryExtensionVisible(packet.value());
        }
    }

    public static void handleSetHidden(SetHiddenPacket packet, ServerPlayer player) {
        if (OhmegaServerConfig.getData().allowHideAccessories().get()) {
            int index = packet.index();
            boolean value = packet.value();

            if (index < OhmegaDataAttachments.getData(player).size()) {
                OhmegaDataAttachments.getData(player).getEntry(index).setHidden(value);

                for (ServerPlayer receiver : player.level().getPlayers(player0 -> player0 != player)) {
                    OhmegaNetworking.sendS2C(receiver, new SyncHiddenPacket(player.getId(), new int[]{index}, new boolean[]{value}));
                }
            }
        }
    }
}
