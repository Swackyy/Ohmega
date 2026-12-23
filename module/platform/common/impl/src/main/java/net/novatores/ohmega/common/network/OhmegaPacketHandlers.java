package net.novatores.ohmega.common.network;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.Accessory;
import net.novatores.ohmega.api.common.menu.IAccessoryMenu;
import net.novatores.ohmega.api.common.network.OhmegaNetworking;
import net.novatores.ohmega.api.common.network.packet.c2s.KeybindUsePacket;
import net.novatores.ohmega.api.common.network.packet.c2s.SetExtensionVisiblePacket;
import net.novatores.ohmega.api.common.network.packet.c2s.SetHiddenPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncHiddenPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncKeybindUsePacket;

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
