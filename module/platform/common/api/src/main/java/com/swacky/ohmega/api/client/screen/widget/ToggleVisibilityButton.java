package com.swacky.ohmega.api.client.screen.widget;

import com.swacky.ohmega.api.client.screen.LazyPosition;
import com.swacky.ohmega.api.client.util.OhmegaClientUtil;
import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.dataattachment.AccessoryData;
import com.swacky.ohmega.api.common.init.OhmegaDataAttachments;
import com.swacky.ohmega.api.common.menu.AccessorySlot;
import com.swacky.ohmega.api.common.util.struct.IntLazySavedValue;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Button for toggling accessory visibility for items with an accessory renderer
 */
public final class ToggleVisibilityButton extends ExtensionRelativeButton {
    private static final Identifier LOCATION = Ohmega.id("textures/gui/container/accessory_inventory/toggle_visibility_button.png");
    public static final String TRANSLATION_KEY = OhmegaClientUtil.widgetTranslationKey("toggle_visibility");

    private final Player player;
    private final AccessoryData data;
    private final int index;
    private final @NonNull AccessorySlot slot;

    private int xo = 0;
    private int yo = 0;

    @ApiStatus.Internal
    public ToggleVisibilityButton(AbstractContainerScreen<?> screen, Player player, int index, int x, int y, @NonNull AccessorySlot slot) {
        super(screen, new LazyPosition(IntLazySavedValue.of(x), IntLazySavedValue.of(y)), 6, 6, LOCATION, Component.translatable(TRANSLATION_KEY));

        this.player = player;
        this.data = OhmegaDataAttachments.getData(player);
        this.index = index;
        this.slot = slot;
    }

    @Override
    public void onPress(@NonNull InputWithModifiers input) {
        data.getEntry(index).toggleHidden(player, index);
    }

    @Override
    protected boolean shouldOffsetY() {
        return data.getEntry(index).isHidden();
    }

    @Override
    public boolean isActive() {
        if (super.isActive()) {
            return slot.isActive();
        }

        return false;
    }

    @Override
    public int getAdjustedX() {
        return super.getAdjustedX() + xo;
    }

    @Override
    public int getAdjustedY() {
        return super.getAdjustedY() + yo;
    }

    public void applyOffset(int xo, int yo) {
        this.xo = xo;
        this.yo = yo;
    }
}
