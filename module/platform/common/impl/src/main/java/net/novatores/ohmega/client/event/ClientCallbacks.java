package net.novatores.ohmega.client.event;

import com.mojang.brigadier.CommandDispatcher;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemStack;
import net.novatores.ohmega.api.client.config.ButtonStyle;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.init.OhmegaKeyMappings;
import net.novatores.ohmega.api.client.network.OhmegaClientNetworking;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderStateData;
import net.novatores.ohmega.api.client.renderer.AccessoryRenderers;
import net.novatores.ohmega.api.client.screen.AccessoryScreens;
import net.novatores.ohmega.api.client.screen.IAccessoryScreen;
import net.novatores.ohmega.api.client.screen.IEntityRenderingScreen;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.WrappedAccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.WrappedEntityRenderingExtension;
import net.novatores.ohmega.api.client.util.OhmegaClientUtil;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.accessorytype.AccessoryType;
import net.novatores.ohmega.api.common.accessorytype.AccessoryTypeManager;
import net.novatores.ohmega.api.common.command.ICommonCommandSource;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.dataattachment.AccessoryData;
import net.novatores.ohmega.api.common.dataattachment.AccessoryDataEntry;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.item.Accessories;
import net.novatores.ohmega.api.common.item.Accessory;
import net.novatores.ohmega.api.common.menu.AccessoryMenus;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.network.packet.c2s.KeybindUsePacket;
import net.novatores.ohmega.api.common.util.struct.BooleanLazySavedValue;
import net.novatores.ohmega.client.command.OhmegaClientRootCommand;
import net.novatores.ohmega.client.screen.EditUiScreen;
import net.novatores.ohmega.client.screen.widget.FlipEntityButton;
import net.novatores.ohmega.client.screen.widget.ToggleExtensionButton;
import net.novatores.ohmega.common.event.CommonCallbacks;
import org.joml.Quaternionf;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

public final class ClientCallbacks {
    public static void applyEntityInInventoryTranslation(EntityRenderState state, Quaternionf rotation) {
        Screen screen = AccessoryScreens.getEffectiveScreen();

        if (screen instanceof IAccessoryScreen accessoryScreen && screen instanceof IEntityRenderingScreen) {
            WrappedEntityRenderingExtension extension = accessoryScreen.getAccessoryExtensionOrThrow().getEntityRendering();

            if (extension.isEntityRendering() && extension.isEntityFlipped() && state instanceof LivingEntityRenderState livingState) {
                livingState.bodyRot = -livingState.bodyRot;
                livingState.yRot = -livingState.yRot;

                rotation.rotationX((float) Math.PI);
            }
        }
    }

    public static AccessoryRenderStateData createRenderStateData(LivingEntity entity) {
        AccessoryData data = OhmegaDataAttachments.getData(entity);

        return new AccessoryRenderStateData(data.getEntries());
    }

    public static void onClientConfigReload() {
        OhmegaClientConfig.Data data = OhmegaClientConfig.getData();

        data.pull();

        if (!data.compatibilityMode().get()) {
            Minecraft mc = Minecraft.getInstance();
            LocalPlayer player = mc.player;

            if (player != null) {
                InventoryMenu inventoryMenu = player.inventoryMenu;

                AccessoryMenus.rebuildSlots(inventoryMenu, player);

                Gui gui = mc.gui;

                if (gui.screen() instanceof IAccessoryScreen) {
                    mc.execute(() -> gui.setScreen(null));

                    AbstractContainerMenu menu = player.containerMenu;

                    if (menu != inventoryMenu) {
                        player.connection.send(new ServerboundContainerClosePacket(menu.containerId));
                    }
                }
            }
        }
    }

    public static void onDisconnect(Runnable loadFunction) {
        AccessoryTypeManager.clear();
        OhmegaKeyMappings.reloadRegisteredKeybinds(loadFunction);
    }

    public static boolean onKeyPressedInMenu(AbstractContainerScreen<?> screen, KeyEvent event) {
        if (OhmegaKeyMappings.OPEN_ACCESSORY_INVENTORY.matches(event)) {
            if (screen instanceof IAccessoryScreen accessoryScreen) {
                accessoryScreen.getAccessoryExtensionOrThrow().setVisible(false);
            }

            return true;
        }

        return false;
    }

    public static void onItemTooltip(ItemStack stack, List<Component> tooltip) {
        if (Accessories.isBound(stack.getItem())) {
            if (OhmegaServerConfig.getData().disableAccessoryTypes().get()) {
                tooltip.add(Component.translatable(Ohmega.MODID + ".accessory_equippable").withStyle(ChatFormatting.DARK_GRAY));
            } else {
                tooltip.add(OhmegaClientUtil.getTypeTooltip(stack.getItem()));
            }
        }
    }

    public static void onJoinWorld(Minecraft mc) {
        CommonCallbacks.onSetupAccessoryTypeManager();

        BooleanLazySavedValue option = OhmegaClientConfig.getData().showTranslationToast();

        if (option.get()) {
            mc.gui.toastManager().addToast(new SystemToast(
                    new SystemToast.SystemToastId(7500),
                    Component.translatable("toast.ohmega.translation.title"),
                    Component.translatable("toast.ohmega.translation.message")
            ));

            option.set(false);
            option.serialise(true);
        }
    }

    @SuppressWarnings("ConstantValue")
    public static void onKeyInput(KeyEvent event) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;

        if (player != null) {
            Gui gui = mc.gui;
            Screen screen = gui.screen();

            if (screen == null) {
                if (OhmegaKeyMappings.OPEN_EDIT_UI.consumeClick()) {
                    gui.setScreen(new EditUiScreen(null, player));
                }

                while (OhmegaKeyMappings.OPEN_ACCESSORY_INVENTORY.consumeClick() && (player.portalProcess == null || !player.portalProcess.isInsidePortalThisTick())) {
                    if (mc.gameMode != null && mc.gameMode.isServerControlledInventory()) {
                        player.sendOpenInventory();
                    } else {
                        if (player.hasInfiniteMaterials()) {
                            screen = new CreativeModeInventoryScreen(player, player.connection.enabledFeatures(), mc.options.operatorItemsTab().get());
                        } else {
                            screen = new InventoryScreen(player);
                        }

                        gui.setScreen(screen);

                        if (screen instanceof IAccessoryScreen accessoryScreen) {
                            accessoryScreen.getAccessoryExtensionOrThrow().setVisible(true);
                        }
                    }
                }

                List<KeyMapping> mappings = OhmegaKeyMappings.getMappings();
                Set<AccessoryType> keyboundSlotTypes = OhmegaServerConfig.getKeyboundSlotTypes();
                AccessoryData data = OhmegaDataAttachments.getData(player);

                if (mappings.isEmpty() || keyboundSlotTypes.isEmpty() || data.isEmpty()) {
                    return;
                }

                int size = mappings.size();

                // Never ever touch this again; wrote 2 months ago, I now consider it dark magic.
                for (int i = 0; i < size; i++) {
                    KeyMapping mapping = mappings.get(i);
                    int j = 0;

                    if (mapping.consumeClick()) {
                        for (int k = 1; true; j++) {
                            if (keyboundSlotTypes.contains(data.getEntry(j).getType()) && k++ > i) {
                                break;
                            }
                        }

                        if (j < data.size()) {
                            ItemStack stack = data.getEntry(j).getStack();

                            if (!stack.isEmpty()) {
                                Accessory accessory = Accessories.get(stack.getItem());

                                if (accessory != null) {
                                    boolean shouldNotifyServer = accessory.onKeybindUse(player, stack);

                                    if (shouldNotifyServer) {
                                        OhmegaClientNetworking.sendC2S(new KeybindUsePacket(j));
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                if (screen instanceof IAccessoryScreen && OhmegaKeyMappings.OPEN_EDIT_UI.matches(event) && !(screen.getFocused() instanceof EditBox)) {
                    gui.setScreen(new EditUiScreen(screen, player));
                }
            }
        }
    }

    public static void onPostScreenInit(Screen screen, Consumer<AbstractWidget> consumer) {
        if (screen instanceof IAccessoryScreen accessoryScreen) {
            WrappedAccessoryScreenExtension<?> extension = accessoryScreen.getAccessoryExtensionOrThrow();
            ArrayList<@NonNull AccessorySlot> slots = extension.getMenuExtension().getAccessoryMenu().getSlots();
            ButtonStyle style = OhmegaClientConfig.getData().toggleExtensionButtonStyle().getObjectOrThrow();
            AbstractContainerScreen<?> containerScreen = extension.getScreen();

            if (slots != null && !slots.isEmpty() && style != ButtonStyle.HIDDEN) {
                Pair<@NonNull ButtonStyle, @Nullable LazyPosition> pair = AccessoryScreens.getEffectiveExtensionToggleButtonValues(
                        accessoryScreen, style);
                style = pair.first();

                if (style != ButtonStyle.HIDDEN) {
                    consumer.accept(new ToggleExtensionButton(containerScreen, extension, style, pair.second()));
                }
            }

            if (screen instanceof IEntityRenderingScreen entityRenderingScreen) {
                WrappedEntityRenderingExtension entityRenderingExtension = extension.getEntityRendering();

                if (entityRenderingExtension.isEntityRendering()) {
                    consumer.accept(new FlipEntityButton(containerScreen, entityRenderingScreen.getFlipEntityButtonPosition(),
                            entityRenderingExtension.unwrapOrThrow()));
                }
            }

            // todo: subject to change, should we just remove extensionInit altogether and try using constructor?
            screen.addRenderableWidget(extension);
            AccessoryScreens.doExtensionInit(extension, consumer);
        }
    }

    public static <T extends SharedSuggestionProvider> void onRegisterCommands(
            CommandDispatcher<T> dispatcher, CommandBuildContext context, ICommonCommandSource.Factory<T> sourceFactory) {
        OhmegaClientRootCommand.register(dispatcher, context, sourceFactory);
    }

    public static void onServerConfigReload(Runnable loadFunction) {
        AccessoryTypeManager.runConfigLoadTasks();

        if (OhmegaClientConfig.isLoaded()) {
            if (AccessoryTypeManager.getTypes().isEmpty()) {
                AccessoryTypeManager.deferApply(() -> OhmegaKeyMappings.reloadRegisteredKeybinds(loadFunction));
            } else {
                OhmegaKeyMappings.reloadRegisteredKeybinds(loadFunction);
            }

            Minecraft mc = Minecraft.getInstance();
            LocalPlayer player = mc.player;

            if (player != null) {
                Gui gui = mc.gui;

                if (gui.screen() instanceof IAccessoryScreen) {
                    mc.execute(() -> gui.setScreen(null));

                    AbstractContainerMenu menu = player.containerMenu;

                    if (menu != mc.player.inventoryMenu) {
                        player.connection.send(new ServerboundContainerClosePacket(menu.containerId));
                    }
                }
            }
        }
    }

    public static void onServerConfigUnload(Runnable loadFunction) {
        AccessoryTypeManager.clear();

        Options options = Minecraft.getInstance().options;
        options.keyMappings = Arrays.stream(options.keyMappings).filter(v -> !OhmegaKeyMappings.isInstance(v)).toList().toArray(new KeyMapping[0]);

        loadFunction.run();
    }

    public static boolean preventRender(LivingEntityRenderState state) {
        AccessoryRenderStateData data = AccessoryRenderStateData.getData(state);

        if (data != null) {
            for (AccessoryDataEntry entry : data.entries()) {
                ItemStack stack = entry.getStack();
                // todo: optimise this by caching it somehow
                if (AccessoryRenderers.isNoRender(stack.getItem(), state.entityType)) {
                    return true;
                }
            }
        }

        return false;
    }
}
