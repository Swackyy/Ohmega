package com.swacky.ohmega.common;

import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.util.LogicalSide;
import com.swacky.ohmega.client.OhmegaClientMain;
import com.swacky.ohmega.common.config.OhmegaServerConfigImpl;
import com.swacky.ohmega.common.init.OhmegaArgumentTypes;
import com.swacky.ohmega.common.init.OhmegaCriteriaTriggersImpl;
import com.swacky.ohmega.common.init.OhmegaDataComponentsImpl;
import com.swacky.ohmega.common.init.OhmegaItemsImpl;
import com.swacky.ohmega.common.network.OhmegaNetworkingImpl;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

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