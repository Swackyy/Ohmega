package net.novatores.ohmega.api.client.screen;

import it.unimi.dsi.fastutil.Pair;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.novatores.ohmega.api.client.config.ButtonStyle;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.event.OhmegaClientHooks;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.client.ui.AccessoryExtensions;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import net.novatores.ohmega.api.common.menu.AccessoryMenus;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.IAccessoryMenu;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.function.Consumer;

/**
 * Holds methods related to screen extensions that implement correct functionality
 * @apiNote In order for the extension to function properly, you should call:
 * <ul>
 *     <li>{@link #onConstruct(AbstractContainerScreen)}</li>
 * </ul>
 */
public final class AccessoryScreens {
    private AccessoryScreens() {}

    /**
     * Applies the offset to the {@link AccessorySlot}s so they appear in the correct place in the inventory
     * @param accessoryMenu parent menu as an {@link IAccessoryMenu}
     * @param accessoryScreen parent screen as an {@link IAccessoryScreen}
     * @param xo additional slot x-coordinate offset to apply
     * @param yo additional slot y-coordinate offset to apply
     */
    public static void applySlotOffsets(@NonNull IAccessoryMenu accessoryMenu, @NonNull IAccessoryScreen accessoryScreen, int xo, int yo) {
        ArrayList<@NonNull AccessorySlot> slots = accessoryMenu.getSlots();

        if (slots != null) {
            for (AccessorySlot slot : slots) {
                slot.applyOffset(accessoryScreen.getAccessoryExtensionPosition(), xo, yo);
            }
        }
    }

    /**
     * Applies the offset to the {@link AccessorySlot}s so they appear in the correct place in the inventory.
     * This is a shortcut method to {@link #applySlotOffsets(IAccessoryMenu, IAccessoryScreen, int, int)}, passing {@code 0} for the additional offsets
     * @param accessoryMenu parent menu as an {@link IAccessoryMenu}
     * @param accessoryScreen parent screen as an {@link IAccessoryScreen}
     */
    public static void applySlotOffsets(@NonNull IAccessoryMenu accessoryMenu, @NonNull IAccessoryScreen accessoryScreen) {
        applySlotOffsets(accessoryMenu, accessoryScreen, 0, 0);
    }

    /**
     * Check whether the current effective screen is both an accessory screen and its widgets are visible.
     * This is here as to defer loading to prevent logical side load errors when running on a dedicated server
     * @return {@code true} if we should render accessory related widgets, {@code false} otherwise
     */
    public static boolean areExtensionWidgetsVisible() {
        Screen screen = getEffectiveScreen();

        if (screen instanceof IAccessoryScreen accessoryScreen) {
            return accessoryScreen.areAccessoryExtensionWidgetsVisible();
        }

        return false;
    }

    /**
     * Asserts that the passed {@link AbstractContainerScreen} implements {@link IAccessoryScreen}, otherwise {@code throw}s
     * @param screen vanilla screen instance to assert
     * @return the cast {@link IAccessoryScreen}
     */
    public static @NonNull IAccessoryScreen assertImplementation(@NonNull AbstractContainerScreen<?> screen) {
        if (screen instanceof IAccessoryScreen accessoryScreen) {
            return accessoryScreen;
        } else {
            throw new IllegalArgumentException(
                    "Screen " + screen.getClass().getCanonicalName() + " does not implement " + IAccessoryScreen.class.getCanonicalName());
        }
    }

    /**
     * Called by {@link #onConstruct(AbstractContainerScreen)} and will usually not need to be invoked manually
     * @param screen parent screen
     * @param menuExtension the {@link AccessoryMenuExtension} attached to the parent screen's menu
     * @param accessoryScreen cast version of the {@code screen} to {@link IAccessoryScreen}
     * @return the screen extension that has been attached to the given {@link IAccessoryScreen}
     */
    public static AccessoryScreenExtension<?> attachExtension(
            @NonNull AbstractContainerScreen<?> screen, @NonNull AccessoryMenuExtension menuExtension, @NonNull IAccessoryScreen accessoryScreen) {
        AccessoryScreenExtension<?> extension = AccessoryExtensions.constructActiveScreenExtension(screen, menuExtension);

        accessoryScreen.setAccessoryExtension(extension);
        return extension;
    }

    /**
     * Initialises certain fields and other data that would usually be performed in {@link Screen#init()}
     * @param screen parent screen
     * @param extension the {@link AccessoryScreenExtension} attached to the parent screen
     * @param consumer a callback used to add widgets to the parent screen
     */
    public static void doExtensionInit(
            @NonNull Screen screen, @NonNull AccessoryScreenExtension<?> extension, @NonNull Consumer<@NonNull AbstractWidget> consumer) {
        ArrayList<AbstractWidget> overlayWidgets = extension.getOverlayWidgets();

        overlayWidgets.clear();

        AccessoryScreenExtension.WidgetAdder adder = new AccessoryScreenExtension.WidgetAdder(extension, consumer);

        if (!OhmegaClientHooks.extensionInitPre(extension, adder)) {
            extension.initExtension(adder);

            for (AbstractWidget widget : overlayWidgets) {
                screen.addWidget(widget);
            }

            OhmegaClientHooks.extensionInitPost(extension, adder);
        }
    }

    /**
     * Gets the effective {@link ButtonStyle} and {@link LazyPosition} to use for the accessory extension toggle button
     * @param accessoryScreen cast version of the {@code screen} to {@link IAccessoryScreen}
     * @param style current button style to use
     * @return a non-null {@link Pair} of the effective button style, and position to use.
     * The position is only null when the  button style is {@link ButtonStyle#HIDDEN}
     */
    public static @NonNull Pair<@NonNull ButtonStyle, @Nullable LazyPosition> getEffectiveExtensionToggleButtonValues(
            @NonNull IAccessoryScreen accessoryScreen, @NonNull ButtonStyle style) {
        LazyPosition position = accessoryScreen.getAccessoryExtensionToggleButtonPosition(style);

        if (position != null) {
            return Pair.of(style, position);
        }

        if (style != ButtonStyle.DEFAULT) {
            position = accessoryScreen.getAccessoryExtensionToggleButtonPosition(ButtonStyle.DEFAULT);

            if (position != null) {
                return Pair.of(ButtonStyle.DEFAULT, position);
            }
        }

        return Pair.of(ButtonStyle.HIDDEN, null);
    }

    /**
     * Retrieve the "effective" screen if possible.
     * In more detail, if the current forefront screen is an {@link IEmbeddingScreen}, will return {@link IEmbeddingScreen#getEmbeddedScreen()},
     * however if that fails, it will simply return {@link Gui#screen()}
     * @param screen the screen to test/extract the effective screen from
     * @return the use-effective accessory screen
     */
    public static @Nullable Screen getEffectiveScreen(@Nullable Screen screen) {
        if (screen instanceof IEmbeddingScreen embeddedScreen) {
            return embeddedScreen.getEmbeddedScreen();
        }

        return screen;
    }

    /**
     * Retrieve the "effective" screen if possible
     * @apiNote This method is just a shortcut to {@link #getEffectiveScreen(Screen)} passing the currently displayed screen as the parameter
     * @return the use-effective accessory screen
     */
    public static @Nullable Screen getEffectiveScreen() {
        return getEffectiveScreen(Minecraft.getInstance().gui.screen());
    }

    /**
     * This must be called at the end of your target screen's constructor to assign the accessory extension and add slots.
     * The logic handled here is split into separate functions above because it may be useful at times to only run parts of the construction
     * @param screen parent screen
     */
    public static void onConstruct(@NonNull AbstractContainerScreen<?> screen) {
        IAccessoryMenu accessoryMenu = AccessoryMenus.assertImplementation(screen.getMenu());
        IAccessoryScreen accessoryScreen = assertImplementation(screen);
        AccessoryMenuExtension menuExtension = accessoryMenu.getAccessoryExtension();

        if (menuExtension != null) {
            applySlotOffsets(accessoryMenu, accessoryScreen);

            AccessoryScreenExtension<?> extension = attachExtension(screen, menuExtension, accessoryScreen);

            if (OhmegaClientConfig.getData().compatibilityMode().get() && accessoryScreen.isAccessoryExtensionVisible()) {
                screen.imageWidth += extension.getExtraWidth();
                screen.imageHeight += extension.getExtraHeight();
            }
        }
    }

    /**
     * Called when slots are re-built, used to realign the slots and other renderables
     * @param accessoryMenu parent menu as an {@link IAccessoryMenu}
     */
    public static void onRebuildSlots(@NonNull IAccessoryMenu accessoryMenu) {
        if (AccessoryScreens.getEffectiveScreen() instanceof AbstractContainerScreen<?> screen) {
            IAccessoryScreen accessoryScreen = AccessoryScreens.assertImplementation(screen);

            AccessoryScreens.applySlotOffsets(accessoryMenu, accessoryScreen);

            AccessoryScreenExtension<?> extension = accessoryScreen.getAccessoryExtension();

            if (extension != null) {
                doExtensionInit(screen, extension, screen::addRenderableWidget);
            }
        }

        OhmegaKeyMappings.reloadRegisteredKeybinds(Minecraft.getInstance().options::load);
    }
}
