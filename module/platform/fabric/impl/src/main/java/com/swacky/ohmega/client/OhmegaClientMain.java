package com.swacky.ohmega.client;

import com.swacky.ohmega.api.client.OhmegaClient;
import com.swacky.ohmega.api.client.init.OhmegaKeyMappings;
import com.swacky.ohmega.api.client.renderer.AccessoryRenderers;
import com.swacky.ohmega.api.common.IOhmegaEntrypoint;
import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncDataPacket;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncHiddenPacket;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncKeybindUsePacket;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncSlotsPacket;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncStacksPacket;
import com.swacky.ohmega.api.common.network.packet.s2c.SyncTypesPacket;
import com.swacky.ohmega.api.common.util.LogicalSide;
import com.swacky.ohmega.client.config.OhmegaClientConfigImpl;
import com.swacky.ohmega.client.event.ClientEvents;
import com.swacky.ohmega.client.model.HaloModel;
import com.swacky.ohmega.client.network.OhmegaClientPacketHandlers;
import com.swacky.ohmega.client.renderer.HaloRenderer;
import com.swacky.ohmega.client.screen.widget.CrowdinButton;
import com.swacky.ohmega.common.OhmegaMain;
import com.swacky.ohmega.api.common.init.OhmegaItems;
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
        ClientPlayNetworking.registerGlobalReceiver(SyncKeybindUsePacket.TYPE, (packet, _) ->
                OhmegaClientPacketHandlers.handleSyncKeybindUse(packet));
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
