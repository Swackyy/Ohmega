package net.novatores.ohmega.api.client.screen;

import it.unimi.dsi.fastutil.doubles.DoubleDoublePair;
import it.unimi.dsi.fastutil.ints.IntIntPair;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.screen.widget.IEditUiElement;
import net.novatores.ohmega.api.client.screen.widget.ToggleVisibilityButton;
import net.novatores.ohmega.api.client.ui.AccessoryExtensions;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.function.Consumer;

/**
 * A way to add extra slots and functionality to the default inventory.
 * This does not override any vanilla behaviour such as inventory slots, it is purely an extension
 */
public abstract class AccessoryScreenExtension<T extends AccessoryMenuExtension> implements IEditUiElement {
    protected final @NonNull AbstractContainerScreen<?> screen;
    protected final @NonNull IAccessoryScreen accessoryScreen;
    protected final @NonNull T menuExtension;
    private final @NonNull ArrayList<@NonNull AbstractWidget> overlayWidgets = new ArrayList<>();

    /**
     * Constructs an instance of this screen extension, called internally by Ohmega.
     * Your constructor of this should be what you pass to {@link AccessoryExtensions#registerExtension(Identifier, AccessoryMenuExtension.Factory, Factory)}
     * as the screen factory, to be constructed when necessary
     * @param screen the parent screen
     * @param menuExtension the corresponding parent menu's {@link AccessoryMenuExtension}
     */
    public AccessoryScreenExtension(@NonNull AbstractContainerScreen<?> screen, @NonNull T menuExtension) {
        this.screen = screen;
        this.accessoryScreen = (IAccessoryScreen) screen;
        this.menuExtension = menuExtension;
    }

    /**
     * Retrieve the parent screen for this accessory extension instance
     * @return the parent screen where the extension will be added onto
     */
    public @NonNull AbstractContainerScreen<?> getScreen() {
        return screen;
    }

    /**
     * Get the {@link IAccessoryScreen} cast version of {@link #getScreen()}
     * @return the parent {@link IAccessoryScreen} this extension belongs to
     */
    public @NonNull IAccessoryScreen getAccessoryScreen() {
        return accessoryScreen;
    }

    /**
     * Get the corresponding parent screen's menu extension
     * @return the parent menu's {@link AccessoryScreenExtension}
     */
    public @NonNull AccessoryMenuExtension getMenuExtension() {
        return menuExtension;
    }

    /**
     * Gets the list of widgets to render as an overlay, above (usually) all other rendering.
     * These are added through {@link #initExtension(WidgetAdder)} by calling {@link WidgetAdder#addOverlay(AbstractWidget)}
     * @return list of widgets to render after most other things
     */
    public final @NonNull ArrayList<@NonNull AbstractWidget> getOverlayWidgets() {
        return overlayWidgets;
    }

    /**
     * Used to add widgets or execute other setup code for the screen, equivalent to {@link AbstractContainerScreen#init()}
     * @param adder a utility to add widgets to the GUI
     * @apiNote You should set all variables dependent on the number of accessory slots here,
     * as Ohmega will reinvoke this method when the accessory extension's slots are mutated
     */
    public abstract void initExtension(WidgetAdder adder);

    /**
     * Get the width of the extension
     * @return width of this accessory extension
     */
    public abstract int getWidth();

    /**
     * Get the height of the extension
     * @return height of this accessory extension
     */
    public abstract int getHeight();

    /**
     * Extract render data for the accessory extension, called in {@link AbstractContainerScreen#extractBackground(GuiGraphicsExtractor, int, int, float)}.
     * The current pose is relative to the user's (adjusted) defined coordinates for the extension
     * @param gui graphics extractor
     */
    public abstract void extractExtension(GuiGraphicsExtractor gui);

    /**
     * Checks if the mouse is over the accessory extension
     * @param mx mouse x relative to the extension
     * @param my mouse y relative to the extension
     * @return {@code true} if the mouse is within the extension's bounds, {@code false} otherwise
     */
    public abstract boolean isMouseOver(double mx, double my);

    /**
     * Check if the player has clicked outside the accessory extension bounds.
     * Calls have been automatically implemented for {@link AbstractContainerScreen} and {@link AbstractRecipeBookScreen}
     * @param mx mouse x relative to the extension
     * @param my mouse y relative to the extension
     * @return {@code true} if the player is found to have clicked outside the extension's bounds, {@code false} otherwise
     * @apiNote
     * <ul>
     *     <li>You do not need to account for being out of bounds for the parent screen, that will be automatically handled for you</li>
     *     <li>Parameters are relative to the top left of the extension, not the parent screen</li>
     * </ul>
     */
    public boolean hasClickedOutside(double mx, double my) {
        return !isMouseOver(mx, my);
    }

    /**
     * Retrieve the x and y coordinate offsets for the accessory extension.
     * Used in:
     * <ul>
     *     <li>{@link #convertToGlobalCoordinates(int, int)}</li>
     *     <li>{@link #convertToGlobalCoordinates(double, double)}</li>
     *     <li>{@link #convertToLocalCoordinates(int, int)}</li>
     *     <li>{@link #convertToLocalCoordinates(double, double)}</li>
     * </ul>
     * @return a pair of the x and y (respective) coordinate offsets, mainly for use in coordinate space conversions
     */
    protected IntIntPair getCoordinateOffset() {
        LazyPosition position = accessoryScreen.getAccessoryExtensionPosition();

        return IntIntPair.of(position.x().get() + screen.leftPos, position.y().get() + screen.topPos);
    }

    /**
     * Converts given accessory extension-local coordinates to global/screen coordinates
     * @param x extension-relative x-coordinate
     * @param y extension-relative y-coordinate
     * @return a pair of the converted accessory global/screen coordinates x and y coordinates
     */
    public IntIntPair convertToGlobalCoordinates(int x, int y) {
        IntIntPair offset = getCoordinateOffset();

        return IntIntPair.of(x + offset.firstInt(), y + offset.secondInt());
    }

    /**
     * Converts given accessory extension-local coordinates to global/screen coordinates
     * @param x extension-relative x-coordinate
     * @param y extension-relative y-coordinate
     * @return a pair of the converted accessory global/screen coordinates x and y coordinates
     */
    public DoubleDoublePair convertToGlobalCoordinates(double x, double y) {
        IntIntPair offset = getCoordinateOffset();

        return DoubleDoublePair.of(x + offset.firstInt(), y + offset.secondInt());
    }

    /**
     * Converts given screen coordinates to accessory extension-relative coordinates
     * @param x raw screen x-coordinate
     * @param y raw screen y-coordinate
     * @return a pair of the converted accessory extension-relative x and y coordinates
     */
    public IntIntPair convertToLocalCoordinates(int x, int y) {
        IntIntPair offset = getCoordinateOffset();

        return IntIntPair.of(x - offset.firstInt(), y - offset.secondInt());
    }

    /**
     * Converts given screen coordinates to accessory extension-relative coordinates
     * @param x raw screen x-coordinate
     * @param y raw screen y-coordinate
     * @return a pair of the converted accessory extension-relative x and y coordinates
     */
    public DoubleDoublePair convertToLocalCoordinates(double x, double y) {
        IntIntPair offset = getCoordinateOffset();

        return DoubleDoublePair.of(x - offset.firstInt(), y - offset.secondInt());
    }

    /**
     * Get the actual width added with the extension on the left side
     * @return total width that lies over the current screen's leftmost boundary
     */
    public final int getExtraWidthLeft() {
        return Math.clamp(-accessoryScreen.getAccessoryExtensionPosition().x().get(), 0, getWidth());
    }

    /**
     * Get the actual width added with the extension on the right side
     * @return total width that lies over the current screen's rightmost boundary
     */
    public final int getExtraWidthRight() {
        int width = getWidth();

        return Math.clamp(accessoryScreen.getAccessoryExtensionPosition().x().get() + width - screen.imageWidth, 0, width);
    }

    /**
     * Get the actual height added with the extension on the top side
     * @return total height that lies over the current screen's topmost boundary
     */
    public final int getExtraHeightTop() {
        return Math.clamp(-accessoryScreen.getAccessoryExtensionPosition().y().get(), 0, getHeight());
    }

    /**
     * Get the actual height added with the extension on the bottom side
     * @return total height that lies over the current screen's bottommost boundary
     */
    public final int getExtraHeightBottom() {
        int height = getHeight();

        return Math.clamp(accessoryScreen.getAccessoryExtensionPosition().y().get() + height - screen.imageHeight, 0, height);
    }

    /**
     * Get the actual width added with the extension
     * @return total width that lies over the current screen's boundaries
     */
    // todo: some references to this are wrong (may still be true, idk)
    public final int getExtraWidth() {
        return getExtraWidthLeft() + getExtraWidthRight();
    }

    /**
     * Get the actual height added with the extension
     * @return total height that lies over the current screen's boundaries
     */
    // todo: some references to this are wrong (may still be true, idk)
    public final int getExtraHeight() {
        return getExtraHeightTop() + getExtraHeightBottom();
    }

    /**
     * A callback from the parent screen to mouse scrolling
     * @param mx mouse x relative to the parent screen
     * @param my mouse y relative to the parent screen
     * @param scrollX x-axis scroll amount
     * @param scrollY y-axis scroll amount
     * @return {@code true} if some scrolling action succeeded, and to "consume" the action, {@code false} otherwise
     * @apiNote
     * <ul>
     *     <li>
     *         This method is only called when {@link AbstractContainerScreen#mouseScrolled(double, double, double, double)} returns {@code false}
     *     </li>
     *     <li>
     *         No checking is done to verify that the mouse is hovering over the accessory extension,
     *         Ohmega leaves all functionality completely up to the extension's implementation
     *     </li>
     *     <li>
     *         Widgets' scrolling methods are not called for {@link AbstractContainerScreen}s.
     *         Any widgets you want to have scrolling behaviour must be called here
     *     </li>
     * </ul>
     */
    public boolean mouseScrolled(double mx, double my, double scrollX, double scrollY) {
        return false;
    }

    /**
     * A per-extension function that determines whether the extension should be shown.
     * If you want to check this, call {@link IAccessoryScreen#isAccessoryExtensionVisible()} instead
     * @return {@code true} if the accessory extension should be displayed, {@code false} otherwise
     */
    public final boolean isVisible() {
        return menuExtension.getAccessoryMenu().isAccessoryExtensionVisible();
    }

    /**
     * Change the visibility of the accessory extension
     * @param value {@code true} to make the extension visible, {@code false} to hide it
     */
    public void setVisible(boolean value) {
        if (OhmegaClientConfig.getData().compatibilityMode().get() && menuExtension.getAccessoryMenu().isAccessoryExtensionVisible() != value) {
            if (value) {
                screen.imageWidth += getExtraWidth();
                screen.imageHeight += getExtraHeight();
            } else {
                screen.imageWidth -= getExtraWidth();
                screen.imageHeight -= getExtraHeight();
            }

            screen.init(screen.width, screen.height);
        }

        menuExtension.getAccessoryMenu().setAccessoryExtensionVisible(value);
    }

    /**
     * A way to dictate whether we should render extension widgets.
     * The visibility of the extension itself also relies on this
     * @return {@code true} if extension widgets should be rendered, {@code false} otherwise
     */
    public boolean areWidgetsVisible() {
        return true;
    }

    @Override
    public final @NonNull LazyPosition getElementPosition() {
        return accessoryScreen.getAccessoryExtensionPosition();
    }

    @Override
    public final boolean isActive() {
        return accessoryScreen.isAccessoryExtensionVisible();
    }

    /**
     * A helper class to easily add widgets to the parent screen of the extension
     */
    public static final class WidgetAdder {
        private final @NonNull AccessoryScreenExtension<?> extension;
        private final @NonNull Consumer<@NonNull AbstractWidget> consumer;

        /**
         * Creates a new instance, called internally
         * @param extension the accessory screen extension instance
         * @param consumer a callback to add widgets
         */
        public WidgetAdder(@NonNull AccessoryScreenExtension<?> extension, @NonNull Consumer<@NonNull AbstractWidget> consumer) {
            this.extension = extension;
            this.consumer = consumer;
        }

        /**
         * Simply add a widget to the screen
         * @param widget generic widget to add
         */
        public void add(@NonNull AbstractWidget widget) {
            consumer.accept(widget);
        }

        /**
         * Simply add a widget to the screen that will be rendered after (usually) everything else
         * @param widget generic widget to add
         * @apiNote Overlay widgets are also only rendered when the accessory extension is visible,
         * see {@link IAccessoryScreen#isAccessoryExtensionVisible()}
         */
        public void addOverlay(@NonNull AbstractWidget widget) {
            extension.overlayWidgets.add(widget);
        }

        /**
         * Adds a toggle visibility button corresponding to a given slot index to allow toggling rendering visibility for that slot
         * @param index the slot or entry index for visibility toggling
         * @param x initial x-coordinate of this button
         * @param y initial y-coordinate of this button
         * @apiNote This also adds an accessory slot offset listener so that when moving the slots themselves, the buttons will follow
         */
        public void addToggleVisibilityButton(int index, int x, int y) {
            ArrayList<@NonNull AccessorySlot> slots = extension.menuExtension.getAccessoryMenu().getSlots();

            if (slots != null) {
                AccessorySlot slot = slots.get(index);
                ToggleVisibilityButton button = new ToggleVisibilityButton(extension.screen, extension.menuExtension.getPlayer(), index, x, y, slot);

                addOverlay(button);
                slot.addOffsetListener(button::applyOffset);
            }
        }
    }

    @FunctionalInterface
    public interface Factory<T extends AccessoryMenuExtension> {
        @NonNull AccessoryScreenExtension<T> construct(@NonNull AbstractContainerScreen<?> screen, @NonNull T menuExtension);
    }
}
