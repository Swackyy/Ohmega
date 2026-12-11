package com.swacky.ohmega.api.client.screen.widget;

import com.mojang.blaze3d.platform.cursor.CursorTypes;
import com.swacky.ohmega.api.client.screen.AccessoryScreenExtension;
import com.swacky.ohmega.api.client.screen.IAccessoryScreen;
import com.swacky.ohmega.api.client.screen.LazyPosition;
import com.swacky.ohmega.api.common.Ohmega;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractScrollArea;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;

/**
 * An implementation of {@link AbstractScrollArea} that accepts a constant content height to use.
 * This is useful for accessory extensions as they are always re-initialised on config changes automatically
 * @apiNote To make the mouse scrolling functionality work, override {@link AccessoryScreenExtension#mouseScrolled(double, double, double, double)},
 * and return a call to {@link #mouseScrolled(double, double, double, double)}
 */
public class ExtensionRelativeScrollArea extends AbstractScrollArea {
    public static final @NonNull Identifier DEFAULT_BACKGROUND_SPRITE = Ohmega.id("widget/accessory_extension/scroll_area/background");
    public static final @NonNull Identifier DEFAULT_SCROLLER_SPRITE = Ohmega.id("widget/accessory_extension/scroll_area/scroller");
    public static final @NonNull Identifier DEFAULT_SCROLLER_DISABLED_SPRITE = Ohmega.id("widget/accessory_extension/scroll_area/scroller_disabled");

    protected final @NonNull AbstractContainerScreen<?> screen;
    protected final @NonNull IAccessoryScreen accessoryScreen;
    private final @NonNull LazyPosition position;
    private final int contentHeight;
    private final @NonNull DoubleConsumer callback;

    /**
     * Constructs an extension relative scroll area with no default behaviour
     * @param screen parent screen
     * @param position desired position for the widget, will auto-adjust
     * @param width width of the widget
     * @param height height of the widget
     * @param component a {@link Component} that will be used for narration
     * @param settings configuration options for the scrollbar, possibly see {@link AbstractScrollArea#defaultSettings(int)}
     * @param contentHeight total height of the content for this scroll area
     * @param callback a callback function reference to invoke when calling {@link #setScrollAmount(double)}
     */
    public ExtensionRelativeScrollArea(@NonNull AbstractContainerScreen<?> screen, @NonNull LazyPosition position, int width, int height,
                                       @NonNull Component component, @NonNull ScrollbarSettings settings, int contentHeight,
                                       @NonNull DoubleConsumer callback) {
        super(position.x().get(), position.y().get(), width, height, component, settings);

        this.screen = screen;
        this.accessoryScreen = (IAccessoryScreen) screen;
        this.position = position;
        this.contentHeight = contentHeight;
        this.callback = callback;
    }

    /**
     * Constructs an extension relative scroll area with a scrolled slot index offset callback
     * @param screen parent screen
     * @param position desired position for the widget, will auto-adjust
     * @param width width of the widget
     * @param height height of the widget
     * @param settings configuration options for the scrollbar, possibly see {@link AbstractScrollArea#defaultSettings(int)}
     * @param contentHeight total height of the content for this scroll area
     * @param callback a callback function reference to invoke when calling {@link #setScrollAmount(double)}.
     *                 The provided value is an integer slot index offset and not the raw scroll amount
     */
    public ExtensionRelativeScrollArea(@NonNull AbstractContainerScreen<?> screen, @NonNull LazyPosition position, int width, int height,
                                       @NonNull ScrollbarSettings settings, int rowHeight, int contentHeight, @NonNull IntConsumer callback) {
        this(screen, position, width, height, CommonComponents.EMPTY, settings, contentHeight, scrollAmount ->
                callback.accept((int) Math.round(scrollAmount / rowHeight)));
    }

    /**
     * Constructs an extension relative scroll area with a scrolled slot index offset callback
     * @param screen parent screen
     * @param position desired position for the widget, will auto-adjust
     * @param width width of the widget
     * @param visibleRows number of rows that are visible at a given time, used to compute {@code height} and {@code contentHeight} parameters
     * @param settingsFactory factory for creating configuration options for the scrollbar, possibly see {@link AbstractScrollArea#defaultSettings(int)}
     * @param rowHeight the height of one single row of the content
     * @param callback a callback function reference to invoke when calling {@link #setScrollAmount(double)}.
     *                 The provided value is an integer slot index offset and not the raw scroll amount
     */
    public ExtensionRelativeScrollArea(@NonNull AbstractContainerScreen<?> screen, @NonNull LazyPosition position, int width, int visibleRows,
                                       @NonNull SettingsFactory settingsFactory, int rowHeight, @NonNull IntConsumer callback) {
        this(screen, position, width, visibleRows * rowHeight, settingsFactory.construct(width, rowHeight), rowHeight, rowHeight * visibleRows,
                callback);
    }

    @Override
    public boolean mouseClicked(@NonNull MouseButtonEvent event, boolean doubleClick) {
        if (updateScrolling(event)) {
            return true;
        }

        return super.mouseClicked(event, doubleClick);
    }

    @Override
    protected int scrollBarX() {
        return super.scrollBarX() + 2;
    }

    @Override
    public int scrollBarY() {
        return super.scrollBarY() + 2;
    }

    @Override
    public void setScrollAmount(double scrollAmount) {
        super.setScrollAmount(scrollAmount);
        callback.accept(scrollAmount());
    }

    @Override
    protected int contentHeight() {
        return contentHeight;
    }

    @Override
    protected void extractWidgetRenderState(@NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks) {
        if (scrollable()) {
            int scrollbarX = scrollBarX();
            int scrollerHeight = scrollerHeight();

            gui.blitSprite(RenderPipelines.GUI_TEXTURED, scrollbarSettings.backgroundSprite(), scrollbarX, getY(), width, height);
            gui.blitSprite(RenderPipelines.GUI_TEXTURED, scrollbarSettings.scrollerSprite(), scrollbarX,  scrollBarY(), scrollbarWidth(), scrollerHeight);
            if (isOverScrollbar(mx, my)) {
                if (scrolling) {
                    gui.requestCursor(CursorTypes.RESIZE_NS);
                } else {
                    gui.requestCursor(CursorTypes.POINTING_HAND);
                }
            }
        } else if (scrollbarSettings.disabledScrollerSprite() != null) {
            int scrollbarX = scrollBarX();
            int scrollerHeight = scrollerHeight();

            gui.blitSprite(RenderPipelines.GUI_TEXTURED, scrollbarSettings.backgroundSprite(), scrollbarX, getY(), width, height);
            gui.blitSprite(RenderPipelines.GUI_TEXTURED, scrollbarSettings.disabledScrollerSprite(), scrollbarX, getY(), scrollbarWidth() - 2,
                    scrollerHeight - 2);

            if (isOverScrollbar(mx, my)) {
                gui.requestCursor(CursorTypes.NOT_ALLOWED);
            }
        }
    }

    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks) {
        LazyPosition extensionPosition = accessoryScreen.getAccessoryExtensionPosition();

        setX(position.x().get() + screen.leftPos + extensionPosition.x().get());
        setY(position.y().get() + screen.topPos + extensionPosition.y().get());
        super.extractRenderState(gui, mx, my, partialTicks);
    }

    @Override
    protected void updateWidgetNarration(@NonNull NarrationElementOutput output) {
        defaultButtonNarrationText(output);
    }

    @FunctionalInterface
    public interface SettingsFactory {
        /**
         * Constructs a {@link AbstractScrollArea.ScrollbarSettings} instance, provided the {@code width} and {@code scrollRate}
         * @param width pixel width of the scroll-bar
         * @param scrollRate scrolling rate modifier
         * @return newly constructed settings instance
         */
        @NonNull ScrollbarSettings construct(int width, int scrollRate);
    }
}
