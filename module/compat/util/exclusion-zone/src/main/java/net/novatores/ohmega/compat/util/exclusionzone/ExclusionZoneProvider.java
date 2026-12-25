package net.novatores.ohmega.compat.util.exclusionzone;

import it.unimi.dsi.fastutil.Pair;
import it.unimi.dsi.fastutil.ints.IntIntPair;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.world.effect.MobEffectInstance;
import net.novatores.ohmega.api.client.config.ButtonStyle;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.screen.AccessoryScreens;
import net.novatores.ohmega.api.client.screen.IAccessoryScreen;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class ExclusionZoneProvider {
    public static List<Rect2i> getExclusionZones(AbstractContainerScreen<?> screen) {
        if (screen instanceof IAccessoryScreen accessoryScreen) {
            ArrayList<Rect2i> rects = new ArrayList<>();

            // Extension toggle button
            ButtonStyle buttonStyle = OhmegaClientConfig.getData().toggleExtensionButtonStyle().getObjectOrThrow();

            if (buttonStyle != ButtonStyle.HIDDEN) {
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

            if (accessoryScreen.isAccessoryExtensionVisible()) {
                // Extension
                WrappedAccessoryScreenExtension<?> extension = accessoryScreen.getAccessoryExtensionOrThrow();
                ArrayList<@NonNull Rect2i> extensionRects = extension.getRects();

                rects.ensureCapacity(rects.size() + extensionRects.size());

                for (Rect2i rect : extensionRects) {
                    IntIntPair globalPosition = extension.convertToGlobalCoordinates(rect.getX(), rect.getY());

                    rects.add(new Rect2i(globalPosition.firstInt(), globalPosition.secondInt(), rect.getWidth(), rect.getHeight()));
                }

                // Effects (moved)
                // todo: check for if the extension has moved past the effects list width of 32 + some buffer
                // todo: this will also need to be replicated in wherever I made the effects list move
                if (screen.showsActiveEffects()) {
                    Minecraft minecraft = Minecraft.getInstance();
                    LocalPlayer player = minecraft.player;

                    if (player != null) {
                        Collection<MobEffectInstance> activeEffects = player.getActiveEffects();

                        if (!activeEffects.isEmpty()) {
                            int height;
                            rects.ensureCapacity(rects.size() + 3);

                            if (activeEffects.size() > 5) {
                                height = 132 / (activeEffects.size() - 1);
                            } else {
                                height = 33;
                            }

                            // todo: the above comment is referring to the use of AccessoryScreenExtension#getExtraWidth here :)
                            rects.add(new Rect2i(
                                    screen.leftPos + screen.imageWidth + extension.getExtraWidthRight() + 2,
                                    screen.topPos,
                                    32,
                                    height * activeEffects.size()));
                        }
                    }
                }

                return rects;
            }
        }

        return List.of();
    }
}
