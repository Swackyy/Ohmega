package com.swacky.ohmega.client.screen;

import com.swacky.ohmega.api.client.config.FillDirection;
import com.swacky.ohmega.api.client.config.OhmegaClientConfig;
import com.swacky.ohmega.api.client.screen.AccessoryScreenExtension;
import com.swacky.ohmega.api.client.screen.IEntityRenderingExtension;
import com.swacky.ohmega.api.common.Ohmega;
import com.swacky.ohmega.api.common.config.OhmegaServerConfig;
import com.swacky.ohmega.api.common.init.OhmegaDataAttachments;
import com.swacky.ohmega.api.common.menu.AccessoryMenuExtension;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.NonNull;

import java.util.List;

/**
 * Ohmega's default accessory screen extension implementation
 */
// todo: complete scrolling overflow functionality for GUI
public final class DefaultScreenExtension extends AccessoryScreenExtension implements IEntityRenderingExtension {
    private static final Identifier SLOT_LOCATION = Ohmega.id("textures/gui/container/accessory_inventory/slot.png");

    private int renderColumns = 0;
    private int slotsAvailable = 0;
    private int mostSlotsPerColumn = 0;
    private int lastColumnSlots = 0;
    private boolean flipEntity = false;
    private List<Rect2i> rects;

    public DefaultScreenExtension(AbstractContainerScreen<?> screen, AccessoryMenuExtension menuExtension) {
        super(screen, menuExtension);
    }

    @Override
    public void initExtension(WidgetAdder adder) {
        Player owner = menuExtension.getOwner();
        int size = OhmegaDataAttachments.getData(owner).size();
        OhmegaClientConfig.Data data = OhmegaClientConfig.getData();

        if (size > 0) {
            int maxRenderSlots = data.maxColumnRenderSlots().get();
            int maxColumnSlots = data.maxColumnSlots().get();
            int maxColumns = data.maxColumns().get();
            int renderSlots = Math.min(maxColumnSlots, maxRenderSlots);
            renderColumns = (int) Math.min(Math.ceil((double) size / renderSlots), maxColumns);
            slotsAvailable = Math.min(renderColumns * renderSlots, size);
            mostSlotsPerColumn = Math.min(renderSlots, size);
            lastColumnSlots = slotsAvailable % mostSlotsPerColumn == 0 ? mostSlotsPerColumn : slotsAvailable % mostSlotsPerColumn;

            if (OhmegaClientConfig.getData().fillDirection().getObject() == FillDirection.LEFT) {
                rects = List.of(
                        new Rect2i(22, 0, (renderColumns - 1) * 18 + 4, mostSlotsPerColumn * 18 + 8),
                        new Rect2i(0, 0, 22, lastColumnSlots * 18 + 8));
            } else {
                rects = List.of(
                        new Rect2i(0, 0, (renderColumns - 1) * 18 + 4, mostSlotsPerColumn * 18 + 8),
                        new Rect2i((renderColumns - 1) * 18 + 4, 0, 22, lastColumnSlots * 18 + 8));
            }
        } else {
            renderColumns = 0;
            slotsAvailable = 0;
            mostSlotsPerColumn = 0;
            lastColumnSlots = 0;
            rects = List.of();
        }

        if (OhmegaServerConfig.getData().allowHideAccessories().get()) {
            int index = 0;

            for (int i = 1; i <= renderColumns; i++) {
                int x;

                if (data.fillDirection().getObject() == FillDirection.LEFT) {
                    x = 1 + 18 * (renderColumns - i + 1);
                } else {
                    x = 1 + 18 * i;
                }

                for (int j = 0; j < mostSlotsPerColumn && index < slotsAvailable; j++) {
                    adder.addToggleVisibilityButton(index++, x, 2 + j * 18);
                }
            }
        }
    }

    @Override
    public @NonNull List<Rect2i> getRects() {
        return rects;
    }

    @Override
    public int getWidth() {
        if (slotsAvailable > 0) {
            return 8 + renderColumns * 18;
        }

        return 0;
    }

    @Override
    public int getHeight() {
        if (slotsAvailable > 0) {
            return 8 + mostSlotsPerColumn * 18;
        }

        return 0;
    }

    private void blit(GuiGraphicsExtractor gui, int x, int y, int u, int v, int width, int height) {
        gui.blit(RenderPipelines.GUI_TEXTURED, SLOT_LOCATION, x, y, u, v, width, height, 26, 26);
    }

    @Override
    public void extractExtension(GuiGraphicsExtractor gui) {
        if (slotsAvailable > 0) {
            boolean fillLeft = OhmegaClientConfig.getData().fillDirection().getObject() == FillDirection.LEFT;
            int index = 0;

            for (int i = 0; i < renderColumns; i++) {
                // Slots
                int x;

                if (fillLeft) {
                    x = 4 + 18 * (renderColumns - i - 1);
                } else {
                    x = 4 + 18 * i;
                }

                for (int j = 0; j < mostSlotsPerColumn && index < slotsAvailable; j++, index++) {
                    blit(gui, x, 4 + j * 18, 4, 4, 18, 18);
                }

                // Top border
                blit(gui, 4 + 18 * i, 0, 4, 0, 18, 4);

                // Bottom border
                if (i >= renderColumns - 1 && lastColumnSlots != mostSlotsPerColumn) {
                    blit(gui, x, 4 + 18 * lastColumnSlots, 4, 22, 18, 4);
                } else {
                    blit(gui, x, 4 + 18 * mostSlotsPerColumn, 4, 22, 18, 4);
                }
            }

            // Top left corner
            blit(gui, 0, 0, 0, 0, 4, 4);

            // Top right corner
            blit(gui, 4 + 18 * renderColumns, 0, 22, 0, 4, 4);

            if (fillLeft) {
                // Side borders
                for (int i = 0; i < mostSlotsPerColumn; i++) {
                    // Left
                    if (i < lastColumnSlots) {
                        blit(gui, 0, 4 + 18 * i, 0, 4, 4, 18);
                    } else {
                        blit(gui, 18, 4 + 18 * i, 0, 4, 4, 18);
                    }

                    // Right
                    blit(gui, 4 + 18 * renderColumns, 4 + 18 * i, 22, 4, 4, 18);
                }

                // Bottom left corner (second to last column)
                if (lastColumnSlots != mostSlotsPerColumn) {
                    blit(gui, 18, 4 + 18 * mostSlotsPerColumn, 0, 22, 4, 4);
                }

                // Bottom left corner (last column)
                blit(gui, 0, 4 + 18 * lastColumnSlots, 0, 22, 4, 4);

                // Bottom right corner
                blit(gui, 4 + 18 * renderColumns, 4 + 18 * mostSlotsPerColumn, 22, 22, 4, 4);

                // Intersecting corner
                if (lastColumnSlots != mostSlotsPerColumn) {
                    blit(gui, 18, 4 + 18 * lastColumnSlots, 20, 22, 1, 3);
                }
            } else {
                // Side borders
                for (int i = 0; i < mostSlotsPerColumn; i++) {
                    // Left
                    blit(gui, 0, 4 + 18 * i, 0, 4, 4, 18);

                    // Right
                    if (i < lastColumnSlots) {
                        blit(gui, 4 + 18 * renderColumns, 4 + 18 * i, 22, 4, 4, 18);
                    } else {
                        blit(gui, 4 + 18 * (renderColumns - 1), 4 + 18 * i, 22, 4, 4, 18);
                    }
                }

                // Bottom left corner
                blit(gui, 0, 4 + 18 * mostSlotsPerColumn, 0, 22, 4, 4);

                // Bottom right corner (second to last column)
                if (lastColumnSlots != mostSlotsPerColumn) {
                    blit(gui, 4 + 18 * (renderColumns - 1), 4 + 18 * mostSlotsPerColumn, 22, 22, 4, 4);
                }

                // Bottom right corner (last column)
                blit(gui, 4 + 18 * renderColumns, 4 + 18 * lastColumnSlots, 22, 22, 4, 4);

                // Intersecting corner
                if (lastColumnSlots != mostSlotsPerColumn) {
                    blit(gui, 5 + 18 * (renderColumns - 1), 4 + 18 * lastColumnSlots, 19, 22, 3, 3);
                    blit(gui, 5 + 18 * (renderColumns - 1), 4 + 18 * lastColumnSlots + 1, 21, 22, 1, 1);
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
    public boolean hasClickedOutside(double mx, double my) {
        // Left border
        if (mx < 0) {
            return true;
        }

        // Right border
        if (mx > 8 + renderColumns * 18) {
            return true;
        }

        // Top border
        if (my < 0) {
            return true;
        }

        // Bottom border
        if (my > 8 + mostSlotsPerColumn * 18) {
            return true;
        }

        // Bottom border for an incomplete last column
        if (lastColumnSlots != mostSlotsPerColumn) {
            if (OhmegaClientConfig.getData().fillDirection().getObject() == FillDirection.LEFT) {
                return mx < 18 && my > 8 + lastColumnSlots * 18;
            } else {
                return mx > 4 + 18 * (renderColumns - 1) && my > 8 + lastColumnSlots * 18;
            }
        }

        return false;
    }
}
