package net.novatores.ohmega.fabric.client;

import fuzs.forgeconfigapiport.fabric.api.v5.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.api.v5.client.ConfigScreenFactoryRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderers;
import net.novatores.ohmega.api.common.IOhmegaEntrypoint;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.init.OhmegaItems;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncDataPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncSlotsPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncStacksPacket;
import net.novatores.ohmega.api.common.util.LogicalSide;
import net.novatores.ohmega.client.OhmegaClientBootstrap;
import net.novatores.ohmega.client.model.HaloModel;
import net.novatores.ohmega.client.network.OhmegaClientPacketHandlers;
import net.novatores.ohmega.client.renderer.HaloRenderer;
import net.novatores.ohmega.client.screen.widget.CrowdinButton;
import net.novatores.ohmega.common.network.packet.s2c.SyncHiddenPacket;
import net.novatores.ohmega.common.network.packet.s2c.SyncSlotKeybindInvokePacket;
import net.novatores.ohmega.common.network.packet.s2c.SyncTypesPacket;
import net.novatores.ohmega.fabric.client.config.OhmegaClientConfigImpl;
import net.novatores.ohmega.fabric.client.event.ClientEvents;
import net.novatores.ohmega.fabric.common.OhmegaMain;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class OhmegaClientMain implements ClientModInitializer {
    private static final Logger LOGGER = LogManager.getLogger();

    @Override
    public void onInitializeClient() {
        // Bootstrap
        OhmegaClientBootstrap.bootstrap();
        ClientEvents.bootstrap();

        // Config
        ConfigRegistry.INSTANCE.register(Ohmega.MODID, ModConfig.Type.CLIENT, OhmegaClientConfigImpl.getSpec());
        ConfigScreenFactoryRegistry.INSTANCE.register(Ohmega.MODID, (modId, parentScreen) -> {
            ConfigurationScreen configScreen = new ConfigurationScreen(modId, parentScreen);

            configScreen.addRenderableWidget(new CrowdinButton(configScreen));
            return configScreen;
        });

        // Networking
        // Receive
        ClientPlayNetworking.registerGlobalReceiver(SyncDataPacket.TYPE, (packet, _) ->
                OhmegaClientPacketHandlers.handleSyncData(packet));
        ClientPlayNetworking.registerGlobalReceiver(SyncHiddenPacket.TYPE, (packet, _) ->
                OhmegaClientPacketHandlers.handleSyncHidden(packet));
        ClientPlayNetworking.registerGlobalReceiver(SyncSlotKeybindInvokePacket.TYPE, (packet, _) ->
                OhmegaClientPacketHandlers.handleSyncSlotKeybindInvoke(packet));
        ClientPlayNetworking.registerGlobalReceiver(SyncSlotsPacket.TYPE, (packet, _) ->
                OhmegaClientPacketHandlers.handleSyncSlots(packet));
        ClientPlayNetworking.registerGlobalReceiver(SyncStacksPacket.TYPE, (packet, _) ->
                OhmegaClientPacketHandlers.handleSyncStacks(packet));
        ClientConfigurationNetworking.registerGlobalReceiver(SyncTypesPacket.TYPE, (packet, context) ->
                OhmegaClientPacketHandlers.handleSyncTypes(packet, context.packetListener().receivedRegistries));

        // Registration
        KeyMappingHelper.registerKeyMapping(OhmegaKeyMappings.EDIT_MAGNETICS);
        KeyMappingHelper.registerKeyMapping(OhmegaKeyMappings.EDIT_NUDGE_DOWN);
        KeyMappingHelper.registerKeyMapping(OhmegaKeyMappings.EDIT_NUDGE_LEFT);
        KeyMappingHelper.registerKeyMapping(OhmegaKeyMappings.EDIT_NUDGE_RIGHT);
        KeyMappingHelper.registerKeyMapping(OhmegaKeyMappings.EDIT_NUDGE_UP);
        KeyMappingHelper.registerKeyMapping(OhmegaKeyMappings.EDIT_REDO);
        KeyMappingHelper.registerKeyMapping(OhmegaKeyMappings.EDIT_SHOW_LINES);
        KeyMappingHelper.registerKeyMapping(OhmegaKeyMappings.EDIT_UNDO);
        KeyMappingHelper.registerKeyMapping(OhmegaKeyMappings.OPEN_ACCESSORY_INVENTORY);
        KeyMappingHelper.registerKeyMapping(OhmegaKeyMappings.OPEN_EDIT_UI);

        // Rendering
        AccessoryRenderers.register(OhmegaItems.getAngelRing(), HaloRenderer::new);
        ModelLayerRegistry.registerModelLayer(HaloModel.LOCATION, HaloModel::createDefinition);

        FabricLoader loader = FabricLoader.getInstance();

        // Resource packs
        ResourceLoader.registerBuiltinPack(
                OhmegaClient.PACK_DARK_ID,
                loader.getModContainer(Ohmega.MODID).orElseThrow(),
                PackActivationType.NORMAL);

        loader.invokeEntrypoints("ohmega-client", IOhmegaEntrypoint.class, entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.CLIENT, entrypoint));
        OhmegaMain.invokeEntrypointsUnsafe("ohmega-client-unsafe", entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.CLIENT, entrypoint), LOGGER);
    }
}
