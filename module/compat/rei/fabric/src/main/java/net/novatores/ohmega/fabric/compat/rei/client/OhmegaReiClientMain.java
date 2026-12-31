package net.novatores.ohmega.fabric.compat.rei.client;

import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.screen.ExclusionZones;
import net.novatores.ohmega.compat.rei.client.OhmegaRei;

public final class OhmegaReiClientMain implements REIClientPlugin {
    @Override
    public void registerExclusionZones(ExclusionZones zones) {
        OhmegaRei.registerExclusionZones(zones);
    }
}
