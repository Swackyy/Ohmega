package net.novatores.ohmega.fabric.common;

import fuzs.forgeconfigapiport.fabric.api.v5.ConfigRegistry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.ArgumentTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.loader.api.EntrypointException;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.fabricmc.loader.impl.FabricLoaderImpl;
import net.fabricmc.loader.impl.util.ExceptionUtil;
import net.fabricmc.loader.impl.util.log.Log;
import net.fabricmc.loader.impl.util.log.LogCategory;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.packs.PackType;
import net.neoforged.fml.config.ModConfig;
import net.novatores.ohmega.api.common.IOhmegaEntrypoint;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.accessorytype.AccessoryTypeManager;
import net.novatores.ohmega.api.common.command.argument.AccessoryTypeArgument;
import net.novatores.ohmega.api.common.command.argument.AccessoryTypePredicateArgument;
import net.novatores.ohmega.api.common.network.packet.c2s.SetExtensionVisiblePacket;
import net.novatores.ohmega.api.common.network.packet.c2s.SetHiddenPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncDataPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncSlotsPacket;
import net.novatores.ohmega.api.common.network.packet.s2c.SyncStacksPacket;
import net.novatores.ohmega.api.common.util.LogicalSide;
import net.novatores.ohmega.common.OhmegaBootstrap;
import net.novatores.ohmega.common.network.OhmegaPacketHandlers;
import net.novatores.ohmega.common.network.packet.c2s.SlotKeybindInvokePacket;
import net.novatores.ohmega.common.network.packet.s2c.SyncHiddenPacket;
import net.novatores.ohmega.common.network.packet.s2c.SyncSlotKeybindInvokePacket;
import net.novatores.ohmega.common.network.packet.s2c.SyncTypesPacket;
import net.novatores.ohmega.fabric.common.config.OhmegaServerConfigImpl;
import net.novatores.ohmega.fabric.common.event.CommonEvents;
import net.novatores.ohmega.fabric.common.init.OhmegaDataAttachmentsImpl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Collection;
import java.util.function.Consumer;

public final class OhmegaMain implements ModInitializer {
    private static final Logger LOGGER = LogManager.getLogger();

    @Override
    public void onInitialize() {
        // Bootstrap
        OhmegaBootstrap.bootstrap();
        CommonEvents.bootstrap();

        // Config
        ConfigRegistry.INSTANCE.register(Ohmega.MODID, ModConfig.Type.SERVER, OhmegaServerConfigImpl.getSpec());

        // Networking
        // Send
        PayloadTypeRegistry<RegistryFriendlyByteBuf> networkRegistry;
        // C2S
        networkRegistry = PayloadTypeRegistry.serverboundPlay();

        networkRegistry.register(SlotKeybindInvokePacket.TYPE, SlotKeybindInvokePacket.CODEC);
        networkRegistry.register(SetExtensionVisiblePacket.TYPE, SetExtensionVisiblePacket.CODEC);
        networkRegistry.register(SetHiddenPacket.TYPE, SetHiddenPacket.CODEC);
        // S2C
        networkRegistry = PayloadTypeRegistry.clientboundPlay();

        networkRegistry.register(SyncDataPacket.TYPE, SyncDataPacket.CODEC);
        networkRegistry.register(SyncHiddenPacket.TYPE, SyncHiddenPacket.CODEC);
        networkRegistry.register(SyncSlotKeybindInvokePacket.TYPE, SyncSlotKeybindInvokePacket.CODEC);
        networkRegistry.register(SyncSlotsPacket.TYPE, SyncSlotsPacket.CODEC);
        networkRegistry.register(SyncStacksPacket.TYPE, SyncStacksPacket.CODEC);
        PayloadTypeRegistry.clientboundConfiguration().register(SyncTypesPacket.TYPE, SyncTypesPacket.CODEC);
        // Receive
        ServerPlayNetworking.registerGlobalReceiver(SlotKeybindInvokePacket.TYPE, (packet, context) ->
                OhmegaPacketHandlers.handleSlotKeybindInvoke(packet, context.player()));
        ServerPlayNetworking.registerGlobalReceiver(SetExtensionVisiblePacket.TYPE, (packet, context) ->
                OhmegaPacketHandlers.handleSetExtensionVisible(packet, context.player()));
        ServerPlayNetworking.registerGlobalReceiver(SetHiddenPacket.TYPE, (packet, context) ->
                OhmegaPacketHandlers.handleSetHidden(packet, context.player()));

        // Registration
        ArgumentTypeRegistry.registerArgumentType(
                Ohmega.id(AccessoryTypeArgument.KEY), AccessoryTypeArgument.class, AccessoryTypeArgument.SERIALISER);
        ArgumentTypeRegistry.registerArgumentType(
                Ohmega.id(AccessoryTypePredicateArgument.KEY), AccessoryTypePredicateArgument.class, AccessoryTypePredicateArgument.SERIALISER);
        OhmegaDataAttachmentsImpl.init();

        // Resource loader
        ResourceLoader.get(PackType.SERVER_DATA).registerReloadListener(Ohmega.id(Ohmega.MODID), AccessoryTypeManager.getInstance());

        // Custom entrypoint invocation
        FabricLoader loader = FabricLoader.getInstance();

        loader.invokeEntrypoints("ohmega-common", IOhmegaEntrypoint.class, entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.COMMON, entrypoint));
        invokeEntrypointsUnsafe("ohmega-common-unsafe", entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.COMMON, entrypoint), LOGGER);

        if (FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER) {
            loader.invokeEntrypoints("ohmega-server", IOhmegaEntrypoint.class, entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.SERVER, entrypoint));
            invokeEntrypointsUnsafe("ohmega-server-unsafe", entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.SERVER, entrypoint), LOGGER);
        }
    }

    public static void invokeEntrypointsUnsafe(String key, Consumer<IOhmegaEntrypoint> invoker, Logger logger) {
        RuntimeException exception = null;
        Collection<EntrypointContainer<IOhmegaEntrypoint>> entrypoints = FabricLoaderImpl.INSTANCE.getEntrypointContainers(key, IOhmegaEntrypoint.class);

        Log.debug(LogCategory.ENTRYPOINT, "Iterating over entrypoint '%s'", key);

        for (EntrypointContainer<IOhmegaEntrypoint> container : entrypoints) {
            try {
                invoker.accept(container.getEntrypoint());
            } catch (EntrypointException _) {
                // no op
                logger.warn("Unsafe entrypoint with key {} threw a (silenced) exception, this should never be an issue", key);
            } catch (Throwable t) {
                exception = ExceptionUtil.gatherExceptions(t,
                        exception,
                        exc -> new RuntimeException(String.format("Could not execute entrypoint stage '%s' due to errors, provided by '%s' at '%s'!",
                                key, container.getProvider().getMetadata().getId(), container.getDefinition()),
                                exc));
            }
        }

        if (exception != null) {
            throw exception;
        }
    }
}
