package com.swacky.ohmega.compat.figura.client;

import com.swacky.ohmega.api.common.IOhmegaEntrypoint;
import com.swacky.ohmega.api.common.util.OhmegaPlatform;
import com.swacky.ohmega.compat.figura.client.event.OhmegaFiguraClientEvents;

public final class OhmegaFiguraClientMain implements IOhmegaEntrypoint {
    @Override
    public void invoke() {
        if (OhmegaPlatform.isModLoaded("figura")) {
            OhmegaFiguraClientEvents.bootstrap();
        }
    }
}
