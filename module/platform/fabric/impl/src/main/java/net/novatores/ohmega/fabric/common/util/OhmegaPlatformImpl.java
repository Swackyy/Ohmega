package net.novatores.ohmega.fabric.common.util;

import net.fabricmc.loader.api.FabricLoader;
import net.novatores.ohmega.api.common.util.OhmegaPlatform;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaPlatformImpl implements OhmegaPlatform.Service {
    @Override
    public boolean isModLoaded(@NonNull String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }
}
