package com.swacky.ohmega.common;

import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.command.OhmegaCommandNodes;
import com.swacky.ohmega.api.common.config.OhmegaServerConfig;
import com.swacky.ohmega.api.common.event.OhmegaHooks;
import com.swacky.ohmega.api.common.init.OhmegaCriteriaTriggers;
import com.swacky.ohmega.api.common.init.OhmegaDataAttachments;
import com.swacky.ohmega.api.common.init.OhmegaDataComponents;
import com.swacky.ohmega.api.common.network.OhmegaNetworking;
import com.swacky.ohmega.api.common.util.OhmegaPlatform;
import com.swacky.ohmega.common.command.node.ClearCommand;
import com.swacky.ohmega.common.command.node.DebugCommand;
import com.swacky.ohmega.common.command.node.ItemCommand;
import com.swacky.ohmega.common.command.node.ItemsCommand;
import com.swacky.ohmega.common.command.node.SlotsCommand;
import com.swacky.ohmega.common.command.node.TypesCommand;
import com.swacky.ohmega.common.command.node.base.AbstractDebugCommand;
import com.swacky.ohmega.common.command.node.base.AbstractItemCommand;
import com.swacky.ohmega.api.common.init.OhmegaItems;

public final class OhmegaBootstrap {
    public static final String MODID = "ohmega";

    private static boolean bootstrapped = false;

    public static void bootstrap() {
        if (!bootstrapped) {
            bootstrapped = true;

            // Secondary bootstrap for checking non-linearity
            Ohmega.bootstrap();

            // Bootstrap services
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
