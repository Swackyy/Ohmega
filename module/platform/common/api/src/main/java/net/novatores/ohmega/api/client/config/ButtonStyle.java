package net.novatores.ohmega.api.client.config;

import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.common.Ohmega;

/**
 * Style of the accessory extension toggle button.
 * These values are sadly not extensible as there is no easy way to make it work well, and so for now, these are final
 */
public enum ButtonStyle {
    DEFAULT("default", 20, 18, true),
    LEGACY("legacy", 9, 9, true),
    TAG_LEFT("tag_left", 14, 8, false),
    TAG_RIGHT("tag_right", 14, 8, false),
    HIDDEN("hidden", 0, 0, false);

    public final String name;
    public final int width;
    public final int height;
    public final Identifier textureLocation;
    public final boolean highlightWhenHovered;

    ButtonStyle(String name, int width, int height, boolean highlightWhenHovered) {
        this.name = name;
        this.width = width;
        this.height = height;
        this.textureLocation = Ohmega.id("textures/gui/container/accessory_extension/inventory_buttons/" + name + ".png");
        this.highlightWhenHovered = highlightWhenHovered;
    }
}
