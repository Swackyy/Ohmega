package net.novatores.ohmega.api.common.util;

import net.novatores.ohmega.api.common.Ohmega;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Platform-specific bridge for doing platform-specific things from the common module
 */
public final class OhmegaPlatform {
    private static final @NonNull Service IMPL = Ohmega.loadService(Service.class);

    private OhmegaPlatform() {}

    @ApiStatus.Internal
    public static void bootstrap() {}

    /**
     * Checks whether any mod with a given ID is loaded by the provided mod-loader
     * @param modId mod identifier to check
     * @return {@code true} if there is a mod present with the given ID, {@code false} otherwise
     */
    public static boolean isModLoaded(@NonNull String modId) {
        return IMPL.isModLoaded(modId);
    }

    @LoaderService
    public interface Service {
        boolean isModLoaded(@NonNull String modId);
    }
}
