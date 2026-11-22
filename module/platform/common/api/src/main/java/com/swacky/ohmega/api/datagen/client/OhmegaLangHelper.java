package com.swacky.ohmega.api.datagen.client;

import com.swacky.ohmega.api.client.command.OhmegaClientCommandNodes;
import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.command.OhmegaCommandNodes;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.NonNull;

import java.util.function.BiConsumer;

/**
 * Use this to easily add translations for your own accessory types in data generation.
 * <i>Abstracts away the magic strings for you and maintains them</i>
 */
public final class OhmegaLangHelper {
    private final @NonNull BiConsumer<String, String> adder;
    private final @NonNull String namespace;

    /**
     * @param adder a function reference, usually to (pseudo) {@code this.add("key", "translation")}
     * @param namespace usually your mod ID, but can be whatever desired
     */
    public OhmegaLangHelper(@NonNull BiConsumer<String, String> adder, @NonNull String namespace) {
        this.adder = adder;
        this.namespace = namespace;
    }

    /**
     * Adds a translation for a {@code /ohmegac help} node
     * @param nodeKey the key for the command node
     * @param translation the translation for the command feedback to be sent when using {@code /ohmegac help <nodeKey>}
     */
    public void addClientHelpNode(@NonNull String nodeKey, @NonNull String translation) {
        addHelpNode(OhmegaClientCommandNodes.getHelpCommandFeedbackKey(), nodeKey, translation);
    }

    /**
     * Shorthand for calling both {@link #addClientHelpNode(String, String)} and {@link #addServerHelpNode(String, String)} with the same arguments,
     * mostly to be used for common-sided commands with effectively identical behaviour
     * @param nodeKey the key for the command node
     * @param translation the translation for the command feedback to be sent when using {@code /ohmega(c) help <nodeKey>}
     */
    public void addCommonHelpNode(@NonNull String nodeKey, @NonNull String translation) {
        addClientHelpNode(nodeKey, translation);
        addServerHelpNode(nodeKey, translation);
    }

    /**
     * Internal function to be used for adding help node translations
     * @param feedbackKey prefix key to use for the command feedback translation
     * @param nodeKey the key for the command node
     * @param translation the translation for the command feedback to be sent when using {@code /ohmega(c) help <nodeKey>}
     */
    private void addHelpNode(@NonNull String feedbackKey, @NonNull String nodeKey, @NonNull String translation) {
        adder.accept(feedbackKey + '.' + namespace + '.' + nodeKey, translation);
    }

    /**
     * Adds a tooltip for an accessory item
     * @param item the accessory item
     * @param translation the translation shown when hovered, allows for '%s' replacement by the key-bind, e.g: "Press %s to toggle flight"
     */
    public void addItemKeybindTooltip(@NonNull Item item, @NonNull String translation) {
        adder.accept(item.getDescriptionId() + ".tooltip.keybind", translation);
    }

    /**
     * Adds a tooltip for an accessory item
     * @param item the accessory item
     * @param translation the translation shown when hovered, e.g: "Allows the wearer to fly"
     */
    public void addItemTooltip(@NonNull Item item, @NonNull String translation) {
        adder.accept(item.getDescriptionId() + ".tooltip", translation);
    }

    /**
     * Adds all translations for a keybound item
     * @param item the accessory item
     * @param translation the item name translation, e.g: "Angel Ring"
     * @param tooltipTranslation the translation shown when hovered, e.g: "Allows the wearer to fly"
     * @param tooltipKeyboundTranslation the translation shown when hovered, allows for '%s' replacement by the key-bind, e.g: "Press %s to toggle flight"
     */
    public void addKeyboundItem(@NonNull Item item, @NonNull String translation, @NonNull String tooltipTranslation, @NonNull String tooltipKeyboundTranslation) {
        adder.accept(item.getDescriptionId(), translation);
        addItemTooltip(item, tooltipTranslation);
        addItemKeybindTooltip(item, tooltipKeyboundTranslation);
    }

    /**
     * Adds a translation for a {@code /ohmega help} node
     * @param nodeKey the key for the command node
     * @param translation the translation for the command feedback to be sent when using {@code /ohmega help <nodeKey>}
     */
    public void addServerHelpNode(@NonNull String nodeKey, @NonNull String translation) {
        addHelpNode(OhmegaCommandNodes.getHelpCommandFeedbackKey(), nodeKey, translation);
    }

    /**
     * Adds translations for an accessory type
     * @param namespace specify an alternate namespace that does not match the {@link #namespace} field
     * @param typeKey the accessory type key, e.g: {@code "normal"}", {@code "utility"}
     * @param translation the translation for the accessory type, e.g: "Normal", "Utility"
     */
    public void addType(@NonNull String namespace, @NonNull String typeKey, @NonNull String translation) {
        adder.accept(Ohmega.MODID + ".accessory_type." + namespace + '.' + typeKey, translation);
        adder.accept("tag.item." + namespace + '.' + typeKey, translation);
    }

    /**
     * Adds translations for an accessory type
     * @param typeKey the accessory type key, e.g: {@code "normal"}", {@code "utility"}
     * @param translation the translation for the accessory type, e.g: "Normal", "Utility"
     */
    public void addType(@NonNull String typeKey, @NonNull String translation) {
        addType(namespace, typeKey, translation);
    }
}
