package com.swacky.ohmega.client.screen;

import com.swacky.ohmega.api.client.config.HorizontalSide;
import com.swacky.ohmega.api.client.config.OhmegaClientConfig;
import com.swacky.ohmega.api.client.screen.AccessoryScreenExtension;
import com.swacky.ohmega.api.client.screen.IEntityRenderingExtension;
import com.swacky.ohmega.api.client.screen.LazyPosition;
import com.swacky.ohmega.api.client.screen.widget.ExtensionRelativeScrollArea;
import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.config.OhmegaServerConfig;
import com.swacky.ohmega.api.common.init.OhmegaDataAttachments;
import com.swacky.ohmega.api.common.menu.AccessorySlot;
import com.swacky.ohmega.client.menu.DefaultMenuExtension;
import it.unimi.dsi.fastutil.doubles.DoubleDoublePair;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractScrollArea;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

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
    private List<Rect2i> rects = List.of();
    private ExtensionRelativeScrollArea scrollArea = null;

    public DefaultScreenExtension(AbstractContainerScreen<?> screen, DefaultMenuExtension menuExtension) {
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
    public void initExtension(WidgetAdder adder) {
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

            if (OhmegaClientConfig.getData().fillDirection().getObject() == HorizontalSide.LEFT) {
                rects = List.of(
                        new Rect2i(22, 0, (columns - 1) * 18 + 4, mostRenderedRows * 18 + 8),
                        new Rect2i(0, 0, 22, lastColumnRenderedSlots * 18 + 8));
            } else {
                rects = List.of(
                        new Rect2i(0, 0, (columns - 1) * 18 + 4, mostRenderedRows * 18 + 8),
                        new Rect2i((columns - 1) * 18 + 4, 0, 22, lastColumnRenderedSlots * 18 + 8));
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

            Identifier scrollerDisabledSprite;

            if (data.alwaysRenderScrollbar().get()) {
                scrollerDisabledSprite = ExtensionRelativeScrollArea.DEFAULT_SCROLLER_DISABLED_SPRITE;
            } else {
                scrollerDisabledSprite = null;
            }

            scrollArea = new ExtensionRelativeScrollArea(
                    screen,
                    new LazyPosition(100, 4),
                    6,
                    mostRenderedRows,
                    (width, scrollRate) -> new AbstractScrollArea.ScrollbarSettings(
                            ExtensionRelativeScrollArea.DEFAULT_SCROLLER_SPRITE,
                            scrollerDisabledSprite,
                            ExtensionRelativeScrollArea.DEFAULT_BACKGROUND_SPRITE,
                            width,
                            32,
                            scrollRate,
                            true),
                    18,
                    indexOffset -> applySlotActiveAndOffset(mostRows, indexOffset, maxRenderedRows));

            adder.addOverlay(scrollArea);
        }
    }

    @Override
    public @NonNull List<Rect2i> getRects() {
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

    @Override
    public void extractExtension(GuiGraphicsExtractor gui) {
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
        DoubleDoublePair localPosition = convertToLocalCoordinates(mx, my);

        if (isMouseOver(localPosition.firstDouble(), localPosition.secondDouble()) && scrollArea != null) {
            return scrollArea.mouseScrolled(mx, my, scrollX, scrollY);
        }

        return super.mouseScrolled(mx, my, scrollX, scrollY);
    }
}
