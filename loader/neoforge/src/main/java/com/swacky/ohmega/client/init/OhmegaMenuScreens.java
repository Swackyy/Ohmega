package com.swacky.ohmega.client.init;

import com.swacky.ohmega.client.screen.AccessoryInventoryScreen;
import com.swacky.ohmega.common.OhmegaCommon;
import com.swacky.ohmega.common.init.OhmegaMenusImpl;
import com.swacky.ohmega.common.inv.AccessoryInventoryMenu;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.jspecify.annotations.NonNull;

public final class OhmegaMenuScreens {
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS = DependentDeferredRegister.createMenuScreens(OhmegaCommon.MODID);

    public static final DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<AccessoryInventoryMenu, AccessoryInventoryScreen>> ACCESSORY_INVENTORY = register(OhmegaMenusImpl.ACCESSORY_INVENTORY,
            AccessoryInventoryScreen::new);

    private static <M extends AbstractContainerMenu, S extends Screen & MenuAccess<M>> DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.@NonNull ScreenConstructor<M, @NonNull S>>  register(DeferredHolder<MenuType<?>, MenuType<M>> holder, MenuScreens.ScreenConstructor<M, @NonNull S> screenConstructor) {
        return MENU_SCREENS.registerScreen(holder, screenConstructor);
    }

    public static void register(IEventBus bus) {
        MENU_SCREENS.register(bus);
    }
}
