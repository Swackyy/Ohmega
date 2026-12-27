package net.novatores.ohmega.common;

import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.OhmegaCommandNodes;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.event.OhmegaHooks;
import net.novatores.ohmega.api.common.init.OhmegaCriteriaTriggers;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.init.OhmegaDataComponents;
import net.novatores.ohmega.api.common.init.OhmegaItems;
import net.novatores.ohmega.api.common.network.OhmegaNetworking;
import net.novatores.ohmega.api.common.util.OhmegaPlatform;
import net.novatores.ohmega.common.command.node.ClearCommand;
import net.novatores.ohmega.common.command.node.DebugCommand;
import net.novatores.ohmega.common.command.node.ItemCommand;
import net.novatores.ohmega.common.command.node.ItemsCommand;
import net.novatores.ohmega.common.command.node.SlotsCommand;
import net.novatores.ohmega.common.command.node.TypesCommand;
import net.novatores.ohmega.common.command.node.base.AbstractDebugCommand;
import net.novatores.ohmega.common.command.node.base.AbstractItemCommand;

public final class OhmegaBootstrap {
    public static final String MODID = "ohmega";

    private static boolean bootstrapped = false;

    public static void bootstrap() {
        if (!bootstrapped) {
            bootstrapped = true;

            // Secondary bootstrap for checking non-linearity
            Ohmega.bootstrap();

            // Bootstrap services
            OhmegaCommandNodes.bootstrap();
            OhmegaCriteriaTriggers.bootstrap();
            OhmegaDataAttachments.bootstrap();
            OhmegaDataComponents.bootstrap();
            OhmegaItems.bootstrap();
            OhmegaHooks.bootstrap();
            OhmegaNetworking.bootstrap();
            OhmegaPlatform.bootstrap();
            OhmegaServerConfig.bootstrap();

            // Lock service loading
            Ohmega.lock();

            // Register command nodes
            OhmegaCommandNodes.of(Ohmega.MODID)
                    // Common
                    .common(TypesCommand.ELEMENT_ROOT, TypesCommand::define, true)
                    // Server
                    .server(ClearCommand.ELEMENT_ROOT, ClearCommand::define, true)
                    .server(AbstractDebugCommand.ELEMENT_ROOT, DebugCommand::define, true)
                    .server(AbstractItemCommand.ELEMENT_ROOT, ItemCommand::define, true)
                    .server(ItemsCommand.ELEMENT_ROOT, ItemsCommand::define, true)
                    .server(SlotsCommand.ELEMENT_ROOT, SlotsCommand::define, true)
                    .buildAndRegister();
        } else {
            throw new IllegalStateException("Attempted to bootstrap " + OhmegaBootstrap.class + " multiple times");
        }
    }
}
