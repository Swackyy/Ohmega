package net.novatores.ohmega.mixin.client;

import com.google.common.collect.Lists;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.novatores.ohmega.api.client.config.ButtonStyle;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.screen.AccessoryScreens;
import net.novatores.ohmega.api.client.screen.IMixinAccessoryScreen;
import net.novatores.ohmega.api.client.screen.IMixinEntityRenderingScreen;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.SnapLine;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;

@Mixin(InventoryScreen.class)
abstract class InventoryScreenMixin extends AbstractRecipeBookScreen<InventoryMenu> implements IMixinAccessoryScreen, IMixinEntityRenderingScreen {
    @Unique
    private @Nullable WrappedAccessoryScreenExtension<?> ohmega$extension = null;

    private InventoryScreenMixin(InventoryMenu menu, RecipeBookComponent<?> recipeBook, Inventory inventory, Component title) {
        super(menu, recipeBook, inventory, title);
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
                data.survivalExtensionX(),
                data.survivalExtensionY());
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public @Nullable LazyPosition getAccessoryExtensionToggleButtonPosition(@NonNull ButtonStyle style) {
        OhmegaClientConfig.Data data = OhmegaClientConfig.getData();

        return switch (style) {
            case DEFAULT -> new LazyPosition(data.survivalToggleExtensionButtonDefaultX(), data.survivalToggleExtensionButtonDefaultY());
            case LEGACY -> new LazyPosition(data.survivalToggleExtensionButtonLegacyX(), data.survivalToggleExtensionButtonLegacyY());
            case TAG_LEFT -> new LazyPosition(data.survivalToggleExtensionButtonTagLeftX(), data.survivalToggleExtensionButtonTagLeftY());
            case TAG_RIGHT -> new LazyPosition(data.survivalToggleExtensionButtonTagRightX(), data.survivalToggleExtensionButtonTagRightY());
            default -> null;
        };
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public @NonNull LazyPosition getFlipEntityButtonPosition() {
        OhmegaClientConfig.Data data = OhmegaClientConfig.getData();

        return new LazyPosition(data.survivalFlipEntityButtonX(), data.survivalFlipEntityButtonY());
    }

    @SuppressWarnings("AddedMixinMembersNamePattern")
    @Override
    public @Nullable ArrayList<SnapLine> getSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension) {
        AbstractContainerScreen<?> screen = extension.getScreen();
        int x = screen.leftPos;
        int y = screen.topPos;

        return Lists.newArrayList(
                new SnapLine(true, x + 25),
                new SnapLine(false, y + 7),
                new SnapLine(true, x + 75),
                new SnapLine(false, y + 78));
    }

    @Inject(
            method = "<init>",
            at = @At(
                    value = "RETURN"))
    private void init(Player player, CallbackInfo ci) {
        AccessoryScreens.onConstruct(this);
    }
}
