package net.novatores.ohmega.api.client.ui;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * A unified registration and data holder for accessory extension menus and screens, and some common related methods
 */
public final class AccessoryExtensions {
    private static final @NonNull Map<@NonNull Identifier, @NonNull FactoryPair<?>> EXTENSIONS = new HashMap<>();

    private AccessoryExtensions() {}

    /**
     * Use this to register an extension type, this will then be an available option to choose from in the client config,
     * allowing you to pick which extension to use.
     * @param id identifier corresponding to the type in the config
     * @param menuFactory factory for the menu extension, will be constructed later
     * @param screenFactory factory for the screen extension, will be constructed later
     * @param <T> the menu extension type to forward to the screen extension
     */
    public static <T extends AccessoryMenuExtension> void registerExtension(
            @NonNull Identifier id, AccessoryMenuExtension.@NonNull Factory<@NonNull T> menuFactory,
            AccessoryScreenExtension.@NonNull Factory<@NonNull T> screenFactory) {
        if (!EXTENSIONS.containsKey(id)) {
            EXTENSIONS.put(id, new FactoryPair<>(menuFactory, screenFactory));
        }
    }

    /**
     * Get a set of known extensions through their {@link Identifier} keys
     * @return the extensions map keyset
     */
    public static @NonNull Set<@NonNull Identifier> getExtensionKeys() {
        return EXTENSIONS.keySet();
    }

    /**
     * Check if an extension with the given {@link Identifier} exists.
     * Used for config value validation internally, but you may also use it
     * @param id identifier to check
     * @return {@code true} if an extension with the supplied {@code id} exists, {@code false} otherwise
     */
    public static boolean exists(@Nullable Identifier id) {
        if (id != null) {
            return EXTENSIONS.containsKey(id);
        }

        return false;
    }

    @ApiStatus.Internal
    public static @NonNull AccessoryMenuExtension constructActiveMenuExtension(@NonNull AbstractContainerMenu menu, @NonNull Player player) {
        String rawId = OhmegaClientConfig.getData().accessoryExtensionId().getObjectOrThrow();
        Identifier id = Identifier.tryParse(rawId);

        if (id != null) {
            FactoryPair<?> candidate = EXTENSIONS.get(id);

            if (candidate != null) {
                return candidate.menuFactory.construct(menu, player);
            }
        }

        FactoryPair<?> fallbackCandidate = EXTENSIONS.get(OhmegaClient.DEFAULT_EXTENSION_ID);

        if (fallbackCandidate != null) {
            return fallbackCandidate.menuFactory.construct(menu, player);
        }

        throw new NullPointerException("Could not find menu factory with ID '" + rawId + "' or the default fallback with ID '" +
                OhmegaClient.DEFAULT_EXTENSION_ID + '\'');
    }

    @SuppressWarnings("unchecked")
    private static <T extends AccessoryMenuExtension> @Nullable AccessoryScreenExtension<@NonNull T> internalConstructScreenExtension(
            @Nullable FactoryPair<?> pair, @NonNull AbstractContainerScreen<?> screen, @NonNull WrappedAccessoryMenuExtension<T> menuExtension,
            @NonNull String id) {
        if (pair != null) {
            AccessoryScreenExtension.Factory<?> factoryCandidate = pair.screenFactory;

            try {
                return ((AccessoryScreenExtension.Factory<T>) factoryCandidate).construct(screen, menuExtension);
            } catch (ClassCastException e) {
                throw new RuntimeException("Screen extension registered with ID '" + id + "' is not assignable to " +
                        menuExtension.getClass().getSimpleName(), e);
            }
        }

        return null;
    }

    @ApiStatus.Internal
    public static <T extends AccessoryMenuExtension> @NonNull AccessoryScreenExtension<@NonNull T> constructActiveScreenExtension(
            @NonNull AbstractContainerScreen<?> screen, @NonNull WrappedAccessoryMenuExtension<T> menuExtension) {
        String rawId = OhmegaClientConfig.getData().accessoryExtensionId().getObjectOrThrow();
        Identifier id = Identifier.tryParse(rawId);

        if (id != null) {
            AccessoryScreenExtension<@NonNull T> candidate = internalConstructScreenExtension(EXTENSIONS.get(id), screen, menuExtension, rawId);

            if (candidate != null) {
                return candidate;
            }
        }

        AccessoryScreenExtension<@NonNull T> fallbackCandidate = internalConstructScreenExtension(
                EXTENSIONS.get(OhmegaClient.DEFAULT_EXTENSION_ID), screen, menuExtension, rawId);

        if (fallbackCandidate != null) {
            return fallbackCandidate;
        }

        throw new NullPointerException("Could not find screen factory with ID '" + rawId + "' or the default fallback with ID '" +
                OhmegaClient.DEFAULT_EXTENSION_ID + '\'');
    }

    private record FactoryPair<T extends AccessoryMenuExtension>(
            AccessoryMenuExtension.@NonNull Factory<@NonNull T> menuFactory,
            AccessoryScreenExtension.@NonNull Factory<@NonNull T> screenFactory) {}
}
