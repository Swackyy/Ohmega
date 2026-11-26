package com.swacky.ohmega.compat.polymer;

import com.swacky.ohmega.api.common.IOhmegaEntrypoint;
import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.command.OhmegaCommandNodes;
import com.swacky.ohmega.api.common.init.OhmegaDataComponents;
import com.swacky.ohmega.api.common.util.OhmegaPlatform;
import com.swacky.ohmega.compat.polymer.command.node.OpenCommand;
import eu.pb4.polymer.core.api.other.PolymerComponent;
import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;

public final class OhmegaPolymerMain implements IOhmegaEntrypoint {
    @Override
    public void invoke() {
        if (OhmegaPlatform.isModLoaded("polymer-core")) {
            PolymerResourcePackUtils.addModAssets(Ohmega.MODID);
            PolymerComponent.registerDataComponent(
                    OhmegaDataComponents.getAccessoryActiveModifiers(),
                    OhmegaDataComponents.getActive(),
                    OhmegaDataComponents.getSlotIndex(),
                    OhmegaDataComponents.getSlotActiveModifiers());

            // Commands
            OhmegaCommandNodes.of(Ohmega.MODID)
                    .server(null, OpenCommand::define, false)
                    .server(OpenCommand.ELEMENT_ROOT, OpenCommand::define, false) // For now, no help node
                    .buildAndRegister();
        }
    }
}
