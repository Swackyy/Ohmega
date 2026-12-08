package com.swacky.ohmega.event;

import com.swacky.ohmega.common.OhmegaCommon;
import com.swacky.ohmega.common.accessorytype.AccessoryTypeManager;
import com.swacky.ohmega.config.OhmegaConfig;
import com.swacky.ohmega.config.OhmegaConfigImpl;
import fuzs.forgeconfigapiport.fabric.api.v6.ModConfigEvents;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.fml.config.IConfigSpec;

import java.util.List;

public final class ClientEvents {
    private static boolean bootstrapped;

    public static void bootstrap() {
        if (!bootstrapped) {
            bootstrapped = true;

            ModConfigEvents.loading(OhmegaCommon.MODID).register(ClientEvents::onConfigLoad);
            ModConfigEvents.reloading(OhmegaCommon.MODID).register(ClientEvents::onConfigReload);
            ModConfigEvents.unloading(OhmegaCommon.MODID).register(ClientEvents::onConfigUnload);
            ItemTooltipCallback.EVENT.register(ClientEvents::onItemTooltip);
            ScreenEvents.AFTER_INIT.register(ClientEvents::onPostScreenInit);
        } else {
            throw new RuntimeException("Cannot bootstrap " + ClientEvents.class.getName() + " multiple times");
        }
    }

    private static void onConfigLoad(ModConfig config) {
        if (config.getSpec() == OhmegaConfigImpl.Server.getSpec()) {
            AccessoryTypeManager.runDeferredAwaitingConfigLoad();
        }
    }

    private static void onConfigReload(ModConfig config) {
        IConfigSpec spec = config.getSpec();

        if (spec == OhmegaConfigImpl.Client.getSpec()) {
            ClientCallbacks.onClientConfigReload();
        } else if (spec == OhmegaConfigImpl.Server.getSpec()) {
            AccessoryTypeManager.runDeferredAwaitingConfigLoad();

            if (OhmegaConfig.Client.isLoaded()) {
                ClientCallbacks.onServerConfigReload(Minecraft.getInstance().options::load);
            }
        }
    }

    private static void onConfigUnload(ModConfig config) {
        if (config.getSpec() == OhmegaConfigImpl.Server.getSpec()) {
            ClientCallbacks.onServerConfigUnload(Minecraft.getInstance().options::load);
        }
    }

    private static void onItemTooltip(ItemStack stack, Item.TooltipContext context, TooltipFlag flag, List<Component> tooltip) {
        ClientCallbacks.onItemTooltip(stack, tooltip);
    }

    private static void onPostScreenInit(Minecraft mc, Screen screen, int width, int height) {
        ClientCallbacks.onPostScreenInit(screen, screen::addRenderableWidget);
    }
}
