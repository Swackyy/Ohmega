package net.novatores.ohmega.api.client.screen;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.novatores.ohmega.api.client.config.ButtonStyle;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Implemented by {@link AbstractContainerScreen}s to allow them to have an accessory extension.
 * See {@link AccessoryScreens} for crucial implementation details
 * <p>
 * By default, this is applied by Ohmega via mixin to:
 * <ul>
 *     <li>{@link CreativeModeInventoryScreen}</li>
 *     <li>{@link InventoryScreen}</li>
 * </ul>
 * @apiNote This also contains some utility methods which you <strong>should</strong> call to implement complete functionality
 * failing to call them may cause your screen to not have an extension applied
 */
public interface IAccessoryScreen {
    // todo: use the below possibly-throwing method instead in place of this elsewhere
    /**
     * Retrieve the accessory extension bound to this screen.
     * @return bound accessory extension
     * @apiNote If using this, you should almost always check for nullability
     */
    @Nullable AccessoryScreenExtension<?> getAccessoryExtension();

    /**
     * Retrieve the (non-null) accessory extension bound to this screen or throws if {@code null}
     * @return bound accessory extension
     */
    default @NonNull AccessoryScreenExtension<?> getAccessoryExtensionOrThrow() {
        AccessoryScreenExtension<?> extension = getAccessoryExtension();

        if (extension != null) {
            return extension;
        }

        throw new NullPointerException("Accessory screen extension should not be null");
    }

    /**
     * Set the accessory extension bound to this screen.
     * This is called in {@link AccessoryScreens#onConstruct(AbstractContainerScreen)} (which you should be calling) for you
     * @param extension accessory extension to set to
     */
    void setAccessoryExtension(@NonNull AccessoryScreenExtension<?> extension);

    /**
     * The position, relative to {@link AbstractContainerScreen#leftPos}, where the extension will be placed.
     * This is implemented as a {@link LazyPosition} as to allow for changing this value via the edit UI screen
     * @return relative position to place the extension
     */
    @NonNull LazyPosition getAccessoryExtensionPosition();

    /**
     * The (x, y) position the toggle extension button will be added.
     * You should use a {@code switch} statement to handle the case for each style (handling {@link ButtonStyle#HIDDEN} is not needed,
     * and you should instead use a {@code case default} to finish)
     * @param style the button style currently in use
     * @return the position to add the toggle extension button, {@code default} branches should return {@code null}
     * @apiNote Relative to {@link AbstractContainerScreen#leftPos} and {@link AbstractContainerScreen#topPos}
     */
    @Nullable LazyPosition getAccessoryExtensionToggleButtonPosition(@NonNull ButtonStyle style);

    /**
     * A per-screen function that determines whether the extension should be shown.
     * @return {@code true} if the accessory extension should be displayed, {@code false} otherwise
     */
    default boolean isAccessoryExtensionVisible() {
        AccessoryScreenExtension<?> extension = getAccessoryExtension();

        if (extension != null) {
            return extension.isVisible() && areAccessoryExtensionWidgetsVisible();
        }

        return false;
    }

    /**
     * A per-screen function that determines whether extensions widgets should be rendered
     * @return {@code true} if extension widgets should be rendered, {@code false} otherwise
     */
    default boolean areAccessoryExtensionWidgetsVisible() {
        AccessoryScreenExtension<?> extension = getAccessoryExtension();

        if (extension != null) {
            return extension.areWidgetsVisible();
        }

        return false;
    }
}
