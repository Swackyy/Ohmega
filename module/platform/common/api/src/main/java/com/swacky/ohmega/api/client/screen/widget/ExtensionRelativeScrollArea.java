package com.swacky.ohmega.api.client.screen.widget;

import com.swacky.ohmega.api.client.screen.AccessoryScreenExtension;
import com.swacky.ohmega.api.client.screen.IAccessoryScreen;
import com.swacky.ohmega.api.client.screen.LazyPosition;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractScrollArea;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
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
    protected final @NonNull AbstractContainerScreen<?> screen;
    protected final @NonNull IAccessoryScreen accessoryScreen;
    private final @NonNull LazyPosition position;
    private final int contentHeight;
    private final @NonNull DoubleConsumer scrollingCallback;

    /**
     * Constructs an extension relative scroll area with no default behaviour
     * @param screen parent screen
     * @param position desired position for the widget, will auto-adjust
     * @param width width of the widget
     * @param height height of the widget
     * @param component a {@link Component} that will be used for narration
     * @param settings configuration options for the scrollbar, possibly see {@link AbstractScrollArea#defaultSettings(int)}
     * @param contentHeight total height of the content for this scroll area
     * @param scrollingCallback a callback function reference to invoke when calling {@link #setScrollAmount(double)}
     */
    public ExtensionRelativeScrollArea(@NonNull AbstractContainerScreen<?> screen, @NonNull LazyPosition position, int width, int height,
                                       @NonNull Component component, @NonNull ScrollbarSettings settings, int contentHeight,
                                       @NonNull DoubleConsumer scrollingCallback) {
        super(position.x().get(), position.y().get(), width, height, component, settings);

        this.screen = screen;
        this.accessoryScreen = (IAccessoryScreen) screen;
        this.position = position;
        this.contentHeight = contentHeight;
        this.scrollingCallback = scrollingCallback;
    }

    /**
     * Constructs an extension relative scroll area with a scrolled slot index offset callback
     * @param screen parent screen
     * @param position desired position for the widget, will auto-adjust
     * @param width width of the widget
     * @param height height of the widget
     * @param component a {@link Component} that will be used for narration
     * @param settings configuration options for the scrollbar, possibly see {@link AbstractScrollArea#defaultSettings(int)}
     * @param contentHeight total height of the content for this scroll area
     * @param scrollingCallback an integer scrolled slot index offset callback function reference to invoke when calling {@link #setScrollAmount(double)}
     */
    public ExtensionRelativeScrollArea(@NonNull AbstractContainerScreen<?> screen, @NonNull LazyPosition position, int width, int height,
                                       @NonNull Component component, @NonNull ScrollbarSettings settings, int rowHeight, int contentHeight,
                                       @NonNull IntConsumer scrollingCallback) {
        this(screen, position, width, height, component, settings, contentHeight, scrollAmount ->
                scrollingCallback.accept((int) Math.round(scrollAmount / rowHeight)));
    }

    /**
     * Constructs an extension relative scroll area with a scrolled slot index offset callback
     * @param screen parent screen
     * @param position desired position for the widget, will auto-adjust
     * @param width width of the widget
     * @param height height of the widget
     * @param component a {@link Component} that will be used for narration
     * @param rowHeight the height of one single row of the content
     * @param contentHeight total height of the content for this scroll area
     * @param scrollingCallback an integer scrolled slot index offset callback function reference to invoke when calling {@link #setScrollAmount(double)}.
     *                          Total and visible rows are calculated from {@code height} and {@code contentHeight} parameters,
     *                          using the supplied {@code rowHeight}
     */
    public ExtensionRelativeScrollArea(@NonNull AbstractContainerScreen<?> screen, @NonNull LazyPosition position, int width, int height,
                                       @NonNull Component component, int rowHeight, int contentHeight, @NonNull IntConsumer scrollingCallback) {
        this(screen, position, width, height, component, AbstractScrollArea.defaultSettings(rowHeight), rowHeight, contentHeight, scrollingCallback);
    }

    /**
     * Constructs an extension relative scroll area with a scrolled slot index offset callback
     * @param screen parent screen
     * @param position desired position for the widget, will auto-adjust
     * @param width width of the widget
     * @param component a {@link Component} that will be used for narration
     * @param rowHeight the height of one single row of the content
     * @param visibleRows number of rows that are visible at any given time
     * @param totalRows number of total rows of the content
     * @param scrollingCallback an integer scrolled slot index offset callback function reference to invoke when calling {@link #setScrollAmount(double)}.
     *                          Total and visible rows are calculated from {@code height} and {@code contentHeight} parameters,
     *                          using the supplied {@code rowHeight}
     */
    public ExtensionRelativeScrollArea(@NonNull AbstractContainerScreen<?> screen, @NonNull LazyPosition position, int width, @NonNull Component component,
                                       int rowHeight, int visibleRows, int totalRows, @NonNull IntConsumer scrollingCallback) {
        this(screen, position, width, visibleRows * rowHeight, component, rowHeight, totalRows * rowHeight, scrollingCallback);
    }

    @Override
    public boolean mouseClicked(@NonNull MouseButtonEvent event, boolean doubleClick) {
        if (updateScrolling(event)) {
            return true;
        }

        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public void setScrollAmount(double scrollAmount) {
        super.setScrollAmount(scrollAmount);
        scrollingCallback.accept(scrollAmount());
    }

    @Override
    protected int contentHeight() {
        return contentHeight;
    }

    @Override
    protected void extractWidgetRenderState(@NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks) {
        extractScrollbar(gui, mx, my);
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
}
