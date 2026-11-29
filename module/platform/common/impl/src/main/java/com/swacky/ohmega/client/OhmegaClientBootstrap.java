package com.swacky.ohmega.client;

import com.swacky.ohmega.api.client.OhmegaClient;
import com.swacky.ohmega.api.client.command.OhmegaClientCommandNodes;
import com.swacky.ohmega.api.client.config.OhmegaClientConfig;
import com.swacky.ohmega.api.client.event.OhmegaClientHooks;
import com.swacky.ohmega.api.client.init.OhmegaKeyMappings;
import com.swacky.ohmega.api.client.network.OhmegaClientNetworking;
import com.swacky.ohmega.api.client.renderer.AccessoryRenderStateData;
import com.swacky.ohmega.api.client.ui.AccessoryExtensions;
import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.client.command.node.DebugClientCommand;
import com.swacky.ohmega.client.command.node.ExtensionsCommand;
import com.swacky.ohmega.client.command.node.InfoCommand;
import com.swacky.ohmega.client.command.node.ItemClientCommand;
import com.swacky.ohmega.client.menu.DefaultMenuExtension;
import com.swacky.ohmega.client.screen.DefaultScreenExtension;
import com.swacky.ohmega.common.command.node.base.AbstractItemCommand;
import net.minecraft.resources.Identifier;

public final class OhmegaClientBootstrap {
    public static final Identifier DEFAULT_EXTENSION_ID = Ohmega.id("default");

    private static boolean bootstrapped = false;

    public static void bootstrap() {
        if (!bootstrapped) {
            bootstrapped = true;

            // Secondary bootstrap for checking non-linearity
            OhmegaClient.bootstrap();

            // Bootstrap services
            AccessoryRenderStateData.bootstrap();
            OhmegaClientCommandNodes.bootstrap();
            OhmegaClientConfig.bootstrap();
            OhmegaClientHooks.bootstrap();
            OhmegaClientNetworking.bootstrap();
            OhmegaKeyMappings.bootstrap();

            // Lock service loading
            OhmegaClient.lock();

            // Post internal bootstrap
            // Register extension
            AccessoryExtensions.registerExtension(DEFAULT_EXTENSION_ID, DefaultMenuExtension::new, DefaultScreenExtension::new);

            // Register command nodes
            OhmegaClientCommandNodes.of(Ohmega.MODID)
                    .client(DebugClientCommand.ELEMENT_ROOT, DebugClientCommand::define, true)
                    .client(ExtensionsCommand.ELEMENT_ROOT, ExtensionsCommand::define, true)
                    .client(InfoCommand.ELEMENT_ROOT, InfoCommand::define, true)
                    .client(AbstractItemCommand.ELEMENT_ROOT, ItemClientCommand::define, true)
                    .buildAndRegister();
        } else {
            throw new IllegalStateException("Attempted to bootstrap " + OhmegaClientBootstrap.class + " multiple times");
        }
    }
}
