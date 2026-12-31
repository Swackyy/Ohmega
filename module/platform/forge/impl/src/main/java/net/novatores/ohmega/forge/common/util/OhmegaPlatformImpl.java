package net.novatores.ohmega.forge.common.util;

import net.minecraftforge.fml.ModList;
import net.novatores.ohmega.api.common.util.OhmegaPlatform;
import org.jspecify.annotations.NonNull;

@SuppressWarnings("unused")
public final class OhmegaPlatformImpl implements OhmegaPlatform.Service {
    @Override
    public boolean isModLoaded(@NonNull String modId) {
        return ModList.isLoaded(modId);
    }
}
