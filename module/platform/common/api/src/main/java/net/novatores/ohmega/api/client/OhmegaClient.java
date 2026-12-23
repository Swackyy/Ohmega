package net.novatores.ohmega.api.client;

import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.common.Ohmega;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.ApiStatus;

import java.util.ServiceLoader;

/**
 * Contains some common, client-specific functions and fields used throughout the mod
 */
public final class OhmegaClient {
    public static final Logger LOGGER = LogManager.getLogger();
    public static final Identifier DEFAULT_EXTENSION_ID = Ohmega.id("default");
    public static final Identifier PACK_DARK_ID = Ohmega.id("dark");
    public static final String LINK_CROWDIN = "https://crowdin.com/project/ohmega";

    private static boolean bootstrapped = false;
    private static int nonLinearServicesCount = 0;
    private static int servicesCount = 0;
    private static boolean locked = false;

    private OhmegaClient() {}

    @ApiStatus.Internal
    public static void bootstrap() {
        if (!bootstrapped) {
            bootstrapped = true;
        } else {
            throw new IllegalStateException("Attempted to bootstrap " + OhmegaClient.class + " multiple times");
        }
    }

    @ApiStatus.Internal
    public static void lock() {
        locked = true;

        if (nonLinearServicesCount == 0) {
            LOGGER.info("Loaded {} client services", servicesCount);
        } else {
            LOGGER.info("Loaded {} client services ({} non-linear)", servicesCount, nonLinearServicesCount);
        }
    }

    @ApiStatus.Internal
    public static <T> T loadService(Class<T> clazz) {
        String serviceName = clazz.getName();

        if (!locked) {
            T impl = ServiceLoader.load(clazz).findFirst().orElseThrow(() ->
                    new RuntimeException("Could not load service '" + serviceName + "' as no implementation was found. Ensure your workspace contains Ohmega on the runtime classpath"));
            String implName = impl.getClass().getName();

            if (bootstrapped) {
                LOGGER.debug("Loaded implementation '{}' for service '{}'", implName, serviceName);
            } else {
                nonLinearServicesCount++;
                LOGGER.debug("Non-linearly loaded implementation '{}' for service '{}'", implName, serviceName);
            }

            servicesCount++;

            return impl;
        } else {
            throw new IllegalStateException("Cannot load service '" + serviceName + "' after " + OhmegaClient.class + " has been locked");
        }
    }
}
