package net.novatores.ohmega.client.screen.widget;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.screen.widget.HoverableButton;
import net.novatores.ohmega.api.client.util.OhmegaClientUtil;
import net.novatores.ohmega.api.common.Ohmega;
import org.jspecify.annotations.NonNull;

public final class CrowdinButton extends HoverableButton {
    private static final Identifier LOCATION = Ohmega.id("textures/gui/container/accessory_extension/crowdin_button.png");
    public static final String TRANSLATION_KEY = OhmegaClientUtil.widgetTranslationKey("crowdin");

    private final Screen parentScreen;

    public CrowdinButton(Screen parentScreen) {
        super(6, parentScreen.height - 26, 20, 20, LOCATION, Component.translatable(TRANSLATION_KEY));

        this.parentScreen = parentScreen;
    }

    @Override
    public void onPress(@NonNull InputWithModifiers input) {
        Gui gui = parentScreen.minecraft.gui;

        gui.setScreen(new ConfirmLinkScreen(result -> {
            if (result) {
                Util.getPlatform().openUri(OhmegaClient.LINK_CROWDIN);
            }

            gui.setScreen(parentScreen);
        }, OhmegaClient.LINK_CROWDIN, false));
    }

    @Override
    protected boolean shouldOffsetY() {
        return isHovered;
    }

    @Override
    protected void extractContents(@NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks) {
        setY(parentScreen.height - 26);
        super.extractContents(gui, mx, my, partialTicks);
    }
}
