package net.novatores.ohmega.forge.api.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraftforge.eventbus.api.bus.CancellableEventBus;
import net.minecraftforge.eventbus.api.event.RecordEvent;
import net.minecraftforge.eventbus.api.event.characteristic.Cancellable;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked just prior to iterating over the worn accessories for accessory rendering
 * @param state entity's render state
 * @param stack render pose stack, wrap any rendering with {@link PoseStack#pushPose()} and {@link PoseStack#popPose()}
 */
public record AccessoryLayerSubmitEvent(@NonNull LivingEntityRenderState state, @NonNull PoseStack stack) implements RecordEvent, Cancellable {
    public static final @NonNull CancellableEventBus<@NonNull AccessoryLayerSubmitEvent> BUS = CancellableEventBus.create(AccessoryLayerSubmitEvent.class);

    @ApiStatus.Internal
    public AccessoryLayerSubmitEvent {}
}
