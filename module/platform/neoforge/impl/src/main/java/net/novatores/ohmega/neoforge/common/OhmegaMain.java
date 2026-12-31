package net.novatores.ohmega.neoforge.common;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.util.LogicalSide;
import net.novatores.ohmega.common.OhmegaBootstrap;
import net.novatores.ohmega.neoforge.client.OhmegaClientMain;
import net.novatores.ohmega.neoforge.common.config.OhmegaServerConfigImpl;
import net.novatores.ohmega.neoforge.common.init.OhmegaArgumentTypes;
import net.novatores.ohmega.neoforge.common.init.OhmegaCriteriaTriggersImpl;
import net.novatores.ohmega.neoforge.common.init.OhmegaDataAttachmentsImpl;
import net.novatores.ohmega.neoforge.common.init.OhmegaDataComponentsImpl;
import net.novatores.ohmega.neoforge.common.init.OhmegaItemsImpl;

@Mod(Ohmega.MODID)
public final class OhmegaMain {
    public OhmegaMain(IEventBus bus, Dist distro, ModContainer container) {
        // Bootstrap
        OhmegaBootstrap.bootstrap();

        // Config
        container.registerConfig(ModConfig.Type.SERVER, OhmegaServerConfigImpl.getSpec());

        // Registration
        OhmegaArgumentTypes.register(bus);
        OhmegaCriteriaTriggersImpl.register(bus);
        OhmegaDataAttachmentsImpl.register(bus);
        OhmegaDataComponentsImpl.register(bus);
        OhmegaItemsImpl.register(bus);

        // Custom entrypoint invocation
        Ohmega.invokeEntrypointsService(entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.COMMON, entrypoint));
        Ohmega.invokeEntrypointsService(entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.SERVER, entrypoint));

        // Client entry
        if (distro.isClient()) {
            OhmegaClientMain.bootstrap(container);
        }
    }
}
