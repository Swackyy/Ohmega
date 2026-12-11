package com.swacky.ohmega.common.event;

import com.mojang.brigadier.CommandDispatcher;
import com.swacky.ohmega.api.common.accessorytype.AccessoryTypeManager;
import com.swacky.ohmega.api.common.command.ICommonCommandSource;
import com.swacky.ohmega.api.common.config.KeepAccessoriesBehaviour;
import com.swacky.ohmega.api.common.config.OhmegaServerConfig;
import com.swacky.ohmega.api.common.dataattachment.AccessoryData;
import com.swacky.ohmega.api.common.dataattachment.AccessoryDataEntry;
import com.swacky.ohmega.api.common.event.OhmegaHooks;
import com.swacky.ohmega.api.common.init.OhmegaDataAttachments;
import com.swacky.ohmega.api.common.item.Accessories;
import com.swacky.ohmega.api.common.item.Accessory;
import com.swacky.ohmega.api.common.item.AccessoryContext;
import com.swacky.ohmega.api.common.menu.AccessoryMenus;
import com.swacky.ohmega.api.common.menu.AccessorySlot;
import com.swacky.ohmega.api.common.menu.IAccessoryMenu;
import com.swacky.ohmega.api.common.network.OhmegaNetworking;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncDataPacket;
import com.swacky.ohmega.common.command.OhmegaRootCommand;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gamerules.GameRules;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.Collection;

public final class CommonCallbacks {
    public static double getVisibilityPercentModifier(LivingEntity entity, Entity targetingEntity) {
        double multiplier = 1;

        for (AccessoryDataEntry entry : OhmegaDataAttachments.getData(entity).getEntries()) {
            ItemStack stack = entry.getStack();

            if (!stack.isEmpty()) {
                Accessory accessory = Accessories.get(stack.getItem());

                if (accessory != null) {
                    multiplier *= accessory.getMobVisibilityMultiplier(stack, targetingEntity);
                }
            }
        }

        return multiplier;
    }

    public static void onClonePlayer(ServerPlayer oldPlayer, ServerPlayer newPlayer) {
        OhmegaDataAttachments.getData(newPlayer).copyFrom(OhmegaDataAttachments.getData(oldPlayer));
        AccessoryMenus.rebuildSlots(newPlayer.inventoryMenu, newPlayer);
    }

    public static void onLivingDeath(LivingEntity entity, Collection<ItemEntity> itemDrops) {
        boolean flag = false;

        if (entity instanceof ServerPlayer player) {
            KeepAccessoriesBehaviour behaviour = OhmegaServerConfig.getData().keepAccessoriesBehaviour().getObject();

            if (behaviour != null) {
                switch (behaviour) {
                    case ALWAYS_ON -> {
                        return;
                    }
                    case ALWAYS_OFF -> flag = true;
                    case DEFAULT -> flag = player.level().getGameRules().get(GameRules.KEEP_INVENTORY);
                };
            }
        }

        if (flag && entity.level() instanceof ServerLevel level && entity.shouldDropLoot(level)) {
            AccessoryData data = OhmegaDataAttachments.getData(entity);
            int size = data.size();

            for (int i = 0; i < size; i++) {
                AccessoryDataEntry entry = data.getEntry(i);
                ItemStack stack = entry.getStack();

                if (!stack.isEmpty()) {
                    Accessory accessory = Accessories.get(stack.getItem());

                    if (accessory != null && accessory.shouldDropOnDeath(stack, entity)) {
                        ItemEntity itemEntity = entity.createItemStackToDrop(stack, true, false);

                        if (itemEntity != null) {
                            itemEntity.setDefaultPickUpDelay();
                            itemDrops.add(itemEntity);
                        }

                        entry.setStack(entity, ItemStack.EMPTY, i, AccessoryContext.DEATH, true, false);
                    }
                }
            }
        }

        AccessoryData.DEFAULT_TRACKERS.remove(entity);
    }

    public static void onLivingPostTick(LivingEntity entity) {
        OhmegaDataAttachments.getData(entity).tick(entity);
    }

    public static void onLivingTrack(ServerPlayer tracker, LivingEntity tracked) {
        OhmegaNetworking.sendS2C(tracker, new SyncDataPacket(tracked.getId(), OhmegaDataAttachments.getData(tracked), -1));
    }

    public static void onPlayerChangeDimension(ServerPlayer player) {
        if (player.inventoryMenu instanceof IAccessoryMenu accessoryMenu) {
            ArrayList<@NonNull AccessorySlot> slots = accessoryMenu.getSlots();
            int startIndex;

            if (slots != null && !slots.isEmpty()) {
                startIndex = slots.getFirst().index;
            } else {
                startIndex = 0;
            }

            OhmegaNetworking.sendS2C(player, new SyncDataPacket(player.getId(), OhmegaDataAttachments.getData(player), startIndex));
        }
    }

    public static <T extends SharedSuggestionProvider> void onRegisterCommonCommands(
            CommandDispatcher<T> dispatcher, CommandBuildContext context, ICommonCommandSource.Factory<T> sourceFactory) {
        OhmegaRootCommand.registerCommon(dispatcher, context, sourceFactory);
    }

    public static void onRegisterServerCommands(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext context) {
        OhmegaRootCommand.registerServer(dispatcher, context);
    }

    public static void onServerConfigLoad() {
        Accessories.surveyRegistry();
        OhmegaServerConfig.revalidateCached();
    }

    public static void onServerConfigReload() {
        OhmegaServerConfig.getData().pull();
    }

    public static void onSetupAccessoryTypeManager() {
        AccessoryTypeManager.unlockEvents();
        OhmegaHooks.accessoryBind();
        AccessoryTypeManager.postOverrideTypes();
    }
}
