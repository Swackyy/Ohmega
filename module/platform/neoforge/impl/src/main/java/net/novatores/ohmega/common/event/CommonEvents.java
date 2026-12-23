package net.novatores.ohmega.common.event;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.client.multiplayer.ClientConfigurationPacketListenerImpl;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.MainThreadPayloadHandler;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.accessorytype.AccessoryTypeManager;
import net.novatores.ohmega.api.common.command.ICommonCommandSource;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.init.OhmegaItems;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.Accessory;
import net.novatores.ohmega.api.common.network.packet.c2s.KeybindUsePacket;
import net.novatores.ohmega.api.common.network.packet.c2s.SetExtensionVisiblePacket;
import net.novatores.ohmega.api.common.network.packet.c2s.SetHiddenPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncDataPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncHiddenPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncKeybindUsePacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncSlotsPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncStacksPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncTypesPacket;
import net.novatores.ohmega.client.network.OhmegaClientPacketHandlers;
import net.novatores.ohmega.common.config.OhmegaServerConfigImpl;
import net.novatores.ohmega.common.network.OhmegaPacketHandlers;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

@EventBusSubscriber(modid = Ohmega.MODID)
public final class CommonEvents {
    @SubscribeEvent
    public static void onClonePlayer(PlayerEvent.Clone event) {
        CommonCallbacks.onClonePlayer((ServerPlayer) event.getOriginal(), (ServerPlayer) event.getEntity());
    }

    @SubscribeEvent
    public static void onConfigLoad(ModConfigEvent.Loading event) {
        if (event.getConfig().getSpec() == OhmegaServerConfigImpl.getSpec()) {
            CommonCallbacks.onServerConfigLoad();
        }
    }

    @SubscribeEvent
    public static void onConfigReload(ModConfigEvent.Reloading event) {
        if (event.getConfig().getSpec() == OhmegaServerConfigImpl.getSpec()) {
            CommonCallbacks.onServerConfigReload();
        }
    }

    @SubscribeEvent
    public static void onEntityJoin(EntityJoinLevelEvent event) {
        if (event.getEntity() instanceof LivingEntity entity) {
            OhmegaDataAttachments.getData(entity).onAttach(entity);
        }
    }

    @SubscribeEvent
    public static void onLivingDropItems(LivingDropsEvent event) {
        CommonCallbacks.onLivingDeath(event.getEntity(), event.getDrops());
    }

    @SubscribeEvent
    public static void onLivingPostTick(EntityTickEvent.Post event) {
        if (event.getEntity() instanceof LivingEntity entity) {
            CommonCallbacks.onLivingPostTick(entity);
        }
    }

    @SubscribeEvent
    public static void onModifyCreativeOpBlocksTab(BuildCreativeModeTabContentsEvent event) {
        if (event.hasPermissions() && event.getTabKey() == CreativeModeTabs.OP_BLOCKS) {
            event.accept(OhmegaItems.getAngelRing());
        }
    }

    @SubscribeEvent
    public static void onModifyLivingVisibility(LivingEvent.LivingVisibilityEvent event) {
        event.modifyVisibility(CommonCallbacks.getVisibilityPercentModifier(event.getEntity(), event.getLookingEntity()));
    }

    @SubscribeEvent
    public static void onPlayerChangeDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            CommonCallbacks.onPlayerChangeDimension(player);
        }
    }

    @SubscribeEvent
    public static void onPlayerTrack(PlayerEvent.StartTracking event) {
        if (event.getEntity() instanceof ServerPlayer tracker && event.getTarget() instanceof LivingEntity tracked) {
            CommonCallbacks.onLivingTrack(tracker, tracked);
        }
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        CommandBuildContext buildContext = event.getBuildContext();

        CommonCallbacks.onRegisterCommonCommands(dispatcher, buildContext, source -> new ICommonCommandSource() {
            @Override
            public @Nullable Player getPlayer() {
                return source.getPlayer();
            }

            @Override
            public void sendFailure(@NonNull Component message) {
                source.sendFailure(message);
            }

            @Override
            public void sendSuccess(@NonNull Supplier<@NonNull Component> messageSupplier, boolean broadcast) {
                source.sendSuccess(messageSupplier, broadcast);
            }
        });
        CommonCallbacks.onRegisterServerCommands(dispatcher, buildContext);
    }

    @SubscribeEvent
    public static void onRegisterNetwork(RegisterPayloadHandlersEvent event) {
        // todo: possibly set the version to the actual mod version
        event.registrar("1.0")
                // C2S
                .playToServer(
                        KeybindUsePacket.TYPE,
                        KeybindUsePacket.CODEC,
                        new MainThreadPayloadHandler<>((packet, context) ->
                                OhmegaPacketHandlers.handleKeybindUse(packet, (ServerPlayer) context.player())))
                .playToServer(
                        SetExtensionVisiblePacket.TYPE,
                        SetExtensionVisiblePacket.CODEC,
                        new MainThreadPayloadHandler<>((packet, context) ->
                                OhmegaPacketHandlers.handleSetExtensionVisible(packet, (ServerPlayer) context.player())))
                .playToServer(
                        SetHiddenPacket.TYPE,
                        SetHiddenPacket.CODEC,
                        new MainThreadPayloadHandler<>((packet, context) ->
                                OhmegaPacketHandlers.handleSetHidden(packet, (ServerPlayer) context.player())))
                // S2C
                .playToClient(
                        SyncDataPacket.TYPE,
                        SyncDataPacket.CODEC,
                        new MainThreadPayloadHandler<>((packet, _) ->
                                OhmegaClientPacketHandlers.handleSyncData(packet)))
                .playToClient(
                        SyncHiddenPacket.TYPE,
                        SyncHiddenPacket.CODEC,
                        new MainThreadPayloadHandler<>((packet, _) ->
                                OhmegaClientPacketHandlers.handleSyncHidden(packet)))
                .playToClient(
                        SyncKeybindUsePacket.TYPE,
                        SyncKeybindUsePacket.CODEC,
                        new MainThreadPayloadHandler<>((packet, _) ->
                                OhmegaClientPacketHandlers.handleSyncKeybindUse(packet)))
                .playToClient(
                        SyncSlotsPacket.TYPE,
                        SyncSlotsPacket.CODEC,
                        new MainThreadPayloadHandler<>((packet, _) ->
                                OhmegaClientPacketHandlers.handleSyncSlots(packet)))
                .playToClient(
                        SyncStacksPacket.TYPE,
                        SyncStacksPacket.CODEC,
                        new MainThreadPayloadHandler<>((packet, _) ->
                                OhmegaClientPacketHandlers.handleSyncStacks(packet)))
                .configurationToClient(
                        SyncTypesPacket.TYPE,
                        SyncTypesPacket.CODEC,
                        new MainThreadPayloadHandler<>((packet, context) -> {
                            if (context.connection().getPacketListener() instanceof ClientConfigurationPacketListenerImpl listener) {
                                OhmegaClientPacketHandlers.handleSyncTypes(packet, listener.receivedRegistries);
                            }
                        }));
    }

    @SubscribeEvent
    public static void onRegisterServerReloadListeners(AddServerReloadListenersEvent event) {
        event.addListener(Ohmega.id("accessory_type_manager"), AccessoryTypeManager.getInstance());
    }

    @SubscribeEvent
    public static void onServerStarting(ServerStartedEvent event) {
        CommonCallbacks.onSetupAccessoryTypeManager();
    }

    @SubscribeEvent
    public static void onUseItem(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        ItemStack stack = player.getItemInHand(event.getHand());

        if (!stack.isEmpty()) {
            Accessory accessory = Accessories.get(stack.getItem());

            if (accessory != null && !accessory.preferVanillaUse(stack)) {
                InteractionResult candidate = OhmegaDataAttachments.getData(player).tryEquip(player, stack);

                if (candidate.consumesAction()) {
                    event.setCancellationResult(candidate);
                }
            }
        }
    }
}
