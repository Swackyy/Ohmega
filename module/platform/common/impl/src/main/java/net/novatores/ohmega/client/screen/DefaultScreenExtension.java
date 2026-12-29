package net.novatores.ohmega.client.screen;

import it.unimi.dsi.fastutil.doubles.DoubleDoublePair;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractScrollArea;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.novatores.ohmega.api.client.config.HorizontalSide;
import net.novatores.ohmega.api.client.config.OhmegaClientConfig;
import net.novatores.ohmega.api.client.screen.AccessoryScreenExtension;
import net.novatores.ohmega.api.client.screen.IEntityRenderingExtension;
import net.novatores.ohmega.api.client.screen.LazyPosition;
import net.novatores.ohmega.api.client.screen.widget.ExtensionRelativeScrollArea;
import net.novatores.ohmega.api.common.Ohmega;
import net.novatores.ohmega.api.common.config.OhmegaServerConfig;
import net.novatores.ohmega.api.common.init.OhmegaDataAttachments;
import net.novatores.ohmega.api.common.menu.AccessorySlot;
import net.novatores.ohmega.api.common.menu.WrappedAccessoryMenuExtension;
import net.novatores.ohmega.client.menu.DefaultMenuExtension;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;

/**
 * Ohmega's default accessory screen extension implementation
 */
public final class DefaultScreenExtension extends AccessoryScreenExtension<DefaultMenuExtension> implements IEntityRenderingExtension {
    private static final Identifier SLOT_LOCATION = Ohmega.id("textures/gui/container/accessory_extension/slot.png");

    private int size = 0;
    private int mostRenderedRows = 0;
    private int columns = 0;
    private int lastColumnRenderedSlots = 0;
    private boolean flipEntity = false;
    private ExtensionRelativeScrollArea scrollArea = null;
    private ArrayList<Rect2i> rects = null;

    public DefaultScreenExtension(AbstractContainerScreen<?> screen, WrappedAccessoryMenuExtension<DefaultMenuExtension> menuExtension) {
        super(screen, menuExtension);
    }

    private void applySlotActiveAndOffset(int mostColumnSlots, int indexOffset, int maxRenderedRows) {
        ArrayList<@NonNull AccessorySlot> slots = menuExtension.getAccessoryMenu().getSlots();

        if (slots != null) {
            for (AccessorySlot slot : slots) {
                int relativeRow = slot.getContainerSlot() % mostColumnSlots - indexOffset;

                slot.setActive(relativeRow >= 0 && relativeRow < maxRenderedRows);
                slot.applyOffset(accessoryScreen.getAccessoryExtensionPosition(), 0, -18 * indexOffset);
            }
        }
    }

    @Override
    public void initExtension(@NonNull WidgetAdder adder) {
        Player player = menuExtension.getPlayer();
        size = OhmegaDataAttachments.getData(player).size();
        OhmegaClientConfig.Data data = OhmegaClientConfig.getData();

        if (size > 0) {
            int maxRows = data.maxRows().get();
            int mostRows = Math.min(maxRows, size);
            int maxRenderedRows = data.maxRenderedRows().get();

            applySlotActiveAndOffset(mostRows, 0, maxRenderedRows);

            mostRenderedRows = Math.min(maxRenderedRows, mostRows);
            columns = (int) Math.min(Math.ceil((double) size / mostRows), data.maxColumns().get());

            if (mostRows > mostRenderedRows) {
                lastColumnRenderedSlots = mostRenderedRows;
            } else {
                int modulo = size % mostRenderedRows;

                if (modulo == 0) {
                    lastColumnRenderedSlots = mostRenderedRows;
                } else {
                    lastColumnRenderedSlots = modulo;
                }
            }

            int scrollAreaX;

            if (data.scrollbarSide().getObject() == HorizontalSide.LEFT) {
                scrollAreaX = -6;
            } else {
                scrollAreaX = columns * 18 + 10;
            }

            Identifier scrollerDisabledSprite;

            if (data.alwaysRenderScrollbar().get()) {
                scrollerDisabledSprite = ExtensionRelativeScrollArea.DEFAULT_SCROLLER_DISABLED_SPRITE;
            } else {
                scrollerDisabledSprite = null;
            }

            scrollArea = new ExtensionRelativeScrollArea(
                    screen,
                    new LazyPosition(scrollAreaX, 5),
                    3,
                    mostRenderedRows * 18,
                    (width, scrollRate) -> new AbstractScrollArea.ScrollbarSettings(
                            ExtensionRelativeScrollArea.DEFAULT_SCROLLER_SPRITE,
                            scrollerDisabledSprite,
                            ExtensionRelativeScrollArea.DEFAULT_BACKGROUND_SPRITE,
                            width,
                            ExtensionRelativeScrollArea.DEFAULT_MIN_HEIGHT_SETTING,
                            scrollRate,
                            true),
                    18,
                    mostRows * 18,
                    indexOffset -> applySlotActiveAndOffset(mostRows, indexOffset, maxRenderedRows));

            adder.addOverlay(scrollArea);

            if (scrollArea.isActive()) {
                rects = new ArrayList<>(3);
                rects.add(new Rect2i(scrollArea.getX() - 1, scrollArea.getY() - 1, scrollArea.getWidth() + 2, scrollArea.getHeight() + 2));
            } else {
                rects = new ArrayList<>(2);
            }

            if (OhmegaClientConfig.getData().fillDirection().getObject() == HorizontalSide.LEFT) {
                rects.add(new Rect2i(22, 0, (columns - 1) * 18 + 4, mostRenderedRows * 18 + 8));
                rects.add(new Rect2i(0, 0, 22, lastColumnRenderedSlots * 18 + 8));
            } else {
                rects.add(new Rect2i(0, 0, (columns - 1) * 18 + 4, mostRenderedRows * 18 + 8));
                rects.add(new Rect2i((columns - 1) * 18 + 4, 0, 22, lastColumnRenderedSlots * 18 + 8));
            }

            if (OhmegaServerConfig.getData().allowHideAccessories().get()) {
                int index = 0;

                for (int i = 1; i <= columns; i++) {
                    int x;

                    if (data.fillDirection().getObject() == HorizontalSide.LEFT) {
                        x = 1 + 18 * (columns - i + 1);
                    } else {
                        x = 1 + 18 * i;
                    }

                    for (int j = 0; j < mostRows && index < size; j++) {
                        adder.addToggleVisibilityButton(index++, x, 2 + j * 18);
                    }
                }
            }
        }
    }

    @Override
    public @NonNull ArrayList<@NonNull Rect2i> getRects() {
        return rects;
    }

    @Override
    public int getWidth() {
        if (size > 0) {
            return 8 + columns * 18;
        }

        return 0;
    }

    @Override
    public int getHeight() {
        if (size > 0) {
            return 8 + mostRenderedRows * 18;
        }

        return 0;
    }

    private void blit(GuiGraphicsExtractor gui, int x, int y, int u, int v, int width, int height) {
        gui.blit(RenderPipelines.GUI_TEXTURED, SLOT_LOCATION, x, y, u, v, width, height, 26, 26);
    }

    // todo: take into account the config option for the scroll-bar always rendering
    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor gui, int mx, int my, float partialTicks) {
        if (scrollArea.isActive()) {
            scrollArea.extractOutlinedBackground(gui, accessoryScreen.getAccessoryExtensionOrThrow());
        }

        if (size > 0) {
            boolean fillLeft = OhmegaClientConfig.getData().fillDirection().getObject() == HorizontalSide.LEFT;

            for (int i = 0; i < columns; i++) {
                int x;

                if (fillLeft) {
                    x = 4 + 18 * (columns - i - 1);
                } else {
                    x = 4 + 18 * i;
                }

                // Slots
                for (int j = 0; j < mostRenderedRows && i * mostRenderedRows + j < size; j++) {
                    blit(gui, x, 4 + j * 18, 4, 4, 18, 18);
                }

                // Top border
                blit(gui, 4 + 18 * i, 0, 4, 0, 18, 4);

                // Bottom border
                if (i >= columns - 1 && lastColumnRenderedSlots != mostRenderedRows) {
                    blit(gui, x, 4 + 18 * lastColumnRenderedSlots, 4, 22, 18, 4);
                } else {
                    blit(gui, x, 4 + 18 * mostRenderedRows, 4, 22, 18, 4);
                }
            }

            // Top left corner
            blit(gui, 0, 0, 0, 0, 4, 4);

            // Top right corner
            blit(gui, 4 + 18 * columns, 0, 22, 0, 4, 4);

            if (fillLeft) {
                // Side borders
                for (int i = 0; i < mostRenderedRows; i++) {
                    // Left
                    if (i < lastColumnRenderedSlots) {
                        blit(gui, 0, 4 + 18 * i, 0, 4, 4, 18);
                    } else {
                        blit(gui, 18, 4 + 18 * i, 0, 4, 4, 18);
                    }

                    // Right
                    blit(gui, 4 + 18 * columns, 4 + 18 * i, 22, 4, 4, 18);
                }

                // Bottom left corner (second to last column)
                if (lastColumnRenderedSlots != mostRenderedRows) {
                    blit(gui, 18, 4 + 18 * mostRenderedRows, 0, 22, 4, 4);
                }

                // Bottom left corner (last column)
                blit(gui, 0, 4 + 18 * lastColumnRenderedSlots, 0, 22, 4, 4);

                // Bottom right corner
                blit(gui, 4 + 18 * columns, 4 + 18 * mostRenderedRows, 22, 22, 4, 4);

                // Intersecting corner
                if (lastColumnRenderedSlots != mostRenderedRows) {
                    blit(gui, 18, 4 + 18 * lastColumnRenderedSlots, 20, 22, 1, 3);
                }
            } else {
                // Side borders
                for (int i = 0; i < mostRenderedRows; i++) {
                    // Left
                    blit(gui, 0, 4 + 18 * i, 0, 4, 4, 18);

                    // Right
                    if (i < lastColumnRenderedSlots) {
                        blit(gui, 4 + 18 * columns, 4 + 18 * i, 22, 4, 4, 18);
                    } else {
                        blit(gui, 4 + 18 * (columns - 1), 4 + 18 * i, 22, 4, 4, 18);
                    }
                }

                // Bottom left corner
                blit(gui, 0, 4 + 18 * mostRenderedRows, 0, 22, 4, 4);

                // Bottom right corner (second to last column)
                if (lastColumnRenderedSlots != mostRenderedRows) {
                    blit(gui, 4 + 18 * (columns - 1), 4 + 18 * mostRenderedRows, 22, 22, 4, 4);
                }

                // Bottom right corner (last column)
                blit(gui, 4 + 18 * columns, 4 + 18 * lastColumnRenderedSlots, 22, 22, 4, 4);

                // Intersecting corner
                if (lastColumnRenderedSlots != mostRenderedRows) {
                    blit(gui, 5 + 18 * (columns - 1), 4 + 18 * lastColumnRenderedSlots, 19, 22, 3, 3);
                    blit(gui, 5 + 18 * (columns - 1), 4 + 18 * lastColumnRenderedSlots + 1, 21, 22, 1, 1);
                }
            }
        }
    }

    @Override
    public boolean isEntityFlipped() {
        return flipEntity;
    }

    @Override
    public void setFlipEntity(boolean value) {
        flipEntity = value;
    }

    @Override
    public boolean isMouseOver(double mx, double my) {
        // Left border
        if (mx < 0) {
            return false;
        }

        // Right border
        if (mx > 8 + columns * 18) {
            return false;
        }

        // Top border
        if (my < 0) {
            return false;
        }

        // Bottom border
        if (my > 8 + mostRenderedRows * 18) {
            return false;
        }

        // Bottom border for an incomplete last column
        if (lastColumnRenderedSlots != mostRenderedRows) {
            if (OhmegaClientConfig.getData().fillDirection().getObject() == HorizontalSide.LEFT) {
                return mx >= 18 || my <= 8 + lastColumnRenderedSlots * 18;
            } else {
                return mx <= 4 + 18 * (columns - 1) || my <= 8 + lastColumnRenderedSlots * 18;
            }
        }

        return true;
    }

    @Override
    public boolean mouseScrolled(double mx, double my, double scrollX, double scrollY) {
        if (isActive()) {
            DoubleDoublePair localPosition = convertToLocalCoordinates(mx, my);

            if (scrollArea != null && scrollArea.isActive() && (scrollArea.isMouseOver(mx, my) || isMouseOver(localPosition.firstDouble(), localPosition.secondDouble()))) {
                return scrollArea.mouseScrolled(mx, my, scrollX, scrollY);
            }
        }

        return super.mouseScrolled(mx, my, scrollX, scrollY);
    }
}
