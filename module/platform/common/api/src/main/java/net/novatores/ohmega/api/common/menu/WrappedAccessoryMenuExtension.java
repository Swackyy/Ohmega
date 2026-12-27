package net.novatores.ohmega.api.common.menu;

import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.event.OhmegaHooks;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * An immutable decorator class for {@link AccessoryMenuExtension} that wraps (selected) functions with corresponding event invocations.
 * Every menu extension will be wrapped with this class
 * @apiNote To make a menu extension, extend from {@link AccessoryMenuExtension} instead
 */
public final class WrappedAccessoryMenuExtension<T extends AccessoryMenuExtension> extends AccessoryMenuExtension {
    private final @NonNull T inner;

    @ApiStatus.Internal
    public WrappedAccessoryMenuExtension(@NonNull T inner) {
        super(inner.getMenu(), inner.getPlayer());

        this.inner = inner;
    }

    @Override
    public boolean isVisible() {
        return OhmegaHooks.menuExtensionIsVisible(this, inner.isVisible());
    }

    @Override
    public void setVisible(boolean value) {
        inner.setVisible(OhmegaHooks.menuExtensionSetVisible(this, value));
    }

    @Override
    public @NonNull AccessorySlot createSlot(int index, int x, int y) {
        return OhmegaHooks.menuExtensionCreateSlot(this, index, x, y, inner.createSlot(index, x, y));
    }

    @Override
    public void addSlots(@NonNull SlotAdder adder, @NonNull AccessoryData data) {
        if (!OhmegaHooks.menuExtensionAddSlotsPre(this, adder, data)) {
            inner.addSlots(adder, data);
            OhmegaHooks.menuExtensionAddSlotsPost(this, adder, data);
        }
    }

    /**
     * Retrieve the internally wrapped raw {@link AccessoryMenuExtension} instance stored within this wrapper
     * @return the wrapped {@link AccessoryMenuExtension} instance stored within this class
     * @apiNote Do not use this unless you have good reason
     */
    public @NonNull T unwrap() {
        return inner;
    }
}
