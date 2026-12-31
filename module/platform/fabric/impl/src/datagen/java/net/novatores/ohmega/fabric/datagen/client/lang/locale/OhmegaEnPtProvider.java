package net.novatores.ohmega.fabric.datagen.client.lang.locale;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.config.ButtonStyle;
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

public final class OhmegaEnPtProvider extends OhmegaLangProvider {
    private static final String SURVIVAL_INVENTORY = "swashbuckler's loot bag";
    private static final String CREATIVE_INVENTORY = "aimless sailor's loot bag";
    private static final String X_COORDINATE = "latitude";
    private static final String Y_COORDINATE = "longitude";
    private static final String EXTENSION_DESCRIPTION_TEMPLATE = """
            Th' %s o' th' doubloon chest in th' %s menu, bearin' t' th' main quart'r o' th' current screen""";
    private static final String TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE = """
            Th' %s o' th' switch chest press'r in th' %s menu when using th' '%s' press'r style, bearin' t' th' main quart'r o' th' current screen""";
    private static final String FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE = """
            Th' %s o' th' flip lubber press'r in th' %s menu, bearin' t' th' main quart'r o' th' current screen""";

    public OhmegaEnPtProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, "en_pt", lookup);
    }

    @SuppressWarnings("UnnecessaryUnicodeEscape")
    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider lookup, @NonNull TranslationBuilder builder) {
        OhmegaLangHelper helper = new OhmegaLangHelper(builder::add, Ohmega.MODID);
        InternalLangHelper internalHelper = new InternalLangHelper(builder);

        // Accessory type
        builder.add(KEY_ACCESSORY_EQUIPPABLE, "Equippable in a doubloon slot");
        builder.add(KEY_ACCESSORY_TYPE, "Type 'yer Doubloon: %s");
        helper.addType(KEY_ACCESSORY_TYPE_NONE, "Em'ty");
        helper.addType(KEY_ACCESSORY_TYPE_GENERIC, "Dull");
        helper.addType(KEY_ACCESSORY_TYPE_NORMAL, "Typical");
        helper.addType(KEY_ACCESSORY_TYPE_UTILITY, "Useful");
        helper.addType(KEY_ACCESSORY_TYPE_SPECIAL, "Shiny");

        // Advancements
        builder.add(KEY_ADVANCEMENT_SLOT_REWARDS, "Grants th' followin' doubloon slots: %s");

        // Commands
        // Misc
        builder.add(CommandUtils.CONTEXT_HOVER, "(look)");
        builder.add(CommandUtils.EXCEPTION_ARGUMENT_LIVING, "Only a livin' lubber may be giv'n fer this thing, but th' giv'n selector gives a non-livin' lubber");
        builder.add(CommandUtils.EXCEPTION_BOUNDS_ARGUMENT, "Thing '%s' o' value %s be out o' bounds, must be greater than or equal t' thing '%s'");
        builder.add(CommandUtils.EXCEPTION_BOUNDS_SLOTS, "Thing '%s' o' value %s be out o' bounds, must be less than or equal t' lubber %s's number o' doubloon slots");
        // Exceptions
        builder.add(AccessoryTypeArgument.EXCEPTION_UNKNOWN_TYPE_KEY, "Unknown doubloon type: '%s'");
        builder.add(AccessoryTypeArgument.EXCEPTION_UNSPECIFIABLE_TYPE_KEY, "Doubloon type '%s' be marked as non-specifiable, and this thing only accepts specifiable types");
        // Nodes
        // Clear
        builder.add(ClearCommand.ROOT_EXCEPTION_MULTIPLE, "No matching treasures were found in %s lubbers' doubloon chests");
        builder.add(ClearCommand.ROOT_EXCEPTION_SINGLE, "No matching treasures were found in lubber %s's doubloon chest");
        builder.add(ClearCommand.ROOT_FEEDBACK_MULTIPLE, "Took %s treasure(s) from %s lubbers' doubloon chests");
        builder.add(ClearCommand.ROOT_FEEDBACK_SINGLE, "Took %s treasure(s) from lubber %s's doubloon chest");
        helper.addServerHelpNode(ClearCommand.ELEMENT_ROOT, "Takes treasures from lubbers' doubloon chests");
        // Debug
        builder.add(AbstractDebugCommand.DATA_FEEDBACK, "Lubber %s has th' followin' doubloon scroll: %s");
        builder.add(AbstractDebugCommand.DATA_FEEDBACK_INDEX, "Lubber %s has th' followin' doubloon scroll entry in index %s: %s");
        helper.addCommonHelpNode(AbstractDebugCommand.ELEMENT_ROOT, "Shows important stuff good fer in fixin' th' magic jar");
        // Extensions
        builder.add(ExtensionsCommand.ROOT_FEEDBACK, "Ohmega knows these %s doubloon quart'r(s): %s");
        helper.addClientHelpNode(ExtensionsCommand.ELEMENT_ROOT, "Shows th' doubloon quart'rs thar Ohmega knows");
        // Help
        helper.addClientHelpNode(AbstractHelpCommand.ELEMENT_ROOT, "Shows a summary on command nodes thar follow '/ohmegac'");
        helper.addServerHelpNode(AbstractHelpCommand.ELEMENT_ROOT, "Shows a summary on command nodes thar follow '/ohmega'");
        // Info
        builder.add(InfoCommand.CROWDIN_FEEDBACK, "Consider translatin' Ohmega on Crowdin by clickin' on this message!");
        builder.add(InfoCommand.DISCORD_FEEDBACK, "If ye need help with th' API or want t' send messages in bottles, click this message t' board Ohmega's Discord voyage");
        builder.add(InfoCommand.REPORT_FEEDBACK, "Cheers fer using Ohmega, if you want t' report a leak, click this message t' open our issue tracker");
        builder.add(InfoCommand.WIKI_FEEDBACK, "Want t' make a magic jar with Ohmega? Click this message t' open th' Ohmega wiki t' learn how");
        helper.addClientHelpNode(InfoCommand.ELEMENT_ROOT, "Shows stuff about th' magic jar -- th' Discord voyage invite, where t' report leaks, etc.");
        // Item
        builder.add(ItemCommand.ARGUMENT_INDEX_EXCEPTION, "Index %s be off th' ship! Must be below %s");
        builder.add(ItemCommand.GET_FEEDBACK, "Lubber %s has %s in index %s o' their doubloon chest");
        builder.add(ItemCommand.SET_FEEDBACK_MULTIPLE, "Set stack in index %s o' %s lubbers' doubloon chests t' %s %s");
        builder.add(ItemCommand.SET_FEEDBACK_SINGLE, "Set stack in index %s o' lubber %s's doubloon chest t' %s %s");
        builder.add(AbstractItemCommand.TYPE_FEEDBACK, "Treasure '%s' has effectiv' doubloon type '%s'");
        helper.addCommonHelpNode(AbstractItemCommand.ELEMENT_ROOT, "Allows fer gettin' or settin' treasures in lubbers' doubloon chests");
        // Items
        builder.add(ItemsCommand.ROOT_FEEDBACK, "Lubber %s has th' followin' treasures in their doubloon chest: %s");
        builder.add(ItemsCommand.ROOT_FEEDBACK_EMPTY, "Lubber %s has no treasures in their doubloon chest");
        helper.addServerHelpNode(ItemsCommand.ELEMENT_ROOT, "Shows treasures in a lubber's doubloon chest");
        // Slots\
        builder.add(SlotsCommand.ADD_FEEDBACK_MULTIPLE, "Added %s doubloon slot(s) o' type '%s' t' %s lubbers' doubloon chests");
        builder.add(SlotsCommand.ADD_FEEDBACK_SINGLE, "Added %s doubloon slot(s) o' type '%s' t' lubber %s's doubloon chest");
        builder.add(SlotsCommand.CLEAR_EXCEPTION_MULTIPLE, "No doubloon slots were found on %s lubbers");
        builder.add(SlotsCommand.CLEAR_EXCEPTION_SINGLE, "No doubloon slots were found on lubber %s");
        builder.add(SlotsCommand.CLEAR_FEEDBACK_MULTIPLE, "Took %s doubloon slot(s) from %s lubbers");
        builder.add(SlotsCommand.CLEAR_FEEDBACK_SINGLE, "Took %s doubloon slot(s) from lubber %s");
        builder.add(SlotsCommand.DEFAULT_FEEDBACK_MULTIPLE, "Set %s lubbers' doubloon slots t' default");
        builder.add(SlotsCommand.DEFAULT_FEEDBACK_SINGLE, "Set lubber %s's doubloon slots t' default");
        builder.add(SlotsCommand.GET_FEEDBACK_RANGED, "Lubber %s has %s doubloon slots with these types: %s");
        builder.add(SlotsCommand.GET_FEEDBACK, "Slot with index %s in lubber %s's doubloon chest be o' type '%s'");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_MULTIPLE, "Inherited lubber %s's doubloon slots fer %s lubbers");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_RANGED_MULTIPLE, "Inherited lubber %s's doubloon slots fer %s lubbers fer indexes %s t' %s");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_RANGED_SINGLE, "Inherited lubber %s's doubloon slots fer lubber %s fer indexes %s t' %s");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_SINGLE, "Inherited lubber %s's doubloon slots fer lubber %s");
        builder.add(SlotsCommand.INSERT_FEEDBACK_MULTIPLE, "Inserted %s doubloon slot(s) o' type '%s' at index %s in %s lubbers' doubloon chests");
        builder.add(SlotsCommand.INSERT_FEEDBACK_SINGLE, "Inserted %s doubloon slot(s) o' type '%s' at index %s in lubber %s's doubloon chest");
        builder.add(SlotsCommand.REMOVE_FEEDBACK_MULTIPLE, "Took %s doubloon slot(s) from %s lubbers");
        builder.add(SlotsCommand.REMOVE_FEEDBACK_SINGLE, "Took %s doubloon slot(s) from lubber %s");
        builder.add(SlotsCommand.SET_FEEDBACK_MULTIPLE, "Set doubloon slot with index %s in %s lubbers' doubloon chests t' type '%s'");
        builder.add(SlotsCommand.SET_FEEDBACK_RANGED_MULTIPLE, "Set doubloon slots with indexes %s t' %s in %s lubbers' doubloon chests t' type '%s'");
        builder.add(SlotsCommand.SET_FEEDBACK_RANGED_SINGLE, "Set doubloon slots with indexes %s t' %s in lubber %s's doubloon chest t' type '%s'");
        builder.add(SlotsCommand.SET_FEEDBACK_SINGLE, "Set doubloon slot with index %s in lubber %s's doubloon chest t' type '%s'");
        builder.add(SlotsCommand.TRACKING_FEEDBACK_DEFAULT, "Lubber %s be tracking th' default doubloon slots");
        builder.add(SlotsCommand.TRACKING_FEEDBACK_NONE, "Lubber %s be not tracking any other doubloon slots");
        builder.add(SlotsCommand.UNTRACK_FEEDBACK_MULTIPLE, "Untracked %s lubbers' doubloon slots");
        builder.add(SlotsCommand.UNTRACK_FEEDBACK_SINGLE, "Untracked lubber %s's doubloon slots");
        helper.addServerHelpNode(SlotsCommand.ELEMENT_ROOT, "Perform operations or query many things to do with lubbers' doubloon slots");
        // Type
        builder.add(TypesCommand.LIST_FEEDBACK, "Thar be %s doubloon type(s) recognised atop this land: %s");
        builder.add(TypesCommand.QUERY_FEEDBACK, "Doubloon type '%s' has th' followin' manifest scribbles: %s");
        helper.addCommonHelpNode(TypesCommand.ELEMENT_ROOT, "Query stuff to do with th' doubloon types thar Ohmega knows");

        // Config
        internalHelper.addConfigTitle("Ohmega Ship Logs");

        // Client
        internalHelper.addConfigSection(KEY_CONFIG_SECTION_CLIENT, "Ohmega Crew", "Ohmega Crew Log");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.COMPATIBILITY_MODE_KEY,
                "Compatibility Mode",
                """
                        Disables or reworks some useful yet mostly infrequent occur'nces thar might improve yer magic jar compatibility in rare cases""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SHOW_TRANSLATION_TOAST_KEY,
                "Fly Translation Flag",
                """
                        If aye, will fly a flag bearin' t' Ohmega Crowdin translations on sailing a sea.
                        Thar be automatically set t' nay after th' first pop-up, making it only fly once""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.TOGGLE_EXTENSION_BUTTON_STYLE_KEY,
                "Switch Chest Press'r Style",
                """
                        Style o' th' doubloon chest press'r
                        DEFAULT: Th' typical Ohmega press'r style
                        LEGACY: A Curios/Baubles inspired press'r thar draws next t' th' player model in th' loot bag
                        TAG_LEFT: A small tag-like press'r appearing just off th' top left corner o' th' loot bag
                        TAG_RIGHT: A small tag-like press'r appearing just off th' top right corner o' th' loot bag
                        HIDDEN: Will not draw, use th' dedicated keybind t' open th' doubloon chest instead""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.ACCESSORY_EXTENSION_ID_KEY,
                "Doubloon Chest Mark'r",
                """
                        Th' doubloon chest type t' use, other magic jars can register custom doubloon chests, which can be put here""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.FILL_DIRECTION_KEY,
                "Fill Bearin'",
                """
                        Th' bearin' thar doubloon slots will fill up in""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_COLUMNS_KEY,
                "Most Masts",
                """
                        Th' most masts t' render""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_ROWS,
                "Most Rows",
                """
                        Th' most number o' slots per mast
                        If buckled, a new mast will be made if it does not be more than 'maxColumns'""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_RENDERED_ROWS,
                "Most Draw Rows",
                """
                        Th' maximum number o' slots t' draw per mast""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SCROLLBAR_SIDE,
                "Scroll-bar Bearin'",
                """
                        Th' bearin' thar a scroll-bar will be placed (when profitabl')""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.ALWAYS_RENDER_SCROLLBAR,
                "Most Draw Rows",
                """
                        Wheth'r we should always render th' scroll-bar""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SHOW_HOVER_TOOLTIP_KEY,
                "Show Look Scribble",
                """
                        If aye, will show a scribble box o' th' type o' doubloon slot when it is hovered over""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.RENDER_ACCESSORIES_KEY,
                "Show Doubloons",
                """
                        If aye, will show doubloons on ye crew when makin' sense, or stows em away if nay""");
        // Edit UI
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_EDIT_UI,
                "Draft UI",
                """
                        Contains some ship log scribbles pertaining t' th' Draft UI""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_EDIT_UI, "Steer");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.BACKGROUND_ALPHA_KEY,
                "Background Alpha",
                """
                        Th' alpha value fer th' background o' th' Draft UI""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAGNETICS_STRENGTH_KEY,
                "Spookies Strength",
                """
                        Th' most small box distance where spooky lines will be want'd fer snappin'""");
        // Positions
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_TOGGLE_EXTENSION_BUTTON,
                "Switch Chest Press'r",
                """
                        Holds map coordinates fer th' toggle extension press'r""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_TOGGLE_EXTENSION_BUTTON, "Steer");
        // Survival
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_POSITIONS,
                "Positions",
                """
                        Makes where certain Ohmega elements be put on diff'rent screens""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_POSITIONS, "Steer");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_SURVIVAL,
                "Swashbuckler's Loot Bag",
                """
                        Holds map coordinates fer th' swashbuckler's loot bag""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_SURVIVAL, "Steer");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_EXTENSION_X_KEY,
                "Chest Latitude",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_EXTENSION_Y_KEY,
                "Chest Longitude",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_DEFAULT_X_KEY,
                "Switch Chest Press'r Default Latitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_DEFAULT_Y_KEY,
                "Switch Chest Press'r Default Longitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_LEGACY_X_KEY,
                "Switch Chest Press'r Legacy Latitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_LEGACY_Y_KEY,
                "Switch Chest Press'r Legacy Longitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_X_KEY,
                "Switch Chest Press'r Tag Left Latitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_Y_KEY,
                "Switch Chest Press'r Tag Left Longitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_X_KEY,
                "Switch Chest Press'r Tag Right Latitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_Y_KEY,
                "Switch Chest Press'r Tag Right Longitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_FLIP_ENTITY_BUTTON_X_KEY,
                "Flip Lubber Press'r Latitude",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_FLIP_ENTITY_BUTTON_Y_KEY,
                "Flip Lubber Press'r Longitude",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY));
        // Creative
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_CREATIVE,
                "Aimless Sailor's Loot bag",
                """
                        Holds map coordinates fer th' aimless sailor's loot bag""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_CREATIVE, "Steer");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_EXTENSION_X_KEY,
                "Chest Latitude",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_EXTENSION_Y_KEY,
                "Chest Longitude",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_DEFAULT_X_KEY,
                "Switch Chest Press'r Default Latitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_DEFAULT_Y_KEY,
                "Switch Chest Press'r Default Longitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_LEGACY_X_KEY,
                "Switch Chest Press'r Legacy Latitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_LEGACY_Y_KEY,
                "Switch Chest Press'r Legacy Longitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_X_KEY,
                "Switch Chest Press'r Tag Left Latitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_Y_KEY,
                "Switch Chest Press'r Tag Left Longitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_X_KEY,
                "Switch Chest Press'r Tag Right Latitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_Y_KEY,
                "Switch Chest Press'r Tag Right Longitude",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_FLIP_ENTITY_BUTTON_X_KEY,
                "Flip Lubber Press'r Latitude",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_FLIP_ENTITY_BUTTON_Y_KEY,
                "Flip Lubber Press'r Longitude",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY));

        // Server
        internalHelper.addConfigSection(KEY_CONFIG_SECTION_SERVER, "Ohmega Cap'n", "Ohmega Cap'n's Log");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.DEFAULT_SLOT_TYPES_KEY,
                "Typical Slot Types",
                """
                        States th' types and number o' slots t' default t' fer th' doubloon loot bag""");
        internalHelper.addConfigButton(OhmegaServerConfig.Service.DEFAULT_SLOT_TYPES_KEY, "Steer");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.SHRINK_DEFAULT_SLOT_TYPES_KEY,
                "Shrink Typical Slot Types",
                """
                        If aye, will automatically shrink th' default slot types thinkin' on known treasures' types.
                        Thar means thar if a doubloon type exists but no treasures be tagged with it, all things o' th' type will be removed from th' default slot list""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.KEYBOUND_SLOT_TYPES_KEY,
                "Key-bound Slot Types",
                """
                        Defines th' types o' doubloons thar can be key-bound""");
        internalHelper.addConfigButton(OhmegaServerConfig.Service.KEYBOUND_SLOT_TYPES_KEY, "Steer");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.KEEP_ACCESSORIES_BEHAVIOUR_KEY,
                "Keep Doubloons Behaviour",
                """
                        States how t' handle crew death in terms o' dropping doubloons
                        DEFAULT: Uses th' vanilla 'keepInventory' game-rule
                        ALWAYS_ON: Will ne'er drop doubloons on death
                        ALWAYS_OFF: Will always drop doubloons on death""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.DISABLE_ACCESSORY_TYPES_KEY,
                "Disable Doubloon Types",
                """
                        If aye, there be no doubloon types thar will be used, and they will all be overridden by cap'n's orders, changing them all t' 'ohmega:generic'""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.ALLOW_HIDE_ACCESSORIES_KEY,
                "Allow Hide Doubloons",
                """
                        Will prevent ye crew from hidin' doubloons if nay, so thar they always be out""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.INJECT_VANILLA_CLEAR_KEY,
                "Inject Vanilla Clear",
                """
                        Pirates th' doubloon clearin' int' vanilla loot bag clearin'""");

        // Datapack
        internalHelper.addDataPackDescription(Ohmega.MODID, "Magic Jar treasures fer Ohmega");
        internalHelper.addDataPackDescription(OhmegaClient.PACK_DARK_ID, "Eye patch pack fer Ohmega");

        // Item
        helper.addKeyboundItem(OhmegaItems.getAngelRing(),
                "Davy Jones' Ring",
                "Permits th' bearer t' plunder",
                "Thunk %s t' switch plunder'n");
        builder.add(KEY_ITEM_MODIFIERS_ACCESSORY_ACTIVE, "When goin':");

        // Key-binds (type binds handled in OhmegaLangHelper)
        builder.add(KEY_BIND_ACCESSORY_TYPE, "%s %s");
        internalHelper.add(OhmegaKeyMappings.CATEGORY_MAIN, "Ohmega");
        internalHelper.add(OhmegaKeyMappings.CATEGORY_ACCESSORY_SLOTS, "Ohmega - Doubloon Slots");
        internalHelper.add(OhmegaKeyMappings.EDIT_MAGNETICS, "Draft UI Spookies");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_DOWN, "Draft UI Nudge off th' Plank");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_LEFT, "Draft UI Nudge Port");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_RIGHT, "Draft UI Nudge Starboard");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_UP, "Draft UI Nudge t' th' Heavens");
        internalHelper.add(OhmegaKeyMappings.EDIT_REDO, "Draft UI Rebuckle");
        internalHelper.add(OhmegaKeyMappings.EDIT_SHOW_LINES, "Draft UI Pres'nt Journey Lines");
        internalHelper.add(OhmegaKeyMappings.EDIT_UNDO, "Draft UI Unbuckle");
        internalHelper.add(OhmegaKeyMappings.OPEN_ACCESSORY_INVENTORY, "Open/Shut Doubloon Chest");
        internalHelper.add(OhmegaKeyMappings.OPEN_EDIT_UI, "Open/Shut Draft UI Quart'rs");

        // Toast
        internalHelper.addToast(KEY_TOAST_TRANSLATION_TITLE, "Ohmega translations");
        internalHelper.addToast(KEY_TOAST_TRANSLATION_MESSAGE, "Consider translating Ohmega on Crowdin through th' log menu");

        // Widget
        builder.add(CrowdinButton.TRANSLATION_KEY, "Crowdin");
        builder.add(FlipEntityButton.TRANSLATION_KEY, "Flip Lubber");
        builder.add(ToggleExtensionButton.TRANSLATION_KEY, "Switch Quart'rs");
        builder.add(ToggleVisibilityButton.TRANSLATION_KEY, "Switch Visibility");

        // Misc
        builder.add(KEY_NAME, "Ohmega");
        builder.add(KEY_ACCESSORY_EXTENSION, "Doubloon Quart'rs");
    }
}
