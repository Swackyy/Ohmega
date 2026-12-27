package net.novatores.ohmega.mixin.client;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.novatores.ohmega.api.common.menu.AccessoryMenus;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.IAccessoryMenu;
import net.novatores.ohmega.api.common.menu.IMixinAccessoryMenu;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

@Mixin(CreativeModeInventoryScreen.ItemPickerMenu.class)
abstract class CreativeModeInventoryScreen_ItemPickerMenuMixin extends AbstractContainerMenu implements IMixinAccessoryMenu {
    @Unique
    private @Nullable WrappedAccessoryMenuExtension<?> ohmega$extension = null;

    @Shadow
    @Final
    private AbstractContainerMenu inventoryMenu;

    private CreativeModeInventoryScreen_ItemPickerMenuMixin(@Nullable MenuType<?> type, int id) {
        super(type, id);
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public @Nullable WrappedAccessoryMenuExtension<?> getAccessoryExtension() {
        return ohmega$extension;
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public void setAccessoryExtension(@NonNull WrappedAccessoryMenuExtension<?> extension) {
        ohmega$extension = extension;
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public @Nullable ArrayList<@NonNull AccessorySlot> getSlots() {
        if (inventoryMenu instanceof IAccessoryMenu accessoryMenu) {
            return accessoryMenu.getSlots();
        }

        return null;
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public boolean isAccessoryExtensionVisible() {
        return ((IAccessoryMenu) inventoryMenu).isAccessoryExtensionVisible();
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public void setAccessoryExtensionVisible(boolean value) {
        ((IAccessoryMenu) inventoryMenu).setAccessoryExtensionVisible(value);
    }

    // Order specifying shouldn't be needed here, but it is just to be safe
    @Inject(
            method = "<init>",
            at = @At(
                    value = "RETURN"),
            order = -7777)
    private void init(Player player, CallbackInfo ci) {
        AccessoryMenus.attachExtension(this, player, this);
    }
}
