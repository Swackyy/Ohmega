package net.novatores.ohmega.fabric.api.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked just prior to iterating over the worn accessories for accessory rendering
 */
@FunctionalInterface
public interface AccessoryLayerSubmitEvent {
    @NonNull Event<@NonNull AccessoryLayerSubmitEvent> EVENT = EventFactory.createArrayBacked(AccessoryLayerSubmitEvent.class,
        listeners -> (state, stack) -> {
            for (@NonNull AccessoryLayerSubmitEvent listener : listeners) {
                if (listener.process(state, stack)) {
                    return true;
                }
            }

            return false;
        }
    );

    /**
     * Event callback
     * @param state entity's render state
     * @param stack render pose stack, wrap any rendering with {@link PoseStack#pushPose()} and {@link PoseStack#popPose()}
     * @return {@code true} to cancel any rendering of the accessory layer (outside what you may do yourself with this event),
     * {@code false} to allow it to continue normally
     */
    boolean process(@NonNull LivingEntityRenderState state, @NonNull PoseStack stack);
}
