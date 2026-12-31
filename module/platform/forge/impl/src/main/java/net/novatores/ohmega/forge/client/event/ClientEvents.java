package net.novatores.ohmega.forge.client.event;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.IConfigSpec;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderers;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.accessorytype.AccessoryTypeManager;
import net.novatores.ohmega.api.common.command.ICommonCommandSource;
import net.novatores.ohmega.api.common.init.OhmegaItems;
import net.novatores.ohmega.client.event.ClientCallbacks;
import net.novatores.ohmega.client.renderer.HaloRenderer;
import net.novatores.ohmega.forge.client.config.OhmegaClientConfigImpl;
import net.novatores.ohmega.forge.common.config.OhmegaServerConfigImpl;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.function.Supplier;

@Mod.EventBusSubscriber(modid = Ohmega.MODID, value = Dist.CLIENT)
public final class ClientEvents {
    private static final Runnable LOAD_FUNCTION = () -> Minecraft.getInstance().options.load(true);

    @SubscribeEvent
    public static void onAddPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            event.addRepositorySource(consumer -> {
                Pack pack = Pack.readMetaAndCreate(
                        new PackLocationInfo(
                                OhmegaClient.PACK_DARK_ID.toString(),
                                Component.literal(OhmegaClient.PACK_DARK_ID.getNamespace() + '/' + OhmegaClient.PACK_DARK_ID.getPath()),
                                PackSource.BUILT_IN,
                                Optional.empty()
                        ),
                        new PathPackResources.PathResourcesSupplier(ModList.getModFileById(Ohmega.MODID).getFile().findResource(
                                "resourcepacks",
                                OhmegaClient.PACK_DARK_ID.getPath())),
                        PackType.CLIENT_RESOURCES,
                        new PackSelectionConfig(false, Pack.Position.BOTTOM, false)
                );

                if (pack != null) {
                    consumer.accept(pack);
                }
            });
        }
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> AccessoryRenderers.register(OhmegaItems.getAngelRing(), HaloRenderer::new));
    }

    @SubscribeEvent
    private static void onConfigLoad(ModConfigEvent.Loading event) {
        if (event.getConfig().getSpec() == OhmegaServerConfigImpl.getSpec()) {
            AccessoryTypeManager.runConfigLoadTasks();
        }
    }

    @SubscribeEvent
    public static void onConfigReload(ModConfigEvent.Reloading event) {
        IConfigSpec<ForgeConfigSpec> spec = event.getConfig().getSpec();

        if (spec == OhmegaClientConfigImpl.getSpec()) {
            ClientCallbacks.onClientConfigReload();
        } else if (spec == OhmegaServerConfigImpl.getSpec()) {
            ClientCallbacks.onServerConfigReload(LOAD_FUNCTION);
        }
    }

    @SubscribeEvent
    public static void onConfigUnload(ModConfigEvent.Unloading event) {
        if (event.getConfig().getSpec() == OhmegaServerConfigImpl.getSpec()) {
            ClientCallbacks.onServerConfigUnload(LOAD_FUNCTION);
        }
    }

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ClientCallbacks.onItemTooltip(event.getItemStack(), event.getToolTip());
    }

    @SubscribeEvent
    public static void onKeybindRegistration(RegisterKeyMappingsEvent event) {
        event.register(OhmegaKeyMappings.EDIT_MAGNETICS);
        event.register(OhmegaKeyMappings.EDIT_NUDGE_DOWN);
        event.register(OhmegaKeyMappings.EDIT_NUDGE_LEFT);
        event.register(OhmegaKeyMappings.EDIT_NUDGE_RIGHT);
        event.register(OhmegaKeyMappings.EDIT_NUDGE_UP);
        event.register(OhmegaKeyMappings.EDIT_REDO);
        event.register(OhmegaKeyMappings.EDIT_SHOW_LINES);
        event.register(OhmegaKeyMappings.EDIT_UNDO);
        event.register(OhmegaKeyMappings.OPEN_ACCESSORY_INVENTORY);
        event.register(OhmegaKeyMappings.OPEN_EDIT_UI);
    }

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        ClientCallbacks.onKeyInput(event.getInfo(), event.getAction());
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(ClientPlayerNetworkEvent.LoggingIn event) {
        ClientCallbacks.onJoinWorld(Minecraft.getInstance());
    }

    @SubscribeEvent
    public static void onPostScreenInit(ScreenEvent.Init.Post event) {
        ClientCallbacks.onPostScreenInit(event.getScreen(), event::addListener);
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterClientCommandsEvent event) {
        ClientCallbacks.onRegisterCommands(event.getDispatcher(), event.getBuildContext(), source -> new ICommonCommandSource() {
            @Override
            public @Nullable Player getPlayer() {
                return Minecraft.getInstance().player;
            }

            @Override
            public void sendFailure(@NonNull Component message) {
                source.sendFailure(message);
            }

            @Override
            public void sendSuccess(@NonNull Supplier<@NonNull Component> messageSupplier, boolean broadcast) {
                source.sendSuccess(messageSupplier, false);
            }
        });
    }
}
