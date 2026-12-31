package net.novatores.ohmega.fabric.compat.polymer;

import eu.pb4.polymer.core.api.other.PolymerComponent;
import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;
import net.novatores.ohmega.api.common.IOhmegaEntrypoint;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.OhmegaCommandNodes;
import net.novatores.ohmega.api.common.init.OhmegaDataComponents;
import net.novatores.ohmega.api.common.util.OhmegaPlatform;
import net.novatores.ohmega.fabric.compat.polymer.command.node.OpenCommand;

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
