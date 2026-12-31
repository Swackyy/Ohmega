package net.novatores.ohmega.client.network;

import io.netty.buffer.Unpooled;
import it.unimi.dsi.fastutil.ints.IntArrays;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.accessorytype.AccessoryTypeManager;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.Accessory;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.api.common.menu.AccessoryMenus;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncDataPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncSlotsPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncStacksPacket;
import net.novatores.ohmega.common.network.packet.s2c.SyncHiddenPacket;
import net.novatores.ohmega.common.network.packet.s2c.SyncSlotKeybindInvokePacket;
import net.novatores.ohmega.common.network.packet.s2c.SyncTypesPacket;

public final class OhmegaClientPacketHandlers {
    public static void handleSyncData(SyncDataPacket packet) {
        Minecraft mc = Minecraft.getInstance();
        ClientLevel level = mc.level;

        if (level != null && level.getEntity(packet.entityId()) instanceof LivingEntity entity) {
            AccessoryData data = packet.data();

            OhmegaDataAttachments.setData(entity, data);

            if (entity instanceof LocalPlayer player) {
                InventoryMenu menu = player.inventoryMenu;
                WrappedAccessoryMenuExtension<?> extension = AccessoryMenus.assertImplementation(menu).getAccessoryExtensionOrThrow();

                extension.setSlots(AccessoryMenus.createSlots(menu, player, extension));
                OhmegaKeyMappings.reloadRegisteredKeybinds(mc.options::load);
            }
        }
    }

    public static void handleSyncHidden(SyncHiddenPacket packet) {
        ClientLevel level = Minecraft.getInstance().level;

        if (level != null) {
            int[] indexes = packet.indexes();

            if (indexes.length == 0) {
                return;
            }

            if (level.getEntity(packet.entityId()) instanceof LivingEntity entity) {
                int size = indexes.length;
                AccessoryData data = OhmegaDataAttachments.getData(entity);

                for (int i = 0; i < size; i++) {
                    int index = indexes[i];

                    if (index < data.size()) {
                        data.getEntry(index).setHidden(packet.values()[i]);
                    }
                }
            }
        }
    }

    public static void handleSyncSlotKeybindInvoke(SyncSlotKeybindInvokePacket packet) {
        ClientLevel level = Minecraft.getInstance().level;

        if (level != null && level.getEntity(packet.entityId()) instanceof AbstractClientPlayer player) {
            ItemStack stack = OhmegaDataAttachments.getData(player).getEntry(packet.index()).getStack();

            if (!stack.isEmpty()) {
                Accessory accessory = Accessories.get(stack.getItem());

                if (accessory != null) {
                    if (packet.down()) {
                        accessory.onKeybindPress(stack, player);
                    } else {
                        accessory.onKeybindRelease(stack, player);
                    }
                }
            }
        }
    }

    public static void handleSyncSlots(SyncSlotsPacket packet) {
        ClientLevel level = Minecraft.getInstance().level;

        if (level != null && level.getEntity(packet.entityId()) instanceof LivingEntity entity) {
            AccessoryData data = OhmegaDataAttachments.getData(entity);
            AccessoryContext context = packet.context();

            switch (packet.action()) {
                case CLEAR -> data.clearSlots(entity, null, packet.data()[0], context);
                case CLEAR_ALL -> data.clearSlots(entity, null, -1, context);
                case DEFAULT -> data.defaultSlots(entity, context);
                case INHERIT -> {
                    int[] packetData = packet.data();

                    if (level.getEntity(packetData[0]) instanceof LivingEntity other) {
                        data.inheritSlots(entity, other, packetData[1], packetData[2], context);
                    }
                }
                case INSERT -> {
                    int[] packetData = packet.data();

                    data.insertSlots(entity, packetData[0], packet.accessoryType().orElseThrow(), packetData[1], context);
                }
                case REMOVE -> data.removeSlots(entity, IntArrays.reverse(packet.data()), context);
                case SET -> {
                    int[] packetData = packet.data();

                    data.setSlots(entity, packetData[0], packet.accessoryType().orElseThrow(), packetData[1], context);
                }
            }
        }
    }

    public static void handleSyncStacks(SyncStacksPacket packet) {
        ClientLevel level = Minecraft.getInstance().level;

        if (level != null) {
            int[] indexes = packet.indexes();

            if (indexes.length == 0) {
                return;
            }

            if (level.getEntity(packet.entityId()) instanceof LivingEntity entity) {
                OhmegaDataAttachments.getData(entity).setStacks(entity, packet.indexes(), packet.stacks(), AccessoryContext.SYNC, packet.forceOnEquip());
            }
        }
    }

    public static void handleSyncTypes(SyncTypesPacket packet, RegistryAccess lookup) {
        RegistryFriendlyByteBuf buf = new RegistryFriendlyByteBuf(Unpooled.buffer(), lookup);

        buf.writeBytes(packet.data());
        AccessoryTypeManager.apply(AccessoryType.LIST_INITIALISER_STREAM_CODEC.decode(buf));
    }
}
