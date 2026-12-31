package net.novatores.ohmega.neoforge.compat.rei.client;

import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.screen.ExclusionZones;
import me.shedaniel.rei.forge.REIPluginClient;
import net.novatores.ohmega.compat.rei.client.OhmegaRei;

@REIPluginClient
public final class OhmegaReiClientMain implements REIClientPlugin {
    @Override
    public void registerExclusionZones(ExclusionZones zones) {
        OhmegaRei.registerExclusionZones(zones);
    }
}
