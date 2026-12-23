package net.novatores.ohmega.api.client.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import org.jspecify.annotations.NonNull;

/**
 * The accessory rendering interface, for rendering accessories on entities
 */
public interface IAccessoryRenderer {
    /**
     * Submit an accessory for rendering
     * @param context {@link AccessoryRenderContext} containing contextual fields and helper methods to use in your rendering
     */
    void submit(@NonNull AccessoryRenderContext context);

    @FunctionalInterface
    interface Factory {
        @NonNull IAccessoryRenderer construct(EntityRendererProvider.@NonNull Context context);
    }
}
