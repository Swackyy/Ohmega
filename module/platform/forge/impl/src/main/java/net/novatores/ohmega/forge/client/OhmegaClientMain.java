package net.novatores.ohmega.forge.client;

import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.util.LogicalSide;
import net.novatores.ohmega.client.OhmegaClientBootstrap;
import net.novatores.ohmega.client.model.HaloModel;
import net.novatores.ohmega.forge.api.client.model.ModelLayerRegistry;
import net.novatores.ohmega.forge.client.config.OhmegaClientConfigImpl;
import net.novatores.ohmega.forge.client.screen.ConfigurationScreen;

public final class OhmegaClientMain {
    public static void bootstrap(FMLJavaModLoadingContext context) {
        // Bootstrap
        OhmegaClientBootstrap.bootstrap();

        // Config
        context.registerConfig(ModConfig.Type.CLIENT, OhmegaClientConfigImpl.getSpec());
        context.registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class, () ->
                new ConfigScreenHandler.ConfigScreenFactory((_, parentScreen) ->
                        new ConfigurationScreen(context.getContainer(), parentScreen)));

        // Rendering
        ModelLayerRegistry.register(HaloModel.LOCATION, HaloModel::createDefinition);

        // Custom entrypoint invocation
        Ohmega.invokeEntrypointsService(entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.CLIENT, entrypoint));
    }
}
