package net.novatores.ohmega.forge.mixin.client;

import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.novatores.ohmega.forge.client.renderer.RenderStateDataKey;
import net.novatores.ohmega.forge.client.renderer.duck.LivingEntityRenderStateExtension;
import org.jspecify.annotations.NonNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

import java.util.Map;

@Mixin(LivingEntityRenderState.class)
abstract class LivingEntityRenderStateMixin extends EntityRenderState implements LivingEntityRenderStateExtension {
    @Unique
    private final Map<RenderStateDataKey<?>, Object> ohmega$data = new Reference2ObjectOpenHashMap<>();

    @SuppressWarnings("unchecked")
    @Override
    public <T> T ohmega$getData(@NonNull RenderStateDataKey<T> key) {
        return (T) ohmega$data.get(key);
    }

    @Override
    public <T> void ohmega$setData(@NonNull RenderStateDataKey<T> key, @NonNull T value) {
        ohmega$data.put(key, value);
    }
}
