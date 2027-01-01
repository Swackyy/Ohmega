package net.novatores.ohmega.mixin.client;

import com.google.common.collect.Lists;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import it.unimi.dsi.fastutil.doubles.DoubleDoublePair;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.CreativeModeTab;
import net.novatores.ohmega.api.client.config.ButtonStyle;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.AccessoryScreens;
import net.novatores.ohmega.api.client.screen.IMixinAccessoryScreen;
import net.novatores.ohmega.api.client.screen.IMixinEntityRenderingScreen;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.SnapLine;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.IAccessoryMenu;
import net.novatores.ohmega.api.common.menu.IAccessorySlotProvider;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

@Mixin(CreativeModeInventoryScreen.class)
abstract class CreativeModeInventoryScreenMixin extends AbstractContainerScreen<CreativeModeInventoryScreen.ItemPickerMenu> implements
        IMixinAccessoryScreen, IMixinEntityRenderingScreen {
    @Unique
    private @Nullable WrappedAccessoryScreenExtension<?> ohmega$extension = null;

    @Shadow
    public static CreativeModeTab selectedTab;

    @Shadow
    private boolean hasClickedOutside;

    private CreativeModeInventoryScreenMixin(CreativeModeInventoryScreen.ItemPickerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public @Nullable WrappedAccessoryScreenExtension<?> getAccessoryExtension() {
        return ohmega$extension;
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public void setAccessoryExtension(@NonNull WrappedAccessoryScreenExtension<?> extension) {
        ohmega$extension = extension;
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public @NonNull LazyPosition getAccessoryExtensionPosition() {
        OhmegaClientConfig.Data data = OhmegaClientConfig.getData();

        return new LazyPosition(
                data.creativeExtensionX(),
                data.creativeExtensionY());
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public @Nullable LazyPosition getAccessoryExtensionToggleButtonPosition(@NonNull ButtonStyle style) {
        OhmegaClientConfig.Data data = OhmegaClientConfig.getData();

        return switch (style) {
            case DEFAULT -> new LazyPosition(data.creativeToggleExtensionButtonDefaultX(), data.creativeToggleExtensionButtonDefaultY());
            case LEGACY -> new LazyPosition(data.creativeToggleExtensionButtonLegacyX(), data.creativeToggleExtensionButtonLegacyY());
            case TAG_LEFT -> new LazyPosition(data.creativeToggleExtensionButtonTagLeftX(), data.creativeToggleExtensionButtonTagLeftY());
            case TAG_RIGHT -> new LazyPosition(data.creativeToggleExtensionButtonTagRightX(), data.creativeToggleExtensionButtonTagRightY());
            default -> null;
        };
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public boolean areAccessoryExtensionWidgetsVisible() {
        // Forge complains with an interface super call
        return getAccessoryExtensionOrThrow().areWidgetsVisible() && selectedTab.getType() == CreativeModeTab.Type.INVENTORY;

    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public @NonNull LazyPosition getFlipEntityButtonPosition() {
        OhmegaClientConfig.Data data = OhmegaClientConfig.getData();

        return new LazyPosition(data.creativeFlipEntityButtonX(), data.creativeFlipEntityButtonY());
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public @Nullable ArrayList<SnapLine> getSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension) {
        AbstractContainerScreen<?> screen = extension.getScreen();
        int x = screen.leftPos;
        int y = screen.topPos;

        return Lists.newArrayList(
                new SnapLine(true, x + 72),
                new SnapLine(false, y + 5),
                new SnapLine(true, x + 105),
                new SnapLine(false, y + 49));
    }

    @Inject(
            method = "<init>",
            at = @At(
                    value = "RETURN"))
    private void init(LocalPlayer player, FeatureFlagSet flags, boolean displayOperatorTab, CallbackInfo ci) {
        AccessoryScreens.onConstruct(this);
    }

    @ModifyReturnValue(
            method = "hasClickedOutside",
            at = @At(
                    value = "RETURN"))
    private boolean hasClickedOutside(boolean original, double mx, double my) {
        if (original) {
            AccessoryScreenExtension<?> extension = getAccessoryExtensionOrThrow();
            DoubleDoublePair localPosition = extension.convertToLocalCoordinates(mx, my);
            hasClickedOutside = extension.hasClickedOutside(localPosition.firstDouble(), localPosition.secondDouble());

            return hasClickedOutside;
        }

        return false;
    }

    @WrapOperation(
            method = "selectTab",
            at = @At(
                    value = "NEW",
                    target = "(Lnet/minecraft/world/inventory/Slot;III)Lnet/minecraft/client/gui/screens/inventory/CreativeModeInventoryScreen$SlotWrapper;"))
    private CreativeModeInventoryScreen.SlotWrapper selectTab(Slot slot, int index, int x, int y,
                                                              Operation<CreativeModeInventoryScreen.SlotWrapper> handle) {
        if (menu instanceof IAccessoryMenu accessoryMenu && slot instanceof IAccessorySlotProvider) {
            ArrayList<@NonNull AccessorySlot> slots = accessoryMenu.getSlots();

            if (slots != null) {
                AccessorySlot accessorySlot = slots.get(slot.getContainerSlot());
                slot = accessorySlot;
                slot.index = index;
                x = slot.x;
                y = slot.y;
                AccessorySlotWrapperWrapper wrapper = new AccessorySlotWrapperWrapper(handle.call(slot, index, x, y));

                accessorySlot.setWrapperReference(wrapper);
                return wrapper;
            }
        }

        return handle.call(slot, index, x, y);
    }

    private static final class AccessorySlotWrapperWrapper extends CreativeModeInventoryScreen.SlotWrapper implements IAccessorySlotProvider {
        public AccessorySlotWrapperWrapper(CreativeModeInventoryScreen.SlotWrapper inner) {
            super(inner.target, inner.index, inner.x, inner.y);
        }

        @Override
        public @NonNull AccessorySlot get() {
            return (AccessorySlot) target;
        }
    }
}
