package net.novatores.ohmega.forge.client.renderer;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderStateData;
import net.novatores.ohmega.forge.client.renderer.duck.LivingEntityRenderStateExtension;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public final class AccessoryRenderStateDataImpl implements AccessoryRenderStateData.Service {
    public static final RenderStateDataKey<AccessoryRenderStateData> KEY = new RenderStateDataKey<>(ID);

    @Override
    public @Nullable AccessoryRenderStateData getData(@NonNull LivingEntityRenderState state) {
        return ((LivingEntityRenderStateExtension) state).ohmega$getData(KEY);
    }
}
