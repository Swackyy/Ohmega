package com.swacky.ohmega.common.util;

import com.swacky.ohmega.api.common.util.OhmegaPlatform;
import net.neoforged.fml.loading.FMLLoader;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaPlatformImpl implements OhmegaPlatform.Service {
    @Override
    public boolean isModLoaded(@NonNull String modId) {
        return FMLLoader.getCurrent().getLoadingModList().getModFileById(modId) != null;
    }
}
