package net.novatores.ohmega.neoforge.client;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.util.LogicalSide;
import net.novatores.ohmega.client.OhmegaClientBootstrap;
import net.novatores.ohmega.client.screen.widget.CrowdinButton;
import net.novatores.ohmega.neoforge.client.config.OhmegaClientConfigImpl;

public final class OhmegaClientMain {
    public static void bootstrap(ModContainer container) {
        // Bootstrap
        OhmegaClientBootstrap.bootstrap();

        // Config
        container.registerConfig(ModConfig.Type.CLIENT, OhmegaClientConfigImpl.getSpec());
        container.registerExtensionPoint(IConfigScreenFactory.class, (container0, parentScreen) -> {
            ConfigurationScreen configScreen = new ConfigurationScreen(container0, parentScreen);

            configScreen.addRenderableWidget(new CrowdinButton(configScreen));
            return configScreen;
        });

        // Custom entrypoint invocation
        Ohmega.invokeEntrypointsService(entrypoint -> Ohmega.invokeEntrypoint(LogicalSide.COMMON, entrypoint));
    }
}
