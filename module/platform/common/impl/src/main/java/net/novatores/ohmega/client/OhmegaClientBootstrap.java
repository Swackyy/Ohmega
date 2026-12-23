package net.novatores.ohmega.client;

import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.command.OhmegaClientCommandNodes;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.event.OhmegaClientHooks;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.client.network.OhmegaClientNetworking;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderStateData;
import net.novatores.ohmega.api.client.ui.AccessoryExtensions;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.client.command.node.DebugClientCommand;
import net.novatores.ohmega.client.command.node.ExtensionsCommand;
import net.novatores.ohmega.client.command.node.InfoCommand;
import net.novatores.ohmega.client.command.node.ItemClientCommand;
import net.novatores.ohmega.client.menu.DefaultMenuExtension;
import net.novatores.ohmega.client.screen.DefaultScreenExtension;
import net.novatores.ohmega.common.command.node.base.AbstractItemCommand;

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
