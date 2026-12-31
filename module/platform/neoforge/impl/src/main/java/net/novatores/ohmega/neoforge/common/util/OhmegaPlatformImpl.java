package net.novatores.ohmega.neoforge.common.util;

import net.neoforged.fml.loading.FMLLoader;
import net.novatores.ohmega.api.common.util.OhmegaPlatform;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaPlatformImpl implements OhmegaPlatform.Service {
    @Override
    public boolean isModLoaded(@NonNull String modId) {
        return FMLLoader.getCurrent().getLoadingModList().getModFileById(modId) != null;
    }
}
