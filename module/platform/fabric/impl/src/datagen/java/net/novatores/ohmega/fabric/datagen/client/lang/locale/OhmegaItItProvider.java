package net.novatores.ohmega.fabric.datagen.client.lang.locale;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.init.OhmegaItems;
import net.novatores.ohmega.api.datagen.client.OhmegaLangHelper;
import net.novatores.ohmega.fabric.datagen.client.lang.InternalLangHelper;
import net.novatores.ohmega.fabric.datagen.client.lang.OhmegaLangProvider;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

@SuppressWarnings("SpellCheckingInspection")
public final class OhmegaItItProvider extends OhmegaLangProvider {
    public OhmegaItItProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, "it_it", lookup);
    }

    @Override
    public void generateTranslations(HolderLookup.@NonNull Provider lookup, @NonNull TranslationBuilder builder) {
        OhmegaLangHelper helper = new OhmegaLangHelper(builder::add, Ohmega.MODID);
        InternalLangHelper internalHelper = new InternalLangHelper(builder);

        // Datapack
        internalHelper.addDataPackDescription(Ohmega.MODID, "Risorse Mod per Ohmega");

        // Item
        helper.addKeyboundItem(OhmegaItems.getAngelRing(),
                "Anello Dell'Angelo",
                "Consente a chi lo indossa di volare",
                "Premi %s per attivare o disattivare il volo");

        // Accessory type
        builder.add(KEY_ACCESSORY_TYPE, "Tipo Di Accessori: %s");
        //helper.addType(KEY_ACCESSORY_TYPE_NONE, "");
        helper.addType(KEY_ACCESSORY_TYPE_GENERIC, "Generico");
        helper.addType(KEY_ACCESSORY_TYPE_NORMAL, "Normale");
        helper.addType(KEY_ACCESSORY_TYPE_UTILITY, "Utilità");
        helper.addType(KEY_ACCESSORY_TYPE_SPECIAL, "Speciale");

        // Key-binds (type binds handled in OhmegaLangHelper)
        builder.add(KEY_BIND_ACCESSORY_TYPE, "%s %s");
        internalHelper.add(OhmegaKeyMappings.CATEGORY_MAIN, "Ohmega");
        internalHelper.add(OhmegaKeyMappings.OPEN_ACCESSORY_INVENTORY, "Apri/Chiudi Inventario Accessori");

        // Config
        internalHelper.addConfigTitle("Configurazione Ohmega");

        // Client config
        internalHelper.addConfigSection(KEY_CONFIG_SECTION_CLIENT, "Client Ohmega", "Configurazione Client Ohmega");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.COMPATIBILITY_MODE_KEY,
                "Modalità Compatibilità",
                "Disabilita alcune funzioni utili ma per lo più invisibili che possono migliorare la compatibilità delle mod in rari casi");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.TOGGLE_EXTENSION_BUTTON_STYLE_KEY,
                "Stile Pulsanti",
                """
                        Stile del pulsante dell'inventario accessori
                        DEFAULT: Lo stile di default dei pulsanti Ohmega
                        LEGACY: Uno stile ispirato alla Curios/Baubles che renderizza il pulsante accanto al modello del giocatore nell'inventario
                        TAG: Un piccolo pulsante simile ad un tag che appare appena fuori dall'angolo superiore dell'inventario
                        HIDDEN: Non mostrerà alcun pulsante, si utilizzi il tasto dedicato invece per aprire l'inventario accessori""");
        /*internalHelper.addConfigOption(
                OhmegaClientConfig.Service.FILL_DIRECTION_KEY,
                "Lato Dell'Inventario",
                "Il lato dell'inventario nel quale l'inventario accessori sarà posizionato");*/
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.SHOW_HOVER_TOOLTIP_KEY,
                "Mostra suggerimento quando passa il cursore del mouse",
                "Se vero, verrà visualizzato un suggerimento del tipo di index di accessori quando si passa sopra col mouse");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_COLUMNS_KEY,
                "Numero Di Colonne Massime",
                "Numero di colonne massime da renderizzare");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_ROWS,
                "Slot Massimi Per Colonna",
                """
                        La quantità massima di index per colonna
                        Se superata, verrà creata una nuova colonna se non supera "maxColumns\"""");
        internalHelper.addConfigOption(
                OhmegaClientConfig.Service.MAX_RENDERED_ROWS,
                "Slot Massimi Renderizzabili Per Colonna",
                "La quantità massima di index da renderizzare per colonna");

        // Server config
        internalHelper.addConfigSection(KEY_CONFIG_SECTION_SERVER, "Server Ohmega", "Configurazione Server Ohmega");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.DEFAULT_SLOT_TYPES_KEY,
                "Tipi Di Slot",
                "Definisce i tipi e il numero di index nell'inventario accessori");
        internalHelper.addConfigButton(OhmegaServerConfig.Service.DEFAULT_SLOT_TYPES_KEY, "Modifica");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.KEYBOUND_SLOT_TYPES_KEY,
                "Associazione Tasti Tipi Di Slot",
                "Definisce i tipi di accessori che possono essere associati ad un tasto");
        internalHelper.addConfigButton(OhmegaServerConfig.Service.KEYBOUND_SLOT_TYPES_KEY, "Modifica");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.KEEP_ACCESSORIES_BEHAVIOUR_KEY,
                "Mantieni Comportamento Accessori",
                """
                        Definisce come il drop degli accessori, in caso di morte del giocatore
                        DEFAULT: Utilizza la gamerule "keepInventory" vanilla
                        ALWAYS_ON: Non si perderanno mai gli accessori alla morte del giocatore
                        ALWAYS_OFF: Si perderanno sempre gli accessori alla morte del giocatore""");
        internalHelper.addConfigOption(
                OhmegaServerConfig.Service.DISABLE_ACCESSORY_TYPES_KEY,
                "Disabilita i Tipi D'Accessorio",
                "Se vero, nessun tipo di accessorio sarà usato, e saranno tutti sovrascritti da \"ohmega:generic\"");
    }
}
