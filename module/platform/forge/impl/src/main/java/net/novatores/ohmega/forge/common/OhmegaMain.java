package net.novatores.ohmega.forge.common;

import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.util.LogicalSide;
import net.novatores.ohmega.common.OhmegaBootstrap;
import net.novatores.ohmega.forge.client.OhmegaClientMain;
import net.novatores.ohmega.forge.common.config.OhmegaServerConfigImpl;
import net.novatores.ohmega.forge.common.init.OhmegaArgumentTypes;
import net.novatores.ohmega.forge.common.init.OhmegaCriteriaTriggersImpl;
import net.novatores.ohmega.forge.common.init.OhmegaDataComponentsImpl;
import net.novatores.ohmega.forge.common.init.OhmegaItemsImpl;
import net.novatores.ohmega.forge.common.network.OhmegaNetworkingImpl;

@Mod(Ohmega.MODID)
public final class OhmegaMain {
    public OhmegaMain(FMLJavaModLoadingContext context) {
        // Bootstrap
        OhmegaBootstrap.bootstrap();
        OhmegaNetworkingImpl.bootstrap();

        // Config
        context.registerConfig(ModConfig.Type.SERVER, OhmegaServerConfigImpl.getSpec());

        // Registration
        BusGroup group = context.getModBusGroup();

        OhmegaArgumentTypes.register(group);
        OhmegaCriteriaTriggersImpl.register(group);
        OhmegaDataComponentsImpl.register(group);
        OhmegaItemsImpl.register(group);

        // Custom entrypoint invocation
        Ohmega.invokeEntrypointsService(entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.COMMON, entrypoint));
        Ohmega.invokeEntrypointsService(entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.SERVER, entrypoint));

        // Client entry
        if (FMLEnvironment.dist.isClient()) {
            OhmegaClientMain.bootstrap(context);
        }
    }
}
