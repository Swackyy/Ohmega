package net.novatores.ohmega.neoforge.client.event;

import com.google.common.reflect.TypeToken;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.IConfigSpec;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import net.neoforged.neoforge.common.util.AttributeTooltipContext;
import net.neoforged.neoforge.event.AddAttributeTooltipsEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.novatores.ohmega.api.client.OhmegaClient;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderers;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.accessorytype.AccessoryTypeManager;
import net.novatores.ohmega.api.common.command.ICommonCommandSource;
import net.novatores.ohmega.api.common.init.OhmegaDataComponents;
import net.novatores.ohmega.api.common.init.OhmegaItems;
import net.novatores.ohmega.client.event.ClientCallbacks;
import net.novatores.ohmega.client.model.HaloModel;
import net.novatores.ohmega.client.renderer.HaloRenderer;
import net.novatores.ohmega.neoforge.client.config.OhmegaClientConfigImpl;
import net.novatores.ohmega.neoforge.client.renderer.AccessoryRenderStateDataImpl;
import net.novatores.ohmega.neoforge.common.config.OhmegaServerConfigImpl;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

@EventBusSubscriber(modid = Ohmega.MODID, value = Dist.CLIENT)
public final class ClientEvents {
    private static final Runnable LOAD_FUNCTION = () -> Minecraft.getInstance().options.load();

    @SubscribeEvent
    public static void onAddAttributeTooltips(AddAttributeTooltipsEvent event) {
        AttributeTooltipContext context = event.getContext();
        DataComponentType<ItemAttributeModifiers> type = OhmegaDataComponents.getAccessoryActiveModifiers();

        if (context.tooltipDisplay().shows(type)) {
            boolean[] flag = {true};

            event.getStack().getOrDefault(type, ItemAttributeModifiers.EMPTY).forEach(EquipmentSlotGroup.ANY, (attribute, modifier, tooltip) -> {
                if (tooltip != ItemAttributeModifiers.Display.hidden()) {
                    if (flag[0]) {
                        flag[0] = false;

                        event.addTooltipLines(
                                CommonComponents.EMPTY,
                                Component.translatable(Ohmega.MODID + ".item.modifiers.accessory_active").withStyle(ChatFormatting.GRAY));
                    }

                    tooltip.apply(event::addTooltipLines, context.player(), attribute, modifier);
                }
            });
        }
    }

    @SubscribeEvent
    public static void onAddPackFinders(AddPackFindersEvent event) {
        event.addPackFinders(
                OhmegaClient.PACK_DARK_ID.withPrefix("resourcepacks/"),
                PackType.CLIENT_RESOURCES,
                Component.literal(OhmegaClient.PACK_DARK_ID.getNamespace() + '/' + OhmegaClient.PACK_DARK_ID.getPath()),
                PackSource.BUILT_IN,
                false,
                Pack.Position.BOTTOM);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> AccessoryRenderers.register(OhmegaItems.getAngelRing(), HaloRenderer::new));
    }

    @SubscribeEvent
    private static void onConfigLoad(ModConfigEvent.Loading event) {
        if (event.getConfig().getSpec() == OhmegaServerConfigImpl.getSpec()) {
            AccessoryTypeManager.runConfigLoadTasks();
        }
    }

    @SubscribeEvent
    public static void onConfigReload(ModConfigEvent.Reloading event) {
        IConfigSpec spec = event.getConfig().getSpec();

        if (spec == OhmegaClientConfigImpl.getSpec()) {
            ClientCallbacks.onClientConfigReload();
        } else if (spec == OhmegaServerConfigImpl.getSpec()) {
            ClientCallbacks.onServerConfigReload(LOAD_FUNCTION);
        }
    }

    @SubscribeEvent
    public static void onConfigUnload(ModConfigEvent.Unloading event) {
        if (event.getConfig().getSpec() == OhmegaServerConfigImpl.getSpec()) {
            ClientCallbacks.onServerConfigUnload(LOAD_FUNCTION);
        }
    }

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ClientCallbacks.onItemTooltip(event.getItemStack(), event.getToolTip());
    }

    @SubscribeEvent
    public static void onKeybindRegistration(RegisterKeyMappingsEvent event) {
        event.registerCategory(OhmegaKeyMappings.CATEGORY_MAIN);
        event.registerCategory(OhmegaKeyMappings.CATEGORY_ACCESSORY_SLOTS);
        event.register(OhmegaKeyMappings.EDIT_MAGNETICS);
        event.register(OhmegaKeyMappings.EDIT_NUDGE_DOWN);
        event.register(OhmegaKeyMappings.EDIT_NUDGE_LEFT);
        event.register(OhmegaKeyMappings.EDIT_NUDGE_RIGHT);
        event.register(OhmegaKeyMappings.EDIT_NUDGE_UP);
        event.register(OhmegaKeyMappings.EDIT_REDO);
        event.register(OhmegaKeyMappings.EDIT_SHOW_LINES);
        event.register(OhmegaKeyMappings.EDIT_UNDO);
        event.register(OhmegaKeyMappings.OPEN_ACCESSORY_INVENTORY);
        event.register(OhmegaKeyMappings.OPEN_EDIT_UI);
    }

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        ClientCallbacks.onKeyInput(event.getKeyEvent(), event.getAction());
    }

    @SubscribeEvent
    public static void onPlayerLoggedIn(ClientPlayerNetworkEvent.LoggingIn event) {
        ClientCallbacks.onJoinWorld(Minecraft.getInstance());
    }

    @SubscribeEvent
    public static void onPostScreenInit(ScreenEvent.Init.Post event) {
        ClientCallbacks.onPostScreenInit(event.getScreen(), event::addListener);
    }

    @SubscribeEvent
    public static void onRegisterCommands(RegisterClientCommandsEvent event) {
        ClientCallbacks.onRegisterCommands(event.getDispatcher(), event.getBuildContext(), source -> new ICommonCommandSource() {
            @Override
            public @Nullable Player getPlayer() {
                return Minecraft.getInstance().player;
            }

            @Override
            public void sendFailure(@NonNull Component message) {
                source.sendFailure(message);
            }

            @Override
            public void sendSuccess(@NonNull Supplier<@NonNull Component> messageSupplier, boolean broadcast) {
                source.sendSuccess(messageSupplier, false);
            }
        });
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(HaloModel.LOCATION, HaloModel::createDefinition);
    }

    @SubscribeEvent
    public static void onRegisterRenderStateModifiers(RegisterRenderStateModifiersEvent event) {
        event.registerEntityModifier(new TypeToken<LivingEntityRenderer<?, ?, ?>>() {}, (entity, state) ->
                state.setRenderData(AccessoryRenderStateDataImpl.KEY, ClientCallbacks.createRenderStateData(entity)));
    }
}
