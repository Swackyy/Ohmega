package net.novatores.ohmega.api.client.screen;

import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.navigation.FocusNavigationEvent;
import net.minecraft.client.gui.navigation.ScreenDirection;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.PreeditEvent;
import net.minecraft.client.renderer.Rect2i;
import net.novatores.ohmega.api.client.event.OhmegaClientHooks;
import net.novatores.ohmega.api.common.menu.AccessoryMenuExtension;
import org.jetbrains.annotations.ApiStatus;
import org.joml.Matrix3x2fStack;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;

/**
 * An immutable decorator class for {@link AccessoryScreenExtension} that wraps (selected) functions with
 * corresponding event invocations (and occasionally some other stuff).
 * Every screen extension will be wrapped with this class
 * @param <T> corresponding accessory menu type
 * @apiNote To make a screen extension, extend from {@link AccessoryScreenExtension} instead
 */
public final class WrappedAccessoryScreenExtension<T extends AccessoryMenuExtension> extends AccessoryScreenExtension<T> {
    private final @NonNull AccessoryScreenExtension<T> inner;
    private final @NonNull WrappedEntityRenderingExtension entityRenderingInner;

    @ApiStatus.Internal
    public WrappedAccessoryScreenExtension(@NonNull AccessoryScreenExtension<T> inner) {
        super(inner.screen, inner.menuExtension);

        this.inner = inner;
        this.entityRenderingInner = new WrappedEntityRenderingExtension(inner);
    }

    @Override
    public @NonNull LazyPosition getElementPosition() { // done
        return inner.getElementPosition();
    }

    @Override
    public boolean isActive() {
        return OhmegaClientHooks.extensionIsActive(this, inner.isActive());
    }

    @Override
    public void initExtension(@NonNull WidgetAdder adder) {
        if (!OhmegaClientHooks.extensionInitPre(this, adder)) {
            inner.initExtension(adder);

            for (AbstractWidget widget : getOverlayWidgets()) {
                screen.addWidget(widget);
            }

            OhmegaClientHooks.extensionInitPost(this, adder);
        }
    }

    @Override
    public int getWidth() {
        return OhmegaClientHooks.extensionGetWidth(this, inner.getWidth());
    }

    @Override
    public int getHeight() { // done
        return inner.getHeight();
    }

    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks) {
        if (isActive() && !OhmegaClientHooks.extensionExtractPre(this, gui)) {

            Matrix3x2fStack pose = gui.pose();

            pose.pushMatrix();

            LazyPosition position = accessoryScreen.getAccessoryExtensionPosition();

            pose.translate(position.x().get() + screen.leftPos, position.y().get() + screen.topPos);
            inner.extractRenderState(gui, mx, my, partialTicks);
            OhmegaClientHooks.extensionExtractPost(this, gui);
            pose.popMatrix();
        }
    }

    @Override
    public boolean hasClickedOutside(double mx, double my) { // done
        return inner.hasClickedOutside(mx, my);
    }

    @Override
    public void setVisible(boolean value) {
        inner.setVisible(OhmegaClientHooks.extensionSetVisible(this, value));
    }

    @Override
    public boolean areWidgetsVisible() {
        return OhmegaClientHooks.extensionAreWidgetsVisible(this, inner.areWidgetsVisible());
    }

    @Override
    public void mouseMoved(double mx, double my) {
        inner.mouseMoved(mx, my);
    }

    @Override
    public boolean mouseClicked(@NonNull MouseButtonEvent event, boolean doubleClick) {
        return inner.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseReleased(@NonNull MouseButtonEvent event) {
        return inner.mouseReleased(event);
    }

    @Override
    public boolean mouseDragged(@NonNull MouseButtonEvent event, double dx, double dy) {
        return inner.mouseDragged(event, dx, dy);
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double scrollX, double scrollY) {
        return inner.mouseScrolled(mx, my, scrollX, scrollY);
    }

    @Override
    public boolean keyPressed(@NonNull KeyEvent event) {
        return inner.keyPressed(event);
    }

    @Override
    public boolean keyReleased(@NonNull KeyEvent event) {
        return inner.keyReleased(event);
    }

    @Override
    public boolean charTyped(@NonNull CharacterEvent event) {
        return inner.charTyped(event);
    }

    @Override
    public boolean preeditUpdated(@Nullable PreeditEvent event) {
        return inner.preeditUpdated(event);
    }

    @Override
    public @Nullable ComponentPath nextFocusPath(@NonNull FocusNavigationEvent event) {
        return inner.nextFocusPath(event);
    }

    @Override
    public boolean isMouseOver(double mx, double my) {
        return inner.isMouseOver(mx, my);
    }

    @Override
    public boolean shouldTakeFocusAfterInteraction() {
        return inner.shouldTakeFocusAfterInteraction();
    }

    @Override
    public @Nullable ComponentPath getCurrentFocusPath() {
        return inner.getCurrentFocusPath();
    }

    @Override
    public @NonNull ScreenRectangle getRectangle() {
        return inner.getRectangle();
    }

    @Override
    public @NonNull ScreenRectangle getBorderForArrowNavigation(@NonNull ScreenDirection opposite) {
        return inner.getBorderForArrowNavigation(opposite);
    }

    @Override
    public int getTabOrderGroup() {
        return inner.getTabOrderGroup();
    }

    @Override
    public @NonNull ArrayList<@NonNull Rect2i> getRects() {
        return OhmegaClientHooks.extensionGetRects(this, inner.getRects());
    }

    @Override
    public @NonNull ArrayList<@NonNull SnapLine> getSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension) {
        return OhmegaClientHooks.extensionGetSnapLines(this, inner.getSnapLines(extension));
    }

    /**
     * Retrieve the internally wrapped raw {@link AccessoryScreenExtension} instance stored within this wrapper
     * @return the wrapped {@link AccessoryScreenExtension} instance stored within this class
     * @apiNote Do not use this unless you have good reason
     */
    public @NonNull AccessoryScreenExtension<T> unwrap() {
        return inner;
    }

    /**
     * Retrieve the entity rendering wrapper component of this wrapper instance
     * @return the {@link WrappedEntityRenderingExtension} component for this wrapper instance
     */
    public @NonNull WrappedEntityRenderingExtension getEntityRendering() {
        return entityRenderingInner;
    }
}
