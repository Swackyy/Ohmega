package net.novatores.ohmega.fabric.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.novatores.ohmega.fabric.datagen.client.OhmegaModelProvider;
import net.novatores.ohmega.fabric.datagen.client.OhmegaSplashProvider;
import net.novatores.ohmega.fabric.datagen.client.lang.locale.OhmegaEnPtProvider;
import net.novatores.ohmega.fabric.datagen.client.lang.locale.OhmegaEnUsProvider;
import net.novatores.ohmega.fabric.datagen.client.lang.locale.OhmegaEsEsProvider;
import net.novatores.ohmega.fabric.datagen.client.lang.locale.OhmegaItItProvider;
import net.novatores.ohmega.fabric.datagen.client.lang.locale.OhmegaLolUsProvider;
import net.novatores.ohmega.fabric.datagen.client.lang.locale.OhmegaNlNlProvider;
import net.novatores.ohmega.fabric.datagen.client.lang.locale.OhmegaRuRuProvider;
import net.novatores.ohmega.fabric.datagen.client.lang.locale.OhmegaUkUaProvider;
import net.novatores.ohmega.fabric.datagen.server.OhmegaAccessoryTypeProvider;
import net.novatores.ohmega.fabric.datagen.server.OhmegaTagProvider;
import org.jspecify.annotations.NonNull;

public final class OhmegaDataGenerationMain implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(@NonNull FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();

        // Client
        // Language locales
        pack.addProvider(OhmegaEnPtProvider::new);
        pack.addProvider(OhmegaEnUsProvider::new);
        pack.addProvider(OhmegaEsEsProvider::new);
        pack.addProvider(OhmegaItItProvider::new);
        pack.addProvider(OhmegaLolUsProvider::new);
        pack.addProvider(OhmegaNlNlProvider::new);
        pack.addProvider(OhmegaRuRuProvider::new);
        pack.addProvider(OhmegaUkUaProvider::new);
        // Item models
        pack.addProvider(OhmegaModelProvider::new);
        // Splashes
        pack.addProvider(OhmegaSplashProvider::new);

        // Server
        pack.addProvider((FabricDataGenerator.Pack.Factory<OhmegaAccessoryTypeProvider>) OhmegaAccessoryTypeProvider::new);
        pack.addProvider(OhmegaTagProvider::new);
    }
}
