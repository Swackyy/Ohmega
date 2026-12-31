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
import net.novatores.ohmega.common.command.node.base.AbstractItemCommand;
import net.novatores.ohmega.fabric.datagen.client.lang.InternalLangHelper;
import net.novatores.ohmega.fabric.datagen.client.lang.OhmegaLangProvider;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

@SuppressWarnings("UnnecessaryUnicodeEscape")
public final class OhmegaUkUaProvider extends OhmegaLangProvider {
    private static final String SURVIVAL_INVENTORY = "інвентар виживання";
    private static final String CREATIVE_INVENTORY = "інвентар творчости";
    private static final String X_COORDINATE = "dat way";
    private static final String Y_COORDINATE = "dis way";
    private static final String EXTENSION_DESCRIPTION_TEMPLATE = """
            %s-координата розширення аксесуара в меню %s відносно основного сегмента поточного екрана""";
    private static final String TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE = """
            %s-координата кнопки розширення в меню %s при використанні стилю кнопки «%s», відносно основного сегмента поточного екрана""";
    private static final String FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE = """
            %s-координата кнопки зміни сутности в меню %s відносно головного сегмента поточного екрана""";

    public OhmegaUkUaProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, "uk_ua", lookup);
    }

    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider lookup, @NonNull TranslationBuilder builder) {
        OhmegaLangHelper helper = new OhmegaLangHelper(builder::add, Ohmega.MODID);
        InternalLangHelper internalHelper = new InternalLangHelper(builder);

        // Accessory type
        builder.add(KEY_ACCESSORY_TYPE, "Тип аксесуара: %s");
        helper.addType(KEY_ACCESSORY_TYPE_NONE, "Жоден");
        helper.addType(KEY_ACCESSORY_TYPE_GENERIC, "Загальний");
        helper.addType(KEY_ACCESSORY_TYPE_NORMAL, "Звичайний");
        helper.addType(KEY_ACCESSORY_TYPE_UTILITY, "Приладдя");
        helper.addType(KEY_ACCESSORY_TYPE_SPECIAL, "Спеціальний");

        // Advancements
        //builder.add(KEY_ADVANCEMENT_SLOT_REWARDS, "Grants the following accessory slots: %s");

        // Commands
        // Misc
        builder.add(CommandUtils.CONTEXT_HOVER, "(наведення)");
        builder.add(CommandUtils.EXCEPTION_ARGUMENT_LIVING, "Для цього аргументу можна вказати лише живі сутності, однак наданий селектор уключає неживих сутностей");
        builder.add(CommandUtils.EXCEPTION_BOUNDS_ARGUMENT, "Аргумент «%s» зі значенням %s виходить за межі допустимого діапазону, має бути більшим або рівним аргументу «%s»");
        builder.add(CommandUtils.EXCEPTION_BOUNDS_SLOTS, "Аргумент «%s» зі значенням %s виходить за межі допустимого діапазону, він має бути меншим або рівним кількости слотів для аксесуарів %s");
        // Exceptions
        builder.add(AccessoryTypeArgument.EXCEPTION_UNKNOWN_TYPE_KEY, "Невідомий тип аксесуара: «%s»");
        builder.add(AccessoryTypeArgument.EXCEPTION_UNSPECIFIABLE_TYPE_KEY, "Тип аксесуара «%s» позначено як невизначений, і цей аргумент приймає лише визначені типи");
        // Nodes
        // Clear
        builder.add(ClearCommand.ROOT_EXCEPTION_MULTIPLE, "В інвентарі аксесуарів %s сутностей не знайдено відповідних предметів");
        builder.add(ClearCommand.ROOT_EXCEPTION_SINGLE, "В інвентарі аксесуарів %s не знайдено відповідних предметів");
        builder.add(ClearCommand.ROOT_FEEDBACK_MULTIPLE, "Вилучено %s предметів з інвентарю аксесуарів %s сутностей");
        builder.add(ClearCommand.ROOT_FEEDBACK_SINGLE, "Вилучено %s предметів з інвентарю аксесуарів %s");
        //helper.addServerHelpNode(ClearCommand.ELEMENT_ROOT, "Clears items from entities' accessory inventories");
        // Debug
        //builder.add(DataCommand.ROOT_FEEDBACK, "Entity %s has the following attached accessory data: %s");
        //builder.add(DataCommand.ROOT_FEEDBACK_INDEX, "Entity %s has the following attached accessory data in index %s: %s");
        //helper.addCommonHelpNode(AbstractDebugCommand.ELEMENT_ROOT, "Displays crucial information useful in debugging the mod");
        // Extensions
        builder.add(ExtensionsCommand.ROOT_FEEDBACK, "Ohmega розпізнає такі розширення аксесуарів %s: %s");
        //helper.addClientHelpNode(ExtensionsCommand.ELEMENT_ROOT, "Displays the accessory extension types that Ohmega is aware of");
        // Help
        //helper.addClientHelpNode(AbstractHelpCommand.ELEMENT_ROOT, "Displays a summary on command nodes following '/ohmegac'");
        //helper.addServerHelpNode(AbstractHelpCommand.ELEMENT_ROOT, "Displays a summary on command nodes following '/ohmega'");
        // Info
        builder.add(InfoCommand.CROWDIN_FEEDBACK, "Подумайте про переклад Ohmega на Crowdin, натиснувши по цьому повідомленні!");
        builder.add(InfoCommand.DISCORD_FEEDBACK, "Якщо вам потрібна допомога з API або ви хочете надіслати відгук, натисніть по цьому повідомленні, щоб приєднатися до сервера Discord Ohmega");
        builder.add(InfoCommand.REPORT_FEEDBACK, "Дякуємо за використання Ohmega, якщо ви хочете звітувати помилку, натисніть по цьому повідомленні, щоб відкрити наш засіб відстеження проблем");
        builder.add(InfoCommand.WIKI_FEEDBACK, "Хочете створити мод за допомогою Ohmega? Натисніть по цьому повідомленні, щоб відкрити вікі Ohmega, щоб дізнатися, як");
        //helper.addClientHelpNode(InfoCommand.ELEMENT_ROOT, "Displays information about the mod -- the Discord server invite, where to report issues, etc.");
        // Item
        builder.add(ItemCommand.ARGUMENT_INDEX_EXCEPTION, "Індекс %s виходить за межі допустимого діапазону! Має бути меншим за %s");
        builder.add(ItemCommand.GET_FEEDBACK, "Сутність %s має %s в індексі %s свого інвентарю аксесуарів");
        builder.add(ItemCommand.SET_FEEDBACK_MULTIPLE, "Установлено стіс в індексі %s інвентарю аксесуарів %s сутностей на %s %s");
        builder.add(ItemCommand.SET_FEEDBACK_SINGLE, "Установлено стіс в індексі %s інвентарю %s на %s %s");
        builder.add(AbstractItemCommand.TYPE_FEEDBACK, "Предмет «%s» має усталений тип аксесуара «%s»");
        //helper.addCommonHelpNode(AbstractItemCommand.ELEMENT_ROOT, "Allows for getting or setting items in entities' accessory inventories");
        // Items
        builder.add(ItemsCommand.ROOT_FEEDBACK, "%s має такі предмети у своєму інвентарі аксесуарів: %s");
        builder.add(ItemsCommand.ROOT_FEEDBACK_EMPTY, "%s не має предметів у своєму інвентарі аксесуарів");
        //helper.addServerHelpNode(ItemsCommand.ELEMENT_ROOT, "Displays items in an entity's accessory inventory");
        // Slots
        builder.add(SlotsCommand.ADD_FEEDBACK_MULTIPLE, "Додано %s слотів для аксесуарів типу «%s» до інвентарів аксесуарів %s сутностей");
        builder.add(SlotsCommand.ADD_FEEDBACK_SINGLE, "Додано %s слотів для аксесуарів типу «%s» до інвентарю аксесуарів %s");
        builder.add(SlotsCommand.CLEAR_EXCEPTION_MULTIPLE, "У %s сутностей не знайдено слотів для аксесуарів");
        builder.add(SlotsCommand.CLEAR_EXCEPTION_SINGLE, "У %s не знайдено слотів для аксесуарів");
        builder.add(SlotsCommand.CLEAR_FEEDBACK_MULTIPLE, "Видалено %s слотів для аксесуарів у %s сутностей");
        builder.add(SlotsCommand.CLEAR_FEEDBACK_SINGLE, "идалено %s слотів для аксесуарів у %s");
        builder.add(SlotsCommand.DEFAULT_FEEDBACK_MULTIPLE, "Установлено слоти для аксесуарів %s сутностей на усталені");
        builder.add(SlotsCommand.DEFAULT_FEEDBACK_SINGLE, "Установлено слоти для аксесуарів %s на усталені");
        builder.add(SlotsCommand.GET_FEEDBACK_RANGED, "%s має %s слотів для аксесуарів із такими типами: %s");
        builder.add(SlotsCommand.GET_FEEDBACK, "Слот з індексом %s в інвентарі аксесуарів %s має тип «%s»");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_MULTIPLE, "Слоти для аксесуарів %s успадковано для %s сутностей");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_RANGED_MULTIPLE, "Слоти для аксесуарів %s успадковано для %s сутностей для індексування %s до %s");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_RANGED_SINGLE, "Слоти для аксесуарів %s успадковано для %s для індексування %s до %s");
        builder.add(SlotsCommand.INHERIT_FEEDBACK_SINGLE, "Слоти для аксесуарів %s успадковано для %s");
        builder.add(SlotsCommand.INSERT_FEEDBACK_MULTIPLE, "Додано %s слотів для аксесуарів типу «%s» за індексом %s в інвентарі аксесуарів %s сутностей");
        builder.add(SlotsCommand.INSERT_FEEDBACK_SINGLE, "Додано %s слотів для аксесуарів типу «%s» за індексом %s в інвентарі аксесуарів %s");
        builder.add(SlotsCommand.REMOVE_FEEDBACK_MULTIPLE, "Видалено %s слотів для аксесуарів у %s сутностей");
        builder.add(SlotsCommand.REMOVE_FEEDBACK_SINGLE, "Видалено %s слотів для аксесуарів у %s");
        builder.add(SlotsCommand.SET_FEEDBACK_MULTIPLE, "Установлено слот для аксесуарів з індексом %s в інвентарях аксесуарів %s сутностей тип «%s»");
        builder.add(SlotsCommand.SET_FEEDBACK_RANGED_MULTIPLE, "Установлено слоти для аксесуарів з індексами %s на %s в інвентарях аксесуарів %s сутностей тип «%s»");
        builder.add(SlotsCommand.SET_FEEDBACK_RANGED_SINGLE, "Установлено слот для аксесуарів з індексами %s на %s в інвентарях аксесуарів %s тип «%s»");
        builder.add(SlotsCommand.SET_FEEDBACK_SINGLE, "Установлено слот для аксесуарів з індексом %s в інвентарі аксесуарів %s для типу «%s»");
        builder.add(SlotsCommand.TRACKING_FEEDBACK_DEFAULT, "%s відстежує усталені слоти для аксесуарів");
        builder.add(SlotsCommand.TRACKING_FEEDBACK_NONE, "%s не відстежує будь-які інші слоти для аксесуарів");
        builder.add(SlotsCommand.UNTRACK_FEEDBACK_MULTIPLE, "Не відстежуються слоти для аксесуарів %s сутностей");
        builder.add(SlotsCommand.UNTRACK_FEEDBACK_SINGLE, "Не відстежуються слоти для аксесуарів %s");
        //helper.addServerHelpNode(SlotsCommand.ELEMENT_ROOT, "Perform operations or query many things associated with entities' accessory slots");
        // Type
        builder.add(TypesCommand.LIST_FEEDBACK, "У цьому світі розпізнано %s типів аксесуарів: %s");
        builder.add(TypesCommand.QUERY_FEEDBACK, "Тип аксесуара «%s» має такі властивості: %s");
        //helper.addCommonHelpNode(TypesCommand.ELEMENT_ROOT, "Query information on the accessory types known to Ohmega");

        // Config
        internalHelper.addConfigTitle("Налаштування Ohmega");

        // Client
        internalHelper.addConfigSection(KEY_CONFIG_SECTION_CLIENT, "Клієнт Ohmega", "Клієнтські налаштування Ohmega");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.COMPATIBILITY_MODE_KEY,
                "Режим сумісности",
                """
                        Вимикає деякі корисні, але здебільшого непомітні функції, які можуть покращити сумісність модів у рідкісних випадках""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SHOW_TRANSLATION_TOAST_KEY,
                "Показати спливне повідомлення перекладу",
                """
                        Якщо ввімкнено, буде показано спливне повідомлення з посиланням на переклади Ohmega на Crowdin при приєднанні до світу.
                        Це автоматично вимикається після першого спливного вікна, тому воно показується лише один раз""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.TOGGLE_EXTENSION_BUTTON_STYLE_KEY,
                "Перемкнути стиль кнопки розширення",
                """
                        Стиль кнопки розширення для аксесуарів
                        DEFAULT: Стандартний стиль кнопки Ohmega
                        LEGACY: Кнопка в стилі Curios/Baubles, що показуються поруч із моделлю гравця в інвентарі
                        TAG_LEFT: Маленька кнопка у вигляді ярлика, що з’являється біля верхнього лівого кута інвентарю
                        TAG_RIGHT: Маленька кнопка у вигляді ярлика, що з’являється біля верхнього правого кута інвентарю
                        HIDDEN: Не показується, для відкриття розширення аксесуарів використовуйте призначену клавішу""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.ACCESSORY_EXTENSION_ID_KEY,
                "ID розширення аксесуара",
                """
                        Тип розширення аксесуара для використання, інші моди можуть реєструвати спеціальні розширення аксесуарів, які можна вибрати тут""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.FILL_DIRECTION_KEY,
                "Напрямок заповнення",
                """
                        Напрямок, у якому будуть заповнюватися слоти для аксесуарів""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_COLUMNS_KEY,
                "Макс. стовпців",
                """
                        Максимальна кількість стовпців для промальовування""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_ROWS,
                "Макс. слотів для стовпців",
                """
                        Максимальна кількість слотів на стовпець.
                        Якщо перевищено, буде створено новий стовпець, якщо він не перевищує «maxColumns»""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_RENDERED_ROWS,
                "Макс. слотів для промальовування стовпців",
                """
                        Максимальна кількість слотів для промальовування в стовпцю""");
        /*internalHelper.addConfigOption(OhmegaClientConfig.Service.SCROLLBAR_SIDE,
                "...",
                """
                        ...""");*/
        /*internalHelper.addConfigOption(OhmegaClientConfig.Service.ALWAYS_RENDER_SCROLLBAR,
                "..",
                """
                        ...""");*/
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SHOW_HOVER_TOOLTIP_KEY,
                "Показати спливну підказку наведення",
                """
                        Якщо ввімкнено, буде видно спливну підказку типу слота для аксесуарів, коли на нього наведено курсор""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.RENDER_ACCESSORIES_KEY,
                "Промальовування аксесуарів",
                """
                        Глобальний параметр промальовування аксесуарів. Якщо ввімкнено, промальовуватиме аксесуари на сутностях, коли це доречно, або не промальовуватиме їх зовсім, якщо вимкнено""");
        // Edit UI
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_EDIT_UI,
                "Редагувати інтерфейс",
                """
                        Містить певні значення налаштування, що стосуються редагування інтерфейсу""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_EDIT_UI, "Редагувати");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.BACKGROUND_ALPHA_KEY,
                "Прозорість тла",
                """
                        Значення прозорости для тла інтерфейсу редагування""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAGNETICS_STRENGTH_KEY,
                "Сила магнетизму",
                """
                        Максимальна відстань у пікселях, у межах якої магнітні лінії враховуються для захоплення""");
        // Positions
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_TOGGLE_EXTENSION_BUTTON,
                "Перемкнути кнопку розширення",
                """
                        Містить позиції для перемикання кнопки розширення""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_TOGGLE_EXTENSION_BUTTON, "Редагувати");
        // Survival
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_POSITIONS,
                "Позиція",
                """
                        Керує розташуванням певних елементів Ohmega на різних екранах""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_POSITIONS, "Редагувати");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_SURVIVAL,
                "Інвентар виживання",
                """
                        Містить позиції для інвентарю виживання""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_SURVIVAL, "Редагувати");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_EXTENSION_X_KEY,
                "Розширення X",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_EXTENSION_Y_KEY,
                "Розширення Y",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_DEFAULT_X_KEY,
                "Перемкнути усталене розширення X кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_DEFAULT_Y_KEY,
                "Перемкнути усталене розширення Y кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_LEGACY_X_KEY,
                "Перемкнути старе розширення X кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_LEGACY_Y_KEY,
                "Перемкнути старе розширення Y кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_X_KEY,
                "Перемкнути лівий теґ розширення X кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_Y_KEY,
                "Перемкнути лівий теґ розширення Y кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_X_KEY,
                "Перемкнути правий теґ розширення X кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_Y_KEY,
                "Перемкнути правий теґ розширення Y кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_FLIP_ENTITY_BUTTON_X_KEY,
                "Змінити X кнопки сутности",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, SURVIVAL_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SURVIVAL_FLIP_ENTITY_BUTTON_Y_KEY,
                "Змінити Y кнопки сутности",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, SURVIVAL_INVENTORY));
        // Creative
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SECTION_CREATIVE,
                "Інвентар творчости",
                """
                        Містить позицію для інвентарю творчости""");
        internalHelper.addConfigButton(OhmegaClientConfig.Service.SECTION_CREATIVE, "Редагувати");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_EXTENSION_X_KEY,
                "Розширення X",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_EXTENSION_Y_KEY,
                "Розширення Y",
                createPositionDescription(EXTENSION_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_DEFAULT_X_KEY,
                "Перемкнути усталене розширення X кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_DEFAULT_Y_KEY,
                "Перемкнути усталене розширення Y кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.DEFAULT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_LEGACY_X_KEY,
                "Перемкнути старе розширення X кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_LEGACY_Y_KEY,
                "Перемкнути старе розширення Y кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.LEGACY.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_X_KEY,
                "Перемкнути лівий теґ розширення X кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_LEFT_Y_KEY,
                "Перемкнути лівий теґ розширення Y кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_LEFT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_X_KEY,
                "Перемкнути правий теґ розширення X кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_TOGGLE_EXTENSION_BUTTON_TAG_RIGHT_Y_KEY,
                "Перемкнути правий теґ розширення Y кнопки",
                createPositionDescription(TOGGLE_EXTENSION_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY, ButtonStyle.TAG_RIGHT.name));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_FLIP_ENTITY_BUTTON_X_KEY,
                "Змінити X кнопки сутности",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, X_COORDINATE, CREATIVE_INVENTORY));
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.CREATIVE_FLIP_ENTITY_BUTTON_Y_KEY,
                "Змінити Y кнопки сутности",
                createPositionDescription(FLIP_ENTITY_BUTTON_DESCRIPTION_TEMPLATE, Y_COORDINATE, CREATIVE_INVENTORY));

        // Server
        internalHelper.addConfigSection(KEY_CONFIG_SECTION_SERVER, "Сервер Ohmega", "Серверні налаштування Ohmega");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.DEFAULT_SLOT_TYPES_KEY,
                "Усталені типи слотів",
                """
                        Визначає типи та кількість слотів, що використовуються усталено для інвентарю аксесуарів""");
        internalHelper.addConfigButton(OhmegaServerConfig.Service.DEFAULT_SLOT_TYPES_KEY, "Редагувати");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.SHRINK_DEFAULT_SLOT_TYPES_KEY,
                "Зменшити усталені типи слотів",
                """
                        Якщо ввімкнено, усталені типи слотів автоматично скорочуватимуться відповідно до типів зареєстрованих предметів.
                        Це означає, що якщо певний тип аксесуара існує, але жоден предмет не має відповідного теґу, усі екземпляри цього типу будуть видалені зі списку усталених слотів""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.KEYBOUND_SLOT_TYPES_KEY,
                "Типи слотів, прив’язані до клавіш",
                """
                        Керує типами аксесуарів, які можна прив'язати до клавіші""");
        internalHelper.addConfigButton(OhmegaServerConfig.Service.KEYBOUND_SLOT_TYPES_KEY, "Редагувати");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.KEEP_ACCESSORIES_BEHAVIOUR_KEY,
                "Зберігати поведінку аксесуарів",
                """
                        Керує тим, як упоратися зі смертю гравця з точки зору викидання аксесуарів.
                        DEFAULT: використовує стандартне ігрове правило «keepInventory».
                        ALWAYS_ON: ніколи не викидає аксесуари після смерти.
                        ALWAYS_OFF: завжди викидає аксесуари після смерти""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.DISABLE_ACCESSORY_TYPES_KEY,
                "Вимкнути типи аксесуарів",
                """
                        Якщо ввімкнено, фактично жодні типи аксесуарів не використовуватимуться, і всі вони будуть перевизначені, змінюючи їх усі на «ohmega:generic»""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.ALLOW_HIDE_ACCESSORIES_KEY,
                "Дозволити приховування аксесуарів",
                """
                        Завадить гравцям перемикати видимість своїх аксесуарів, якщо вимкнено, щоб вони завжди промальовувалися""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.INJECT_VANILLA_CLEAR_KEY,
                "Додати до стандартного очищення",
                """
                        Додає операцію очищення аксесуарів до стандартного коду очищення""");

        // ConfigurationScreen Forge port UI translations
        // Titles
        internalHelper.addConfigPort("title", "Налаштування %s");
        internalHelper.addConfigPortTitle("client", "Налаштування клієнта %s");
        internalHelper.addConfigPortTitle("server", "Налаштування сервера %s");
        internalHelper.addConfigPortTitle("common", "Загальні налаштування %s");
        // Types
        internalHelper.addConfigPortType("client", "Налаштування клієнта");
        internalHelper.addConfigPortType("server", "Налаштування сервера");
        internalHelper.addConfigPortType("common", "Загальні налаштування");
        // Misc
        internalHelper.addConfigPort("notonline", "Налаштування тут визначаються сервером і не можуть бути змінені доки ви в мережі.");
        internalHelper.addConfigPort("notlan", "Налаштування тут не можуть бути змінені, поки ваша гра відкрита для локальної мережі. Будь ласка, поверніться до головного меню і зайдіть у світ ще раз.");
        internalHelper.addConfigPort("notloaded", "Налаштування тут доступні після завантаження світу.");
        internalHelper.addConfigPort("unsupportedelement", "Це значення не можна змінити в інтерфейсі. Будь ласка, зв’яжіться з автором мода про надання користувацького інтерфейсу для нього.");
        internalHelper.addConfigPort("longstring", "Це значення задовге для зміни в інтерфейсі. Будь ласка, змініть його у файлі налаштувань.");
        internalHelper.addConfigPort("section", "%s…");
        internalHelper.addConfigPort("sectiontext", "Змінити");
        internalHelper.addConfigPort("breadcrumb.order", "%1$s %2$s %3$s");
        internalHelper.addConfigPort("breadcrumb.separator", ">");
        internalHelper.addConfigPort("listelement", "%s:");
        internalHelper.addConfigPort("undo", "Скасувати");
        internalHelper.addConfigPort("undo.tooltip", "Повертає зміни тільки на цьому екрані.");
        internalHelper.addConfigPort("reset", "Скинути");
        internalHelper.addConfigPort("reset.tooltip", "Повертає все на цьому екрані до усталених значень.");
        internalHelper.addConfigPort("newlistelement", "+");
        internalHelper.addConfigPort("listelementup", "\u23f6");
        internalHelper.addConfigPort("listelementdown", "\u23f7");
        internalHelper.addConfigPort("listelementremove", "\u274c");
        internalHelper.addConfigPort("rangetooltip", "Діапазон: %s");
        internalHelper.addConfigPort("filenametooltip", "Файл: \"%s\"");
        internalHelper.addConfigPort("common", "Загальні параметри");
        internalHelper.addConfigPort("client", "Параметри клієнта");
        internalHelper.addConfigPort("server", "Параметри сервера");
        internalHelper.addConfigPort("restart.game.title", "Minecraft потрібно перезавантажити");
        internalHelper.addConfigPort("restart.game.text", "Один чи кілька параметри налаштувань, які були змінені, набудуть чинности лише після запуску гри.");
        internalHelper.addConfigPort("restart.server.title", "У світ потрібно повторно зайти");
        internalHelper.addConfigPort("restart.server.text", "Один чи кілька параметрів налаштувань, які були змінені, набудуть чинности лише після перезавантаження світу.");
        internalHelper.addConfigPort("restart.return", "Ігнорувати");
        internalHelper.addConfigPort("restart.return.tooltip", "Зміни не матимуть ніякого ефекту, поки ви не перезавантажите!");


        // Datapack
        internalHelper.addDataPackDescription(Ohmega.MODID, "Ресурси мода для Ohmega");
        internalHelper.addDataPackDescription(OhmegaClient.PACK_DARK_ID, "Пакет темної теми для Ohmega");

        // Item
        helper.addKeyboundItem(OhmegaItems.getAngelRing(),
                "Ангельське кільце",
                "Надає носію політ",
                "Натисніть %s, щоб літати");
        builder.add(KEY_ITEM_MODIFIERS_ACCESSORY_ACTIVE, "Коли діє:");

        // Key-binds (type binds handled in OhmegaLangHelper)
        builder.add(KEY_BIND_ACCESSORY_TYPE, "%s %s");
        internalHelper.add(OhmegaKeyMappings.CATEGORY_MAIN, "Ohmega");
        internalHelper.add(OhmegaKeyMappings.CATEGORY_ACCESSORY_SLOTS, "Ohmega — Типи аксесуарів");
        internalHelper.add(OhmegaKeyMappings.EDIT_MAGNETICS, "Редагувати інтерфейс Magnetics");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_DOWN, "Змістити вниз");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_LEFT, "Змістити вліво");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_RIGHT, "Змістити вправо");
        internalHelper.add(OhmegaKeyMappings.EDIT_NUDGE_UP, "Змістити вгору");
        internalHelper.add(OhmegaKeyMappings.EDIT_REDO, "Повторити");
        internalHelper.add(OhmegaKeyMappings.EDIT_SHOW_LINES, "Показати лінії відстані");
        internalHelper.add(OhmegaKeyMappings.EDIT_UNDO, "Скасувати");
        internalHelper.add(OhmegaKeyMappings.OPEN_ACCESSORY_INVENTORY, "Відкрити інвентар аксесуарів");
        internalHelper.add(OhmegaKeyMappings.OPEN_EDIT_UI, "Відкрити інтерфейс розширення");

        // Toast
        internalHelper.addToast(KEY_TOAST_TRANSLATION_TITLE, "Перекладіть Ohmega");
        internalHelper.addToast(KEY_TOAST_TRANSLATION_MESSAGE, "Розгляньте можливість перекладу Ohmega на Crowdin через меню налаштувань");

        // Widget
        builder.add(CrowdinButton.TRANSLATION_KEY, "Crowdin");
        builder.add(FlipEntityButton.TRANSLATION_KEY, "Змінити сутність");
        builder.add(ToggleExtensionButton.TRANSLATION_KEY, "Перемкнути розширення");
        builder.add(ToggleVisibilityButton.TRANSLATION_KEY, "Перемкнути видимість");

        // Misc
        builder.add(KEY_NAME, "Ohmega");
    }
}
