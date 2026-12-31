package net.novatores.ohmega.fabric.compat.figura.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.booleans.BooleanBooleanPair;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.fabric.api.client.event.AccessoryLayerSubmitEvent;
import net.novatores.ohmega.fabric.api.client.event.AccessoryRendererSubmitEvent;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderContext;
import net.novatores.ohmega.api.client.renderer.IAccessoryRenderer;
import net.novatores.ohmega.fabric.api.common.event.AccessoryOnEquipEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryOnKeybindPressEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryOnKeybindReleaseEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryOnUnequipEvent;
import net.novatores.ohmega.fabric.api.common.event.AccessoryTickEvent;
import net.novatores.ohmega.api.common.item.AccessoryContext;
import net.novatores.ohmega.compat.figura.client.api.event.OhmegaFiguraClientEventsAPI;
import net.novatores.ohmega.compat.figura.client.api.item.AccessoryContextAPI;
import org.figuramc.figura.avatar.Avatar;
import org.figuramc.figura.avatar.AvatarManager;
import org.figuramc.figura.lua.api.entity.LivingEntityAPI;
import org.figuramc.figura.lua.api.world.ItemStackAPI;
import org.jspecify.annotations.NonNull;

public final class OhmegaFiguraClientEvents {
    private static boolean bootstrapped = false;

    private static final Avatar.Instructions ACCESSORY_LAYER_SUBMIT_INST = new Avatar.Instructions(Integer.MAX_VALUE);
    private static final Avatar.Instructions ACCESSORY_RENDERER_SUBMIT_INST = new Avatar.Instructions(Integer.MAX_VALUE);
    private static final Avatar.Instructions ACCESSORY_ON_EQUIP_INST = new Avatar.Instructions(Integer.MAX_VALUE);
    private static final Avatar.Instructions ACCESSORY_TICK_INST = new Avatar.Instructions(Integer.MAX_VALUE);
    private static final Avatar.Instructions ACCESSORY_ON_UNEQUIP_INST = new Avatar.Instructions(Integer.MAX_VALUE);
    private static final Avatar.Instructions ACCESSORY_ON_KEYBIND_PRESS_INST = new Avatar.Instructions(Integer.MAX_VALUE);
    private static final Avatar.Instructions ACCESSORY_ON_KEYBIND_RELEASE_INST = new Avatar.Instructions(Integer.MAX_VALUE);

    public static void bootstrap() {
        if (!bootstrapped) {
            bootstrapped = true;

            // Client
            AccessoryLayerSubmitEvent.EVENT.register(OhmegaFiguraClientEvents::onAccessoryLayerSubmit);
            AccessoryRendererSubmitEvent.Post.EVENT.register(OhmegaFiguraClientEvents::onAccessoryRendererSubmitPost);
            AccessoryRendererSubmitEvent.Pre.EVENT.register(OhmegaFiguraClientEvents::onAccessoryRendererSubmitPre);

            // Common (in spirit, just to keep the ordering)
            AccessoryOnEquipEvent.EVENT.register(OhmegaFiguraClientEvents::onAccessoryOnEquip);
            AccessoryTickEvent.Post.EVENT.register(OhmegaFiguraClientEvents::onAccessoryTickPost);
            AccessoryTickEvent.Pre.EVENT.register(OhmegaFiguraClientEvents::onAccessoryTickPre);
            AccessoryOnUnequipEvent.EVENT.register(OhmegaFiguraClientEvents::onAccessoryOnUnequip);
            AccessoryOnKeybindPressEvent.EVENT.register(OhmegaFiguraClientEvents::onAccessoryOnKeybindPress);
            AccessoryOnKeybindReleaseEvent.EVENT.register(OhmegaFiguraClientEvents::onAccessoryOnKeybindRelease);
        } else {
            throw new IllegalStateException("Attempted to bootstrap " + OhmegaFiguraClientEvents.class + " multiple times");
        }
    }

    private static boolean onAccessoryLayerSubmit(@NonNull LivingEntityRenderState state, @NonNull PoseStack stack) {
        Avatar avatar = AvatarManager.getAvatar(state);

        if (avatar != null) {
            return OhmegaFiguraClientEventsAPI.isCancelled(avatar.run(
                    OhmegaFiguraClientEventsAPI.ACCESSORY_LAYER_SUBMIT,
                    ACCESSORY_LAYER_SUBMIT_INST));
        }

        return false;
    }

    private static void onAccessoryRendererSubmitPost(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) {
        Avatar avatar = AvatarManager.getAvatar(context.state());

        if (avatar != null) {
            avatar.run(
                   OhmegaFiguraClientEventsAPI.ACCESSORY_RENDERER_SUBMIT_POST,
                   ACCESSORY_RENDERER_SUBMIT_INST.post(),
                   ItemStackAPI.verify(context.stack()));
        }
    }

    private static boolean onAccessoryRendererSubmitPre(@NonNull IAccessoryRenderer renderer, @NonNull AccessoryRenderContext context) {
        Avatar avatar = AvatarManager.getAvatar(context.state());

        if (avatar != null) {
            return OhmegaFiguraClientEventsAPI.isCancelled(avatar.run(
                    OhmegaFiguraClientEventsAPI.ACCESSORY_RENDERER_SUBMIT_PRE,
                    ACCESSORY_RENDERER_SUBMIT_INST,
                    ItemStackAPI.verify(context.stack())));
        }

        return false;
    }

    private static boolean onAccessoryOnEquip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        Avatar avatar = AvatarManager.getAvatar(entity);

        if (avatar != null) {
            return OhmegaFiguraClientEventsAPI.isCancelled(avatar.run(
                    OhmegaFiguraClientEventsAPI.ACCESSORY_ON_EQUIP,
                    ACCESSORY_ON_EQUIP_INST,
                    ItemStackAPI.verify(stack),
                    LivingEntityAPI.wrap(entity),
                    new AccessoryContextAPI(context)));
        }

        return false;
    }

    private static void onAccessoryTickPost(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        Avatar avatar = AvatarManager.getAvatar(entity);

        if (avatar != null) {
            avatar.run(
                    OhmegaFiguraClientEventsAPI.ACCESSORY_TICK_POST,
                    ACCESSORY_TICK_INST.post(),
                    ItemStackAPI.verify(stack),
                    LivingEntityAPI.wrap(entity));
        }
    }

    private static boolean onAccessoryTickPre(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        Avatar avatar = AvatarManager.getAvatar(entity);

        if (avatar != null) {
            return OhmegaFiguraClientEventsAPI.isCancelled(avatar.run(
                    OhmegaFiguraClientEventsAPI.ACCESSORY_TICK_PRE,
                    ACCESSORY_TICK_INST,
                    ItemStackAPI.verify(stack),
                    LivingEntityAPI.wrap(entity)));
        }

        return false;
    }

    private static boolean onAccessoryOnUnequip(@NonNull ItemStack stack, @NonNull LivingEntity entity, @NonNull AccessoryContext context) {
        Avatar avatar = AvatarManager.getAvatar(entity);

        if (avatar != null) {
            return OhmegaFiguraClientEventsAPI.isCancelled(avatar.run(
                    OhmegaFiguraClientEventsAPI.ACCESSORY_ON_UNEQUIP,
                    ACCESSORY_ON_UNEQUIP_INST,
                    ItemStackAPI.verify(stack),
                    LivingEntityAPI.wrap(entity),
                    new AccessoryContextAPI(context)));
        }

        return false;
    }

    private static BooleanBooleanPair onAccessoryOnKeybindPress(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        Avatar avatar = AvatarManager.getAvatar(entity);

        if (avatar != null) {
            return BooleanBooleanPair.of(OhmegaFiguraClientEventsAPI.isCancelled(avatar.run(
                    OhmegaFiguraClientEventsAPI.ACCESSORY_ON_KEYBIND_PRESS,
                    ACCESSORY_ON_KEYBIND_PRESS_INST,
                    ItemStackAPI.verify(stack),
                    LivingEntityAPI.wrap(entity))
            ), false);
        }

        return BooleanBooleanPair.of(false, false);
    }

    private static BooleanBooleanPair onAccessoryOnKeybindRelease(@NonNull ItemStack stack, @NonNull LivingEntity entity) {
        Avatar avatar = AvatarManager.getAvatar(entity);

        if (avatar != null) {
            return BooleanBooleanPair.of(OhmegaFiguraClientEventsAPI.isCancelled(avatar.run(
                    OhmegaFiguraClientEventsAPI.ACCESSORY_ON_KEYBIND_RELEASE,
                    ACCESSORY_ON_KEYBIND_PRESS_INST,
                    ItemStackAPI.verify(stack),
                    LivingEntityAPI.wrap(entity))
            ), false);
        }

        return BooleanBooleanPair.of(false, false);
    }
}
