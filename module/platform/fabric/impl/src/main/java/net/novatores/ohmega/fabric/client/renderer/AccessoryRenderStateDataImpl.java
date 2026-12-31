package net.novatores.ohmega.fabric.client.renderer;

import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderStateData;
import org.jspecify.annotations.NonNull;

public final class AccessoryRenderStateDataImpl implements AccessoryRenderStateData.Service {
    public static final RenderStateDataKey<AccessoryRenderStateData> KEY = RenderStateDataKey.create(ID::toString);

    @Override
    public AccessoryRenderStateData getData(@NonNull LivingEntityRenderState state) {
        return state.getData(KEY);
    }
}
