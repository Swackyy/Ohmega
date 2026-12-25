package net.novatores.ohmega.client.screen.widget;

import com.google.common.collect.Lists;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.network.chat.Component;
import net.novatores.ohmega.api.client.config.ButtonStyle;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.SnapLine;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.widget.ExtensionScreenButton;
import net.novatores.ohmega.api.client.screen.widget.IEditUiElement;
import net.novatores.ohmega.api.client.util.OhmegaClientUtil;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

public final class ToggleExtensionButton extends ExtensionScreenButton implements IEditUiElement {
    public static final String TRANSLATION_KEY = OhmegaClientUtil.widgetTranslationKey("toggle_extension");

    private final AccessoryScreenExtension<?> extension;
    private final LazyPosition position;
    private final boolean highlightWhenHovered;

    public ToggleExtensionButton(AbstractContainerScreen<?> screen, AccessoryScreenExtension<?> extension, ButtonStyle style, LazyPosition position) {
        super(screen, position, style.width, style.height, style.textureLocation, Component.translatable(TRANSLATION_KEY));

        this.extension = extension;
        this.position = position;
        this.highlightWhenHovered = style.highlightWhenHovered;
    }

    @Override
    public void onPress(@NonNull InputWithModifiers input) {
        extension.setVisible(!accessoryScreen.isAccessoryExtensionVisible());
    }

    @Override
    protected boolean shouldOffsetY() {
        return accessoryScreen.isAccessoryExtensionVisible() || (highlightWhenHovered && isHoveredOrFocused());
    }

    @Override
    public @NonNull LazyPosition getElementPosition() {
        return position;
    }

    @Override
    public @NonNull ArrayList<@NonNull SnapLine> getSnapLines(@NonNull WrappedAccessoryScreenExtension<?> extension) {
        for (Renderable renderable : screen.renderables) {
            if (renderable instanceof ImageButton button && button.sprites == RecipeBookComponent.RECIPE_BUTTON_SPRITES) {
                int x = button.getX();
                int y = button.getY();

                return Lists.newArrayList(
                        new SnapLine(true, x),
                        new SnapLine(false, y),
                        new SnapLine(true, x + button.getWidth() - 1),
                        new SnapLine(false, y + button.getHeight() - 1));
            }
        }

        return new ArrayList<>();
    }
}
