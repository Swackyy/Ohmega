package net.novatores.ohmega.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartNames;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderContext;
import net.novatores.ohmega.api.client.renderer.IAccessoryRenderer;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.client.model.HaloModel;
import net.novatores.ohmega.common.item.AngelRing;
import org.jspecify.annotations.NonNull;

/**
 * A renderer for the {@link AngelRing} item.
 * Works fairly well on any living entity with a direct {@code "head"} child part, but does not dilate in account for outer layers,
 * and so will appear closer to the top of the head on a sheep for example
 */
public final class HaloRenderer implements IAccessoryRenderer {
    private static final Identifier HALO_LOCATION = Ohmega.id("textures/accessory/halo.png");

    private final HaloModel model;

    public HaloRenderer(EntityRendererProvider.Context context) {
        this.model = new HaloModel(context.bakeLayer(HaloModel.LOCATION), RenderTypes::entitySolid);
    }

    @Override
    public void submit(@NonNull AccessoryRenderContext context) {
        LivingEntityRenderState state = context.state();

        if (!state.isInvisible) {
            ModelPart root = context.parentModel().root();

            if (root.hasChild(PartNames.HEAD)) {
                PoseStack stack = context.poseStack();
                ModelPart head = root.getChild(PartNames.HEAD);

                stack.pushPose();

                // Align to head top face and follow its rotation
                context.lockToPart(head);
                context.offsetToPartFace(head, Direction.UP);

                // Account for baby entities
                context.applyAgeScaling();

                float ageFactor = state.ageScale;

                // Move above by 1px
                stack.translate(0, -1f / 16 * ageFactor, 0);

                // Account for items worn on the head
                if (!state.headItem.isEmpty()) {
                    // Non-helmet items
                    stack.translate(0, -state.headItem.getModelBoundingBox().getYsize() / 16 * ageFactor, 0);
                } else if (state instanceof AvatarRenderState avatarState && !avatarState.headEquipment.isEmpty()) {
                    // Helmets
                    stack.translate(0, -1f / 16 * ageFactor, 0);
                }

                // Render textured model
                context.submitModel(model, HALO_LOCATION);
                context.submitGlint(model);

                stack.popPose();
            }
        }
    }
}
