package com.swacky.ohmega.client.init;

import com.swacky.ohmega.client.screen.AccessoryInventoryScreen;
import com.swacky.ohmega.common.OhmegaCommon;
import com.swacky.ohmega.common.init.OhmegaMenusImpl;
import com.swacky.ohmega.common.inv.AccessoryInventoryMenu;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.jspecify.annotations.NonNull;

public final class OhmegaMenuScreens {
    private static final DeferredRegister<MenuScreens.ScreenConstructor<?, ?>> MENU_SCREENS = DeferredRegister.create(ClientRegistries.MENU_SCREEN, OhmegaCommon.MODID);

    public static final RegistryObject<MenuScreens.ScreenConstructor<AccessoryInventoryMenu, AccessoryInventoryScreen>> ACCESSORY_INVENTORY = register(OhmegaMenusImpl.ACCESSORY_INVENTORY, AccessoryInventoryScreen::new);

    private static <M extends AbstractContainerMenu, S extends Screen & MenuAccess<M>> RegistryObject<MenuScreens.@NonNull ScreenConstructor<M, @NonNull S>> register(RegistryObject<MenuType<M>> registryObject, MenuScreens.ScreenConstructor<M, @NonNull S> screenConstructor) {
        ResourceKey<MenuType<M>> key = registryObject.getKey();

        if (key != null) {
            return MENU_SCREENS.register(key.identifier().getPath(), () -> screenConstructor);
        }

        throw new NullPointerException("Registry key should not be null");
    }

    public static void register(BusGroup group) {
        MENU_SCREENS.register(group);
    }
}
