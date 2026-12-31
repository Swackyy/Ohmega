package net.novatores.ohmega.neoforge.api.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.ICancellableEvent;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;

/**
 * Event that is invoked just prior to iterating over the worn accessories for accessory rendering
 */
public final class AccessoryLayerSubmitEvent extends Event implements ICancellableEvent {
    public final @NonNull LivingEntityRenderState state;
    public final @NonNull PoseStack stack;

    @ApiStatus.Internal
    public AccessoryLayerSubmitEvent(@NonNull LivingEntityRenderState state, @NonNull PoseStack stack) {
        this.state = state;
        this.stack = stack;
    }
}
