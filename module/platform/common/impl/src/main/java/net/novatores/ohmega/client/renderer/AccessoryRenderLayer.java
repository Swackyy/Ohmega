package net.novatores.ohmega.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.event.OhmegaClientHooks;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderContext;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderStateData;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderers;
import net.novatores.ohmega.api.client.renderer.IAccessoryRenderer;
import net.novatores.ohmega.api.client.renderer.SubmitNodeCollectorWrapper;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.dataattachment.AccessoryDataEntry;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

// todo: cache renderer entries if possible
public final class AccessoryRenderLayer<T extends LivingEntityRenderState, U extends EntityModel<? super T>> extends RenderLayer<T, U> {
    private final EntityRendererProvider.Context providerContext;

    public AccessoryRenderLayer(EntityRendererProvider.Context providerContext, RenderLayerParent<T, U> renderer) {
        super(renderer);

        this.providerContext = providerContext;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void submit(@NonNull PoseStack poseStack, @NonNull SubmitNodeCollector collector, int packedLight, @NonNull T state, float yRot, float xRot) {
        if (OhmegaClientConfig.getData().renderAccessories().get()) {
            AccessoryRenderStateData data = AccessoryRenderStateData.getData(state);

            if (data != null && !OhmegaClientHooks.accessoryLayerSubmit(state, poseStack)) {
                SubmitNodeCollectorWrapper wrapper = new SubmitNodeCollectorWrapper(collector);
                ArrayList<AccessoryDataEntry> entries = data.entries();
                boolean flag = OhmegaServerConfig.isLoaded() && OhmegaServerConfig.getData().allowHideAccessories().get();

                for (AccessoryDataEntry entry : entries) {
                    ItemStack stack = entry.getStack();

                    if (!stack.isEmpty() && !(flag && entry.isHidden())) {
                        Item item = stack.getItem();

                        IAccessoryRenderer.Factory factory = AccessoryRenderers.getFactory(item);

                        if (factory != null) {
                            IAccessoryRenderer renderer = factory.construct(providerContext);
                            AccessoryRenderContext context = new AccessoryRenderContext(
                                    poseStack,
                                    wrapper,
                                    stack,
                                    state,
                                    (EntityModel<? super LivingEntityRenderState>) getParentModel(),
                                    Minecraft.getInstance().getModelManager(),
                                    packedLight);

                            if (!OhmegaClientHooks.accessoryRendererSubmitPre(renderer, context)) {
                                renderer.submit(context);
                                OhmegaClientHooks.accessoryRendererSubmitPost(renderer, context);
                            }
                        }
                    }
                }
            }
        }
    }
}
