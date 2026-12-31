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

public final class OhmegaLolUsProvider extends OhmegaLangProvider {
    private static final String SURVIVAL_INVENTORY = "sirvivil inventori";
    private static final String CREATIVE_INVENTORY = "haxxer inventori";
    private static final String X_COORDINATE = "dat way";
    private static final String Y_COORDINATE = "dis way";
    private static final String EXTENSION_DESCRIPTION_TEMPLATE = """
            Teh %s ov teh kit-cat inventori in teh %s meneow, home iz teh main bit ov teh current fing""";
    private static final String TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE = """
            Teh %s ov teh kit-cat box buton in teh %s meneow when using teh '%s' buton style, home iz teh main bit ov teh current fing""";
    private static final String FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE = """
            Teh %s ov teh flip cat buton in teh %s meneow, home iz teh main bit ov teh current fing""";

    public OhmegaLolUsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, "lol_us", lookup);
    }

    @SuppressWarnings("UnnecessaryUnicodeEscape")
    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider lookup, @NonNull TranslationBuilder builder) {
        OhmegaLangHelper helper = new OhmegaLangHelper(builder::add, Ohmega.MODID);
        InternalLangHelper internalHelper = new InternalLangHelper(builder);

        // Accessory type
        builder.add(KEY_ACCESSORY_EQUIPPABLE, "Wearabul in a kit-cat slot");
        builder.add(KEY_ACCESSORY_TYPE, "Kit-cat flavr: %s");
        helper.addType(KEY_ACCESSORY_TYPE_NONE, "no");
        helper.addType(KEY_ACCESSORY_TYPE_GENERIC, "borinz");
        helper.addType(KEY_ACCESSORY_TYPE_NORMAL, "Regulr");
        helper.addType(KEY_ACCESSORY_TYPE_UTILITY, "SCRATCHEZ");
        helper.addType(KEY_ACCESSORY_TYPE_SPECIAL, "Sparkel");

        // Advancements
        builder.add(KEY_ADVANCEMENT_SLOT_REWARDS, "Givz deez kit-cat slotz: %s");

        // Commands
        // Misc
        builder.add(CommandUtils.CONTEXT_HOVER, "(meow)");
        builder.add(CommandUtils.EXCEPTION_ARGUMENT_LIVING, "Cat iz ded n cat doezn't wan ded cat");
        builder.add(CommandUtils.EXCEPTION_BOUNDS_ARGUMENT, "Fing '%s' dat iz %s iz out ov bounds, shud be bigr or samez as fing '%s'");
        builder.add(CommandUtils.EXCEPTION_BOUNDS_SLOTS, "Fing '%s' ov dat iz %s iz out ov bounds, shud be smolr or samez as cat %s'z numbr ov kit-cat slotz");
        // Exceptions
        builder.add(AccessoryTypeArgument.EXCEPTION_UNKNOWN_TYPE_KEY, "Cat doezn't know diz kit-cat flavr: '%s'");
        builder.add(AccessoryTypeArgument.EXCEPTION_UNSPECIFIABLE_TYPE_KEY, "Kit-cat flavr '%s' izn't speakablez, diz only want speakablez flavrz");
        // Nodes
        // Clear
        builder.add(ClearCommand.ROOT_EXCEPTION_MULTIPLE, "No findz dat in %s catz' kit-cat inventori");
        builder.add(ClearCommand.ROOT_EXCEPTION_SINGLE, "No findz dat in cat %s'z kit-cat inventori");
        builder.add(ClearCommand.ROOT_FEEDBACK_MULTIPLE, "SWIPD %s fing(z) fwom %s catz' kit-cat inventoriz");
        builder.add(ClearCommand.ROOT_FEEDBACK_SINGLE, "SWIPD %s fing(z) from cat %s'z kit-cat inventori");
        helper.addServerHelpNode(ClearCommand.ELEMENT_ROOT, "SWIPZ fingz from catz' kit-cat inventoriz");
        // Debug
        builder.add(AbstractDebugCommand.DATA_FEEDBACK, "Cat %s haz diz kit-cat data: %s");
        builder.add(AbstractDebugCommand.DATA_FEEDBACK_INDEX, "Cat %s haz diz kit-cat data in place %s: %s");
        helper.addCommonHelpNode(AbstractDebugCommand.ELEMENT_ROOT, "Showz tasty fingz fer fixining Ohmegawd");
        // Extensions
        builder.add(ExtensionsCommand.ROOT_FEEDBACK, "Ohmegawd knowz deez %s kit-cat box(z): %s");
        helper.addClientHelpNode(ExtensionsCommand.ELEMENT_ROOT, "Showz der kit-cat boxz dat Ohmegawd knowz");
        // Help
        helper.addClientHelpNode(AbstractHelpCommand.ELEMENT_ROOT, "Showz stuf 2 do wif comand nodez followin '/ohmegac'");
        helper.addServerHelpNode(AbstractHelpCommand.ELEMENT_ROOT, "Showz stuf 2 do wif comand nodez followin '/ohmega'");
        // Info
        builder.add(InfoCommand.CROWDIN_FEEDBACK, "Fink abowt tranzlating Ohmegawd on Crowdin by pokin diz meowsage!");
        builder.add(InfoCommand.DISCORD_FEEDBACK, "If yu needz helpz wif teh API (???) or want 2 giv feedbak, pok diz meowsage 2 get in Ohmegawd's Discord servr");
        builder.add(InfoCommand.REPORT_FEEDBACK, "Thankz 4 uzing Ohmegawd, iv yu wantz 2 report a mous, pok diz meowsage 2 open owr mous trackerr");
        builder.add(InfoCommand.WIKI_FEEDBACK, "Wantz 2 make an Ohmegawd fing? Pok diz meowsage 2 open teh Ohmegawd wiki 2 learn how");
        helper.addClientHelpNode(InfoCommand.ELEMENT_ROOT, "Showz stuf about Ohmegawd -- the Discord server invit, wher 2 report mousez, etc.......");
        // Item
        builder.add(ItemCommand.ARGUMENT_INDEX_EXCEPTION, "Dat %s doezn't work! Haz 2 be below %s");
        builder.add(ItemCommand.GET_FEEDBACK, "Cat %s haz %s in place %s ov der kit-cat inventori");
        builder.add(ItemCommand.SET_FEEDBACK_MULTIPLE, "Maded item in place %s ov %s catz' kit-cat inventoriz 2 %s %s");
        builder.add(ItemCommand.SET_FEEDBACK_SINGLE, "Maded stack in place %s ov cat %s'z kit-cat inventori 2 %s %s");
        builder.add(AbstractItemCommand.TYPE_FEEDBACK, "Fing '%s' haz efektiv kit-cat flavr '%s'");
        helper.addCommonHelpNode(AbstractItemCommand.ELEMENT_ROOT, "Letz u get or set itemz in placez ov catz' kit-cat inventoriz");
        // Items
        builder.add(ItemsCommand.ROOT_FEEDBACK, "Cat %s haz teh following fingz in der kit-cat inventori: %s");
        builder.add(ItemsCommand.ROOT_FEEDBACK_EMPTY, "Cat %s haz no fingz in der kit-cat inventori");
        helper.addServerHelpNode(ItemsCommand.ELEMENT_ROOT, "Showz itemz in a cat's kit-cat inventori");
        // Slots
        builder.add(SlotsCommand.ADD_FEEDBACK_MULTIPLE, "Put %s kit-cat slot(z) ov flavr '%s' in %s catz' kit-cat inventoriz");
        builder.add(SlotsCommand.ADD_FEEDBACK_SINGLE, "Put %s kit-cat slot(z) ov flavr '%s' in cat %s'z kit-cat inventori");
        builder.add(SlotsCommand.CLEAR_EXCEPTION_MULTIPLE, "No kit-cat slotz wuz findz on %s catz");
        builder.add(SlotsCommand.CLEAR_EXCEPTION_SINGLE, "No kit-cat slotz wuz findz on cat %s");
        builder.add(SlotsCommand.CLEAR_FEEDBACK_MULTIPLE, "SWIPD %s kit-cat slot(z) from %s catz");
        builder.add(SlotsCommand.CLEAR_FEEDBACK_SINGLE, "SWIPD %s kit-cat slot(z) from cat %s");
        builder.add(SlotsCommand.DEFAULT_FEEDBACK_MULTIPLE, "Maded %s catz' kit-cat slotz 2 defolt");
        builder.add(SlotsCommand.DEFAULT_FEEDBACK_SINGLE, "Maded cat %s'z kit-cat slotz 2 defolt");
        builder.add(SlotsCommand.GET_FEEDBACK_RANGED, "Cat %s haz %s kit-cat slotz wif deez kit-cat flavrz: %s");
        builder.add(SlotsCommand.GET_FEEDBACK, "Slot wif place %s in cat %s'z kit-cat inventori iz ov flavr '%s'");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_MULTIPLE, "Cat %s'z kit-cat slotz iz now %s othr catz' kit-cat slotz");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_RANGED_MULTIPLE, "Cat %s'z kit-cat slotz iz now %s other catz' kit-cat slotz fer placez %s 2 %s");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_RANGED_SINGLE, "Cat %s'z kit-cat slotz iz now cat %s'z kit-cat slotz fer placez %s 2 %s");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_SINGLE, "Cat %s'z kit-cat slotz is now cat %s'z kit-cat slotz");
        builder.add(SlotsCommand.INSERT_FEEDBACK_MULTIPLE, "Putted in %s kit-cat slot(z) ov flavr '%s' at place %s in %s catz' kit-cat inventoriz");
        builder.add(SlotsCommand.INSERT_FEEDBACK_SINGLE, "Putted in %s kit-cat slot(z) ov flavr '%s' at place %s in cat %s'z kit-cat inventori");
        builder.add(SlotsCommand.REMOVE_FEEDBACK_MULTIPLE, "SWIPD %s kit-cat slot(z) from %s catz");
        builder.add(SlotsCommand.REMOVE_FEEDBACK_SINGLE, "SWIPD %s kit-cat slot(z) from cat %s");
        builder.add(SlotsCommand.SET_FEEDBACK_MULTIPLE, "Maded kit-cat slot wif place %s in %s catz' kit-cat inventoriz 2 flavr '%s'");
        builder.add(SlotsCommand.SET_FEEDBACK_RANGED_MULTIPLE, "Maded kit-cat slotz wif placez %s 2 %s in %s catz' kit-cat inventoriz 2 flavr '%s'");
        builder.add(SlotsCommand.SET_FEEDBACK_RANGED_SINGLE, "Maded kit-cat slotz wif placez %s 2 %s in cat %s'z kit-cat inventori 2 flavr '%s'");
        builder.add(SlotsCommand.SET_FEEDBACK_SINGLE, "Maded kit-cat slot wif place %s in cat %s'z kit-cat inventori 2 flavr '%s'");
        builder.add(SlotsCommand.TRACKING_FEEDBACK_DEFAULT, "Cat %s iz spyin' on teh defolt kit-cat slotz");
        builder.add(SlotsCommand.TRACKING_FEEDBACK_NONE, "Cat %s izn't spyin' on any other kit-cat slotz");
        builder.add(SlotsCommand.UNTRACK_FEEDBACK_MULTIPLE, "Maded %s catz' kit-cat slotz loneleh");
        builder.add(SlotsCommand.UNTRACK_FEEDBACK_SINGLE, "Maded cat %s'z kit-cat slotz loneleh");
        helper.addServerHelpNode(SlotsCommand.ELEMENT_ROOT, "Do fingz or aks many fingz to do wif catz' kit-cat slotz");
        // Type
        builder.add(TypesCommand.LIST_FEEDBACK, "Der iz %s kit-cat flavr(z) dat we know ov: %s");
        builder.add(TypesCommand.QUERY_FEEDBACK, "Kit-cat flavr '%s' haz deez pwoperteez: %s");
        helper.addCommonHelpNode(TypesCommand.ELEMENT_ROOT, "Akz fingz to do wif der kit-cat flavrz dat Ohmegawd knowz ov");

        // Config
        internalHelper.addConfigTitle("Ohmegawd Setinz");

        // Client
        internalHelper.addConfigSection(KEY_CONFIG_SECTION_CLIENT, "Ohmegawd MEEEE", "Ohmegawd MEEEE Setinz");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.COMPATIBILITY_MODE_KEY,
                "Friendz Mode",
                """
                        Kilz or respinz sum gud but mostly not der fingz dat can make bettr yur der fingz sumtimez""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SHOW_TRANSLATION_TOAST_KEY,
                "Makez Tranzlation Fing Show",
                """
                        If yiss, will fly a flag bearin' 2 Ohmegawd Crowdin translations on sailing a sea.
                        Diz be automatically maded 2 naw after teh first pop-up, so it only show once""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.TOGGLE_EXTENSION_BUTTON_STYLE_KEY,
                "Kit-cat Box Buton Style",
                """
                        Style ov teh kit-cat inventori buton
                        DEFAULT: Teh bestst Ohmegawd buton style
                        LEGACY: A Curios/Baubles inspird buton dat apeerz next 2 teh cat model in teh inventori
                        TAG_LEFT: A smol tag-lik buton dat iz appearin' just off teh top left corner ov teh inventori
                        TAG_RIGHT: A smol tag-like buton appearing just off teh top right corner ov teh inventori
                        HIDDEN: Itz not ther""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.ACCESSORY_EXTENSION_ID_KEY,
                "Kit-cat Box Flavr",
                """
                        Teh kit-cat inventori flavr 2 use, other fings can add der own kit-cat inventoriz, which can be putz here""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.FILL_DIRECTION_KEY,
                "Putter Direcshon",
                """
                        Teh direcshon dat kit-cat slotz will be fillingz up in""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_COLUMNS_KEY,
                "MOST SCRATCHEZPOSTZ",
                """
                        TEH MOST SCRATCHEZPOSTZ TO HAV""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_ROWS,
                "MOST SIDWAYZ SCRATCHEZPOSTZ",
                """
                        TEH MOST NUMBR OF SIDWAYZ SCRATCHEZPOSTZ
                        If scratchd out, a new SCRATCHEZPOST will be made iv it doezn't iz more den 'maxColumns'""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_RENDERED_ROWS,
                "MOST SEEABLEZ SIDWAYZ SCRATCHEZPOSTZ",
                """
                        TEH MOST NUMBR OF SIDWAYZ SCRATCHEZPOSTZ YU SEE""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SCROLLBAR_SIDE,
                "SCROLYZPOST DIRECSHON",
                """
                        Teh direcshon dat teh SCROLYZPOST will be putted iv it can""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.ALWAYS_RENDER_SCROLLBAR,
                "AWLAYZ MAKE SCROLYZPOST SEEABLEZ",
                """
                        If yiss, alwayz showz teh SCROLYZPOST""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SHOW_HOVER_TOOLTIP_KEY,
                "Show Meower",
                """
                        If yiss, showz a meower box ov teh flavr ov kit-cat slot when it is meowed on""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.RENDER_ACCESSORIES_KEY,
                "Show Kit-catz",
                """
                        If yiss, showz kit-catz on catz wen wantz, never wantz if naw""");
        // Edit UI
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_EDIT_UI,
                "Kit-cat Box Pokinz",
                """
                        Haz sum Kit-cat box pokin' setinz""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_EDIT_UI, "Claw");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.BACKGROUND_ALPHA_KEY,
                "Backgrownd Alfa",
                """
                        Teh alfaness fer teh backgrownd ov teh Kit-cat box pokin'""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAGNETICS_STRENGTH_KEY,
                "Fridj Strength",
                """
                        How much cat needz 2 poke at a fridj fing 2 nock it off""");
        // Positions
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_TOGGLE_EXTENSION_BUTTON,
                "Kit-cat Box Button",
                """
                        Haz positionz fer teh kit-cat box buton""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_TOGGLE_EXTENSION_BUTTON, "Claw");
        // Survival
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_POSITIONS,
                "Placez",
                """
                        Makes wher sum Ohmegawd fings be putted in placez""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_POSITIONS, "Claw");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_SURVIVAL,
                "Sirvivil Inventori",
                """
                        Haz positionz fer teh sirvivil inventori""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_SURVIVAL, "Claw");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_EXTENSION_X_KEY,
                "Box Dat Way",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_EXTENSION_Y_KEY,
                "Box Dis Way",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_DEFAULT_X_KEY,
                "Kit-cat Box Buton Default Dat Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_DEFAULT_Y_KEY,
                "Kit-cat Box Buton Default Dis Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_LEGACY_X_KEY,
                "Kit-cat Box Buton Legacy Dat Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_LEGACY_Y_KEY,
                "Kit-cat Box Buton Legacy Dis Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_X_KEY,
                "Kit-cat Box Buton Tag Left Dat Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_Y_KEY,
                "Kit-cat Box Buton Tag Left Dis Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_X_KEY,
                "Kit-cat Box Buton Tag Right Dat Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_Y_KEY,
                "Kit-cat Box Buton Tag Right Dis Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_FLIP_ENTITY_BUTTON_X_KEY,
                "Flip Cat Buton Dat Way",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_FLIP_ENTITY_BUTTON_Y_KEY,
                "Flip Cat Buton Dis Way",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY));
        // Creative
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_CREATIVE,
                "Haxxer Inventori",
                """
                        Haz positionz fer teh haxxer inventori""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_CREATIVE, "Claw");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_EXTENSION_X_KEY,
                "Box Dat Way",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_EXTENSION_Y_KEY,
                "Box Dis Way",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_DEFAULT_X_KEY,
                "Kit-cat Box Buton Default Dat Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_DEFAULT_Y_KEY,
                "Kit-cat Box Buton Default Dis Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_LEGACY_X_KEY,
                "Kit-cat Box Buton Legacy Dat Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_LEGACY_Y_KEY,
                "Kit-cat Box Buton Legacy Dis Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_X_KEY,
                "Kit-cat Box Buton Tag Left Dat Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_Y_KEY,
                "Kit-cat Box Buton Tag Left Dis Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_X_KEY,
                "Kit-cat Box Buton Tag Right Dat Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_Y_KEY,
                "Kit-cat Box Buton Tag Right Dis Way",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_FLIP_ENTITY_BUTTON_X_KEY,
                "Flip Cat Buton Dat Way",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_FLIP_ENTITY_BUTTON_Y_KEY,
                "Flip Cat Buton Dis Way",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY));

        // Server
        internalHelper.addConfigSection(KEY_CONFIG_SECTION_SERVER, "Ohmegawd Friendz", "Ohmegawd Friendz Setinz");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.DEFAULT_SLOT_TYPES_KEY,
                "Defolt Slot Flavrz",
                """
                        Makez teh flavrz and numbr ov slotz 2 defolt 2 fer teh kit-cat inventori""");
        internalHelper.addConfigButton(OhmegaServerConfig.Service.DEFAULT_SLOT_TYPES_KEY, "Claw");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.SHRINK_DEFAULT_SLOT_TYPES_KEY,
                "Shrink Typical Slot Types",
                """
                        If yiss, makez teh defolt slot flavrz be smolr smartzly.
                        Diss meanz dat iv a kit-cat flavr be aliv but no fingz be tagged wif it, all fingz ov teh flavr will be killd from teh defolt slotz""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.KEYBOUND_SLOT_TYPES_KEY,
                "Kee-bound Slot Kit-cat Flavrz",
                """
                        Defines teh flavrz ov kit-catz dat can be kee blinded""");
        internalHelper.addConfigButton(OhmegaServerConfig.Service.KEYBOUND_SLOT_TYPES_KEY, "Claw");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.KEEP_ACCESSORIES_BEHAVIOUR_KEY,
                "Keep Kit-catz Behaviour",
                """
                        Makez how kit-catz drop from ded catz
                        DEFAULT: Uses teh vanilla 'keepInventory' gemrul
                        ALWAYS_ON: No drop kit-catz on dieding
                        ALWAYS_OFF: Drop kit-catz on dieding ALL TEIM""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.DISABLE_ACCESSORY_TYPES_KEY,
                "No Kit-cat Flavrz",
                """
                        If yiss, there be no kit-cat flavrz dat will be used, and dey will all be VERY BLAND az 'ohmega:generic' flavr""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.ALLOW_HIDE_ACCESSORIES_KEY,
                "Make Alow Hide Kit-catz",
                """
                        If naw will make catz no abl 2 hide kit-catz""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.INJECT_VANILLA_CLEAR_KEY,
                "SCRATCH Vanilla Clear",
                """
                        Scratchez teh kit-cat clearingz 2 teh vanilla inventori clearingz""");

        // Datapack
        internalHelper.addDataPackDescription(Ohmega.MODID, "Fing fingz fer Ohmegawd");
        internalHelper.addDataPackDescription(OhmegaClient.PACK_DARK_ID, "Tabi cat fing fer Ohmegawd");

        // Item
        helper.addKeyboundItem(OhmegaItems.getAngelRing(),
                "GOD CAT RING",
                "Makes teh cat go wheeeeeeee",
                "Tap %s 2 yiss or naw wheeeeeeee");
        builder.add(KEY_ITEM_MODIFIERS_ACCESSORY_ACTIVE, "Wen meow:");

        // Key-binds (type binds handled in OhmegaLangHelper)
        builder.add(KEY_BIND_ACCESSORY_TYPE, "%s %s");
        internalHelper.add(OhmegaKeyMappings.CATEGORY_MAIN, "Ohmegawd");
        internalHelper.add(OhmegaKeyMappings.CATEGORY_ACCESSORY_SLOTS, "Ohmegawd - Kit-cat Slotz");
        internalHelper.add(OhmegaKeyMappings.EDIT_MAGNETICS, "Kit-cat Box Pokinz Fridj");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_DOWN, "Kit-cat Box Pokinz Nudge Less Dis Way");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_LEFT, "Kit-cat Box Pokinz Nudge Less Dat Way");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_RIGHT, "Kit-cat Box Pokinz Nudge More Dat Way");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_UP, "Kit-cat Box Pokinz Nudge More Dis Way");
        internalHelper.add(OhmegaKeyMappings.EDIT_REDO, "Kit-cat Box Pokinz Repoke");
        internalHelper.add(OhmegaKeyMappings.EDIT_SHOW_LINES, "Kit-cat Box Pokinz Show Stringz");
        internalHelper.add(OhmegaKeyMappings.EDIT_UNDO, "Kit-cat Box Pokinz Unpoke");
        internalHelper.add(OhmegaKeyMappings.OPEN_ACCESSORY_INVENTORY, "Yiss/Naw Kit-cat Box");
        internalHelper.add(OhmegaKeyMappings.OPEN_EDIT_UI, "Yiss/Naw Kit-cat Box Pokinz");

        // Toast
        internalHelper.addToast(KEY_TOAST_TRANSLATION_TITLE, "Ohmegawd tranzlatingz");
        internalHelper.addToast(KEY_TOAST_TRANSLATION_MESSAGE, "Fink abowt tranzlatingz Ohmegawd on Crowdinz frew teh Ohmegawd setinz meneow");

        // Widget
        builder.add(CrowdinButton.TRANSLATION_KEY, "Crowdinz");
        builder.add(FlipEntityButton.TRANSLATION_KEY, "Flip Cat");
        builder.add(ToggleExtensionButton.TRANSLATION_KEY, "Togl Kit-cat Box");
        builder.add(ToggleVisibilityButton.TRANSLATION_KEY, "Togl Yiss See No See");

        // Misc
        builder.add(KEY_NAME, "Ohmegawd");
        builder.add(KEY_ACCESSORY_EXTENSION, "Kit-cat Box");
    }
}
