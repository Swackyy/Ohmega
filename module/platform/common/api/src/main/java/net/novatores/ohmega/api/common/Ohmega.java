package net.novatores.ohmega.api.common;

import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.common.util.LogicalSide;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ServiceLoader;
import java.util.function.Consumer;

/**
 * Contains some common functions and fields used throughout the mod
 */
public final class Ohmega {
    public static final @NonNull String MODID = "ohmega";
    public static final @NonNull Logger LOGGER = LogManager.getLogger();
    public static final @NonNull String EXCEPTION_MESSAGE_BUILDER_BUILT = "Cannot register command nodes after the builder has been built";
    public static final @NonNull String EXCEPTION_MESSAGE_UNIMPLEMENTED_DUCK =
            "This duck method was called without a defined functional method body. It should be implemented by the injecting Mixin";

    private static boolean bootstrapped = false;
    private static int nonLinearServicesCount = 0;
    private static int servicesCount = 0;
    private static boolean locked = false;

    private Ohmega() {}

    @ApiStatus.Internal
    public static void bootstrap() {
        if (!bootstrapped) {
            bootstrapped = true;
        } else {
            throw new IllegalStateException("Attempted to bootstrap " + Ohmega.class + " multiple times");
        }
    }

    @ApiStatus.Internal
    public static void lock() {
        locked = true;

        if (nonLinearServicesCount == 0) {
            LOGGER.info("Loaded {} services", servicesCount);
        } else {
            LOGGER.info("Loaded {} services ({} non-linear)", servicesCount, nonLinearServicesCount);
        }
    }

    @ApiStatus.Internal
    public static <T> @NonNull T loadService(@NonNull Class<@NonNull T> clazz) {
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
            throw new IllegalStateException("Cannot load service '" + serviceName + "' after " + Ohmega.class + " has been locked");
        }
    }

    @ApiStatus.Internal
    public static void invokeEntrypoint(@Nullable LogicalSide metadataSide, @NonNull IOhmegaEntrypoint entrypoint) {
        Class<? extends IOhmegaEntrypoint> clazz = entrypoint.getClass();
        OhmegaEntrypoint annotation;

        if (clazz.isAnnotationPresent(OhmegaEntrypoint.class)) {
            annotation = clazz.getAnnotation(OhmegaEntrypoint.class);
        } else {
            entrypoint.invoke();
            return;
        }

        LogicalSide annotationSide = annotation.value();
        String name = clazz.getName();

        if (annotationSide == metadataSide) {
            try {
                entrypoint.invoke();
            } catch (Exception e) {
                throw new RuntimeException("Entrypoint '" + name + "' could not be invoked", e);
            }
        }
    }

    @ApiStatus.Internal
    public static void invokeEntrypointsService(@NonNull Consumer<@NonNull IOhmegaEntrypoint> invoker) {
        ServiceLoader.load(IOhmegaEntrypoint.class).forEach(invoker);
    }

    /**
     * Constructs an {@link Identifier} with Ohmega's namespace
     * @param path identifier path
     * @return an {@link Identifier} instance of {@code <Ohmega.MODID>:<path>}
     */
    public static @NonNull Identifier id(@NonNull String path) {
        return Identifier.fromNamespaceAndPath(Ohmega.MODID, path);
    }
}
