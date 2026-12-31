package net.novatores.ohmega.fabric.compat.figura.client;

import net.novatores.ohmega.api.common.IOhmegaEntrypoint;
import net.novatores.ohmega.api.common.util.OhmegaPlatform;
import net.novatores.ohmega.fabric.compat.figura.client.event.OhmegaFiguraClientEvents;

public final class OhmegaFiguraClientMain implements IOhmegaEntrypoint {
    @Override
    public void invoke() {
        if (OhmegaPlatform.isModLoaded("figura")) {
            OhmegaFiguraClientEvents.bootstrap();
        }
    }
}
