package net.novatores.ohmega.fabric.datagen.client.lang.locale;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.client.screen.widget.ToggleVisibilityButton;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.command.CommandUtils;
import net.novatores.ohmega.api.common.command.argument.AccessoryTypeArgument;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.init.OhmegaItems;
import net.novatores.ohmega.api.datagen.client.OhmegaLangHelper;
import net.novatores.ohmega.client.command.node.ExtensionsCommand;
import net.novatores.ohmega.client.command.node.InfoCommand;
import net.novatores.ohmega.client.screen.widget.CrowdinButton;
import net.novatores.ohmega.client.screen.widget.FlipEntityButton;
import net.novatores.ohmega.client.screen.widget.ToggleExtensionButton;
import net.novatores.ohmega.common.command.node.ClearCommand;
import net.novatores.ohmega.common.command.node.ItemCommand;
import net.novatores.ohmega.common.command.node.ItemsCommand;
import net.novatores.ohmega.common.command.node.SlotsCommand;
import net.novatores.ohmega.common.command.node.TypesCommand;
import net.novatores.ohmega.common.command.node.base.AbstractDebugCommand;
import net.novatores.ohmega.common.command.node.base.AbstractHelpCommand;
import net.novatores.ohmega.common.command.node.base.AbstractItemCommand;
import net.novatores.ohmega.fabric.datagen.client.lang.InternalLangHelper;
import net.novatores.ohmega.fabric.datagen.client.lang.OhmegaLangProvider;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public final class OhmegaEnUsProvider extends OhmegaLangProvider {
    public OhmegaEnUsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, "en_us", lookup);
    }

    @SuppressWarnings("UnnecessaryUnicodeEscape")
    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider lookup, @NonNull TranslationBuilder builder) {
        OhmegaLangHelper helper = new OhmegaLangHelper(builder::add, Ohmega.MODID);
        InternalLangHelper internalHelper = new InternalLangHelper(builder);

        // Accessory type
        builder.add(KEY_ACCESSORY_EQUIPPABLE, "Equippable in an accessory slot");
        builder.add(KEY_ACCESSORY_TYPE, "Accessory Type: %s");
        helper.addType(KEY_ACCESSORY_TYPE_NONE, "None");
        helper.addType(KEY_ACCESSORY_TYPE_GENERIC, "Generic");
        helper.addType(KEY_ACCESSORY_TYPE_NORMAL, "Normal");
        helper.addType(KEY_ACCESSORY_TYPE_UTILITY, "Utility");
        helper.addType(KEY_ACCESSORY_TYPE_SPECIAL, "Special");

        // Advancements
        builder.add(KEY_ADVANCEMENT_SLOT_REWARDS, "Grants the following accessory slots: %s");

        // Commands
        // Misc
        builder.add(CommandUtils.CONTEXT_HOVER, "(hover)");
        builder.add(CommandUtils.EXCEPTION_ARGUMENT_LIVING, "Only a living entity may be specified for this argument, however the provided selector returns a non-living entity");
        builder.add(CommandUtils.EXCEPTION_BOUNDS_ARGUMENT, "Argument '%s' of value %s is out of bounds, must be greater than or equal to argument '%s'");
        builder.add(CommandUtils.EXCEPTION_BOUNDS_SLOTS, "Argument '%s' of value %s is out of bounds, must be less than or equal to entity %s's number of accessory slots");
        // Exceptions
        builder.add(AccessoryTypeArgument.EXCEPTION_UNKNOWN_TYPE_KEY, "Unknown accessory type: '%s'");
        builder.add(AccessoryTypeArgument.EXCEPTION_UNSPECIFIABLE_TYPE_KEY, "Accessory type '%s' is marked as non-specifiable, and this argument only accepts specifiable types");
        // Nodes
        // Clear
        builder.add(ClearCommand.ROOT_EXCEPTION_MULTIPLE, "No matching items were found in %s entities' accessory inventories");
        builder.add(ClearCommand.ROOT_EXCEPTION_SINGLE, "No matching items were found in entity %s's accessory inventory");
        builder.add(ClearCommand.ROOT_FEEDBACK_MULTIPLE, "Removed %s item(s) from %s entities' accessory inventories");
        builder.add(ClearCommand.ROOT_FEEDBACK_SINGLE, "Removed %s item(s) from entity %s's accessory inventory");
        helper.addServerHelpNode(ClearCommand.ELEMENT_ROOT, "Clears items from entities' accessory inventories");
        // Debug
        builder.add(AbstractDebugCommand.DATA_FEEDBACK, "Entity %s has the following attached accessory data: %s");
        builder.add(AbstractDebugCommand.DATA_FEEDBACK_INDEX, "Entity %s has the following attached accessory data in index %s: %s");
        helper.addCommonHelpNode(AbstractDebugCommand.ELEMENT_ROOT, "Displays crucial information useful in debugging the mod");
        // Extensions
        builder.add(ExtensionsCommand.ROOT_FEEDBACK, "Ohmega recognises the following %s accessory extension(s): %s");
        helper.addClientHelpNode(ExtensionsCommand.ELEMENT_ROOT, "Displays the accessory extension types that Ohmega is aware of");
        // Help
        helper.addClientHelpNode(AbstractHelpCommand.ELEMENT_ROOT, "Displays a summary on command nodes following '/ohmegac'");
        helper.addServerHelpNode(AbstractHelpCommand.ELEMENT_ROOT, "Displays a summary on command nodes following '/ohmega'");
        // Info
        builder.add(InfoCommand.CROWDIN_FEEDBACK, "Consider translating Ohmega on Crowdin by clicking this message!");
        builder.add(InfoCommand.DISCORD_FEEDBACK, "If you need help with the API or want to send feedback, click this message to join Ohmega's Discord server");
        builder.add(InfoCommand.REPORT_FEEDBACK, "Thanks for using Ohmega, if you want to report a bug, click this message to open our issue tracker");
        builder.add(InfoCommand.WIKI_FEEDBACK, "Want to make a mod with Ohmega? Click this message to open the Ohmega wiki to learn how");
        helper.addClientHelpNode(InfoCommand.ELEMENT_ROOT, "Displays information about the mod -- the Discord server invite, where to report issues, etc.");
        // Item
        builder.add(ItemCommand.ARGUMENT_INDEX_EXCEPTION, "Index %s is out of bounds! Must be below %s");
        builder.add(ItemCommand.GET_FEEDBACK, "Entity %s has %s in index %s of their accessory inventory");
        builder.add(ItemCommand.SET_FEEDBACK_MULTIPLE, "Set stack in index %s of %s entities' accessory inventories to %s %s");
        builder.add(ItemCommand.SET_FEEDBACK_SINGLE, "Set stack in index %s of entity %s's accessory inventory to %s %s");
        builder.add(AbstractItemCommand.TYPE_FEEDBACK, "Item '%s' has effective accessory type '%s'");
        helper.addCommonHelpNode(AbstractItemCommand.ELEMENT_ROOT, "Allows for getting or setting items in entities' accessory inventories");
        // Items
        builder.add(ItemsCommand.ROOT_FEEDBACK, "Entity %s has the following items in their accessory inventory: %s");
        builder.add(ItemsCommand.ROOT_FEEDBACK_EMPTY, "Entity %s has no items in their accessory inventory");
        helper.addServerHelpNode(ItemsCommand.ELEMENT_ROOT, "Displays items in an entity's accessory inventory");
        // Slots
        builder.add(SlotsCommand.ADD_FEEDBACK_MULTIPLE, "Added %s accessory slot(s) of type '%s' to %s entities' accessory inventories");
        builder.add(SlotsCommand.ADD_FEEDBACK_SINGLE, "Added %s accessory slot(s) of type '%s' to entity %s's accessory inventory");
        builder.add(SlotsCommand.CLEAR_EXCEPTION_MULTIPLE, "No accessory slots were found on %s entities");
        builder.add(SlotsCommand.CLEAR_EXCEPTION_SINGLE, "No accessory slots were found on entity %s");
        builder.add(SlotsCommand.CLEAR_FEEDBACK_MULTIPLE, "Removed %s accessory slot(s) from %s entities");
        builder.add(SlotsCommand.CLEAR_FEEDBACK_SINGLE, "Removed %s accessory slot(s) from entity %s");
        builder.add(SlotsCommand.DEFAULT_FEEDBACK_MULTIPLE, "Set %s entities' accessory slots to default");
        builder.add(SlotsCommand.DEFAULT_FEEDBACK_SINGLE, "Set entity %s's accessory slots to default");
        builder.add(SlotsCommand.GET_FEEDBACK_RANGED, "Entity %s has %s accessory slots with the following types: %s");
        builder.add(SlotsCommand.GET_FEEDBACK, "Slot with index %s in entity %s's accessory inventory is of type '%s'");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_MULTIPLE, "Inherited entity %s's accessory slots for %s entities");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_RANGED_MULTIPLE, "Inherited entity %s's accessory slots for %s entities for indexes %s to %s");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_RANGED_SINGLE, "Inherited entity %s's accessory slots for entity %s for indexes %s to %s");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_SINGLE, "Inherited entity %s's accessory slots for entity %s");
        builder.add(SlotsCommand.INSERT_FEEDBACK_MULTIPLE, "Inserted %s accessory slot(s) of type '%s' at index %s in %s entities' accessory inventories");
        builder.add(SlotsCommand.INSERT_FEEDBACK_SINGLE, "Inserted %s accessory slot(s) of type '%s' at index %s in entity %s's accessory inventory");
        builder.add(SlotsCommand.REMOVE_FEEDBACK_MULTIPLE, "Removed %s accessory slot(s) from %s entities");
        builder.add(SlotsCommand.REMOVE_FEEDBACK_SINGLE, "Removed %s accessory slot(s) from entity %s");
        builder.add(SlotsCommand.SET_FEEDBACK_MULTIPLE, "Set accessory slot with index %s in %s entities' accessory inventories to type '%s'");
        builder.add(SlotsCommand.SET_FEEDBACK_RANGED_MULTIPLE, "Set accessory slots with indexes %s to %s in %s entities' accessory inventories to type '%s'");
        builder.add(SlotsCommand.SET_FEEDBACK_RANGED_SINGLE, "Set accessory slots with indexes %s to %s in entity %s's accessory inventory to type '%s'");
        builder.add(SlotsCommand.SET_FEEDBACK_SINGLE, "Set accessory slot with index %s in entity %s's accessory inventory to type '%s'");
        builder.add(SlotsCommand.TRACKING_FEEDBACK_DEFAULT, "Entity %s is tracking the default accessory slots");
        builder.add(SlotsCommand.TRACKING_FEEDBACK_NONE, "Entity %s is not tracking any other accessory slots");
        builder.add(SlotsCommand.UNTRACK_FEEDBACK_MULTIPLE, "Untracked %s entities' accessory slots");
        builder.add(SlotsCommand.UNTRACK_FEEDBACK_SINGLE, "Untracked entity %s's accessory slots");
        helper.addServerHelpNode(SlotsCommand.ELEMENT_ROOT, "Perform operations or query many things associated with entities' accessory slots");
        // Type
        builder.add(TypesCommand.LIST_FEEDBACK, "There are %s accessory type(s) recognised on this world: %s");
        builder.add(TypesCommand.QUERY_FEEDBACK, "Accessory type '%s' has the following properties: %s");
        helper.addCommonHelpNode(TypesCommand.ELEMENT_ROOT, "Query information on the accessory types known to Ohmega");

        // Config
        internalHelper.addConfigTitle("Ohmega Config");

        // Client
        internalHelper.addConfigSection(KEY_CONFIG_SECTION_CLIENT, "Ohmega Client", "Ohmega Client Config");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.COMPATIBILITY_MODE_KEY,
                "Compatibility Mode",
                OhmegaClientConfig.Service.COMPATIBILITY_MODE_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SHOW_TRANSLATION_TOAST_KEY,
                "Show Translation Toast",
                OhmegaClientConfig.Service.SHOW_TRANSLATION_TOAST_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.TOGGLE_EXTENSION_BUTTON_STYLE_KEY,
                "Toggle Extension Button Style",
                OhmegaClientConfig.Service.TOGGLE_EXTENSION_BUTTON_STYLE_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.ACCESSORY_EXTENSION_ID_KEY,
                "Accessory Extension ID",
                OhmegaClientConfig.Service.ACCESSORY_EXTENSION_ID_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.FILL_DIRECTION_KEY,
                "Fill direction",
                OhmegaClientConfig.Service.FILL_DIRECTION_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_COLUMNS_KEY,
                "Max Columns",
                OhmegaClientConfig.Service.MAX_COLUMNS_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_ROWS,
                "Max Rows",
                OhmegaClientConfig.Service.MAX_ROWS_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_RENDERED_ROWS,
                "Max Rendered Rows",
                OhmegaClientConfig.Service.MAX_RENDERED_ROWS_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SCROLLBAR_SIDE,
                "Scroll-bar Side",
                OhmegaClientConfig.Service.SCROLLBAR_SIDE_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.ALWAYS_RENDER_SCROLLBAR,
                "Always Render Scroll-bar",
                OhmegaClientConfig.Service.ALWAYS_RENDER_SCROLLBAR_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SHOW_HOVER_TOOLTIP_KEY,
                "Show Hover Tooltip",
                OhmegaClientConfig.Service.SHOW_HOVER_TOOLTIP_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.RENDER_ACCESSORIES_KEY,
                "Render Accessories",
                OhmegaClientConfig.Service.RENDER_ACCESSORIES_DESCRIPTION);
        // Edit UI
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_EDIT_UI,
                "Edit UI",
                OhmegaClientConfig.Service.SECTION_EDIT_UI_DESCRIPTION);
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_EDIT_UI, "Edit");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.BACKGROUND_ALPHA_KEY,
                "Background Alpha",
                OhmegaClientConfig.Service.BACKGROUND_ALPHA_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAGNETICS_STRENGTH_KEY,
                "Magnetics Strength",
                OhmegaClientConfig.Service.MAGNETICS_STRENGTH_DESCRIPTION);
        // Positions
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_TOGGLE_EXTENSION_BUTTON,
                "Toggle Extension Button",
                OhmegaClientConfig.Service.SECTION_TOGGLE_EXTENSION_BUTTON_DESCRIPTION);
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_TOGGLE_EXTENSION_BUTTON, "Edit");
        // Survival
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_POSITIONS,
                "Positions",
                OhmegaClientConfig.Service.SECTION_POSITIONS_DESCRIPTION);
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_POSITIONS, "Edit");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_SURVIVAL,
                "Survival Inventory",
                OhmegaClientConfig.Service.SECTION_SURVIVAL_DESCRIPTION);
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_SURVIVAL, "Edit");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_EXTENSION_X_KEY,
                "Extension X",
                OhmegaClientConfig.Service.SURVIVAL_EXTENSION_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_EXTENSION_Y_KEY,
                "Extension Y",
                OhmegaClientConfig.Service.SURVIVAL_EXTENSION_Y_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_DEFAULT_X_KEY,
                "Toggle Extension Button Default X",
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_DEFAULT_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_DEFAULT_Y_KEY,
                "Toggle Extension Button Default Y",
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_DEFAULT_Y_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_LEGACY_X_KEY,
                "Toggle Extension Button Legacy X",
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_LEGACY_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_LEGACY_Y_KEY,
                "Toggle Extension Button Legacy Y",
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_LEGACY_Y_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_X_KEY,
                "Toggle Extension Button Tag Left X",
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_Y_KEY,
                "Toggle Extension Button Tag Left Y",
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_Y_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_X_KEY,
                "Toggle Extension Button Tag Right X",
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_Y_KEY,
                "Toggle Extension Button Tag Right Y",
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_Y_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_FLIP_ENTITY_BUTTON_X_KEY,
                "Flip Entity Button X",
                OhmegaClientConfig.Service.SURVIVAL_FLIP_ENTITY_BUTTON_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_FLIP_ENTITY_BUTTON_Y_KEY,
                "Flip Entity Button Y",
                OhmegaClientConfig.Service.SURVIVAL_FLIP_ENTITY_BUTTON_Y_DESCRIPTION);
        // Creative
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_CREATIVE,
                "Creative Inventory",
                OhmegaClientConfig.Service.SECTION_CREATIVE_DESCRIPTION);
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_CREATIVE, "Edit");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_EXTENSION_X_KEY,
                "Extension X",
                OhmegaClientConfig.Service.CREATIVE_EXTENSION_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_EXTENSION_Y_KEY,
                "Extension Y",
                OhmegaClientConfig.Service.CREATIVE_EXTENSION_Y_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_DEFAULT_X_KEY,
                "Toggle Extension Button Default X",
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_DEFAULT_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_DEFAULT_Y_KEY,
                "Toggle Extension Button Default Y",
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_DEFAULT_Y_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_LEGACY_X_KEY,
                "Toggle Extension Button Legacy X",
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_LEGACY_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_LEGACY_Y_KEY,
                "Toggle Extension Button Legacy Y",
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_LEGACY_Y_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_X_KEY,
                "Toggle Extension Button Tag Left X",
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_Y_KEY,
                "Toggle Extension Button Tag Left Y",
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_Y_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_X_KEY,
                "Toggle Extension Button Tag Right X",
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_Y_KEY,
                "Toggle Extension Button Tag Right Y",
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_Y_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_FLIP_ENTITY_BUTTON_X_KEY,
                "Flip Entity Button X",
                OhmegaClientConfig.Service.CREATIVE_FLIP_ENTITY_BUTTON_X_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_FLIP_ENTITY_BUTTON_Y_KEY,
                "Flip Entity Button Y",
                OhmegaClientConfig.Service.CREATIVE_FLIP_ENTITY_BUTTON_Y_DESCRIPTION);

        // Server
        internalHelper.addConfigSection(KEY_CONFIG_SECTION_SERVER, "Ohmega Server", "Ohmega Server Config");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.DEFAULT_SLOT_TYPES_KEY,
                "Default Slot Types",
                OhmegaServerConfig.Service.DEFAULT_SLOT_TYPES_DESCRIPTION);
        internalHelper.addConfigButton(OhmegaServerConfig.Service.DEFAULT_SLOT_TYPES_KEY, "Edit");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.SHRINK_DEFAULT_SLOT_TYPES_KEY,
                "Shrink Default Slot Types",
                OhmegaServerConfig.Service.SHRINK_DEFAULT_SLOT_TYPES_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.KEYBOUND_SLOT_TYPES_KEY,
                "Key-bound Slot Types",
                OhmegaServerConfig.Service.KEYBOUND_SLOT_TYPES_DESCRIPTION);
        internalHelper.addConfigButton(OhmegaServerConfig.Service.KEYBOUND_SLOT_TYPES_KEY, "Edit");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.KEEP_ACCESSORIES_BEHAVIOUR_KEY,
                "Keep Accessories Behaviour",
                OhmegaServerConfig.Service.KEEP_ACCESSORIES_BEHAVIOUR_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.DISABLE_ACCESSORY_TYPES_KEY,
                "Disable Accessory Types",
                OhmegaServerConfig.Service.DISABLE_ACCESSORY_TYPES_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.ALLOW_HIDE_ACCESSORIES_KEY,
                "Allow Hide Accessories",
                OhmegaServerConfig.Service.ALLOW_HIDE_ACCESSORIES_DESCRIPTION);
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.INJECT_VANILLA_CLEAR_KEY,
                "Inject Vanilla Clear",
                OhmegaServerConfig.Service.INJECT_VANILLA_CLEAR_DESCRIPTION);

        // ConfigurationScreen Forge port UI translations
        // Titles
        internalHelper.addConfigPort("title", "%s Configuration");
        internalHelper.addConfigPortTitle("client", "%s Client Configuration");
        internalHelper.addConfigPortTitle("server", "%s Server Configuration");
        internalHelper.addConfigPortTitle("common", "%s Common Configuration");
        // Types
        internalHelper.addConfigPortType("client", "Client Settings");
        internalHelper.addConfigPortType("server", "Server Settings");
        internalHelper.addConfigPortType("common", "Common Settings");
        // Misc
        internalHelper.addConfigPort("notonline", "Settings in here are determined by the server and cannot be changed while online.");
        internalHelper.addConfigPort("notlan", "Settings in here cannot be edited while your game is open to LAN. Please return to the main menu and load the world again.");
        internalHelper.addConfigPort("notloaded", "Settings in here are only available while a world is loaded.");
        internalHelper.addConfigPort("unsupportedelement", "This value cannot be edited in the UI. Please contact the mod author about providing a custom UI for it.");
        internalHelper.addConfigPort("longstring", "This value is too long to be edited in the UI. Please edit it in the config file.");
        internalHelper.addConfigPort("section", "%s...");
        internalHelper.addConfigPort("sectiontext", "Edit");
        internalHelper.addConfigPort("breadcrumb.order", "%1$s %2$s %3$s");
        internalHelper.addConfigPort("breadcrumb.separator", ">");
        internalHelper.addConfigPort("listelement", "%s:");
        internalHelper.addConfigPort("undo", "Undo");
        internalHelper.addConfigPort("undo.tooltip", "Reverts changes on this screen only.");
        internalHelper.addConfigPort("reset", "Reset");
        internalHelper.addConfigPort("reset.tooltip", "Reverts everything on this screen to its default value.");
        internalHelper.addConfigPort("newlistelement", "+");
        internalHelper.addConfigPort("listelementup", "\u23f6");
        internalHelper.addConfigPort("listelementdown", "\u23f7");
        internalHelper.addConfigPort("listelementremove", "\u274c");
        internalHelper.addConfigPort("rangetooltip", "Range: %s");
        internalHelper.addConfigPort("filenametooltip", "File: \"%s\"");
        internalHelper.addConfigPort("common", "Common Options");
        internalHelper.addConfigPort("client", "Client Options");
        internalHelper.addConfigPort("server", "Server Options");
        internalHelper.addConfigPort("restart.game.title", "Minecraft needs to be restarted");
        internalHelper.addConfigPort("restart.game.text", "One or more of the configuration option that were changed will only take effect when the game is started.");
        internalHelper.addConfigPort("restart.server.title", "World needs to be reloaded");
        internalHelper.addConfigPort("restart.server.text", "One or more of the configuration option that were changed will only take effect when the world is reloaded.");
        internalHelper.addConfigPort("restart.return", "Ignore");
        internalHelper.addConfigPort("restart.return.tooltip", "Your changes will have no effect until you restart!");

        // Datapack
        internalHelper.addDataPackDescription(Ohmega.MODID, "Mod resources for Ohmega");
        internalHelper.addDataPackDescription(OhmegaClient.PACK_DARK_ID, "Dark mode pack for Ohmega");

        // Item
        helper.addKeyboundItem(OhmegaItems.getAngelRing(),
                "Angel Ring",
                "Allows the wearer to fly",
                "Press %s to toggle flight");
        builder.add(KEY_ITEM_MODIFIERS_ACCESSORY_ACTIVE, "When active:");

        // Key-binds (type binds handled in OhmegaLangHelper)
        builder.add(KEY_BIND_ACCESSORY_TYPE, "%s %s");
        internalHelper.add(OhmegaKeyMappings.CATEGORY_MAIN, "Ohmega");
        internalHelper.add(OhmegaKeyMappings.CATEGORY_ACCESSORY_SLOTS, "Ohmega - Accessory Slots");
        internalHelper.add(OhmegaKeyMappings.EDIT_MAGNETICS, "Edit UI Magnetics");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_DOWN, "Edit UI Nudge Down");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_LEFT, "Edit UI Nudge Left");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_RIGHT, "Edit UI Nudge Right");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_UP, "Edit UI Nudge Up");
        internalHelper.add(OhmegaKeyMappings.EDIT_REDO, "Edit UI Redo");
        internalHelper.add(OhmegaKeyMappings.EDIT_SHOW_LINES, "Edit UI Show Distance Lines");
        internalHelper.add(OhmegaKeyMappings.EDIT_UNDO, "Edit UI Undo");
        internalHelper.add(OhmegaKeyMappings.OPEN_ACCESSORY_INVENTORY, "Open/Close Accessory Inventory");
        internalHelper.add(OhmegaKeyMappings.OPEN_EDIT_UI, "Open/Close Extension Edit UI");

        // Toast
        internalHelper.addToast(KEY_TOAST_TRANSLATION_TITLE, "Ohmega translations");
        internalHelper.addToast(KEY_TOAST_TRANSLATION_MESSAGE, "Consider translating Ohmega on Crowdin through the config menu");

        // Widget
        builder.add(CrowdinButton.TRANSLATION_KEY, "Crowdin");
        builder.add(FlipEntityButton.TRANSLATION_KEY, "Flip Entity");
        builder.add(ToggleExtensionButton.TRANSLATION_KEY, "Toggle Extension");
        builder.add(ToggleVisibilityButton.TRANSLATION_KEY, "Toggle Visibility");

        // Misc
        builder.add(KEY_NAME, "Ohmega");
        builder.add(KEY_ACCESSORY_EXTENSION, "Accessory Extension");
    }
}
