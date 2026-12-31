package net.novatores.ohmega.neoforge.client.renderer;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.context.ContextKey;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderStateData;
import org.jspecify.annotations.NonNull;

public final class AccessoryRenderStateDataImpl implements AccessoryRenderStateData.Service {
    public static final ContextKey<AccessoryRenderStateData> KEY = new ContextKey<>(ID);

    @Override
    public AccessoryRenderStateData getData(@NonNull LivingEntityRenderState state) {
        return state.getRenderData(KEY);
    }
}
