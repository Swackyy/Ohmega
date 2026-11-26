package com.swacky.ohmega.compat.util.exclusionzone;

import com.swacky.ohmega.api.client.config.ButtonStyle;
import com.swacky.ohmega.api.client.config.OhmegaClientConfig;
import com.swacky.ohmega.api.client.screen.AccessoryScreenExtension;
import com.swacky.ohmega.api.client.screen.AccessoryScreens;
import com.swacky.ohmega.api.client.screen.IAccessoryScreen;
import com.swacky.ohmega.api.client.screen.LazyPosition;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.world.effect.MobEffectInstance;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class ExclusionZoneProvider {
    public static List<Rect2i> getExclusionZones(AbstractContainerScreen<?> screen) {
        if (screen instanceof IAccessoryScreen accessoryScreen) {
            AccessoryScreenExtension extension = accessoryScreen.getAccessoryExtension();

            if (extension != null && accessoryScreen.isAccessoryExtensionVisible()) {
                List<Rect2i> rects = null;

                if (screen.showsActiveEffects()) {
                    Minecraft minecraft = Minecraft.getInstance();
                    LocalPlayer player = minecraft.player;

                    if (player != null) {
                        Collection<MobEffectInstance> activeEffects = player.getActiveEffects();

                        if (!activeEffects.isEmpty()) {
                            int height;
                            rects = new ArrayList<>(3);

                            if (activeEffects.size() > 5) {
                                height = 132 / (activeEffects.size() - 1);
                            } else {
                                height = 33;
                            }

                            rects.add(new Rect2i(
                                    screen.leftPos + screen.imageWidth + extension.getExtraWidthRight() + 2,
                                    screen.topPos,
                                    32,
                                    height * activeEffects.size()));
                        }
                    }
                }

                if (rects == null) {
                    rects = new ArrayList<>(2);
                }

                ButtonStyle buttonStyle = OhmegaClientConfig.getData().toggleExtensionButtonStyle().getObject();

                if (buttonStyle != null && buttonStyle != ButtonStyle.HIDDEN) {
                    Pair<@NonNull ButtonStyle, @Nullable LazyPosition> pair = AccessoryScreens.getEffectiveExtensionToggleButtonValues(
                            accessoryScreen, buttonStyle);
                    buttonStyle = pair.first();

                    if (buttonStyle != ButtonStyle.HIDDEN) {
                        LazyPosition buttonPosition = pair.second();

                        if (buttonPosition != null) {

                            rects.add(new Rect2i(
                                    screen.leftPos + buttonPosition.x().get(),
                                    screen.topPos + buttonPosition.y().get(),
                                    buttonStyle.width,
                                    buttonStyle.height));
                        }
                    }
                }

                LazyPosition position = accessoryScreen.getAccessoryExtensionPosition();

                rects.add(new Rect2i(
                        screen.leftPos + position.x().get(),
                        screen.topPos + position.y().get(),
                        extension.getWidth(),
                        extension.getHeight()));

                return rects;
            }
        }

        return List.of();
    }
}
