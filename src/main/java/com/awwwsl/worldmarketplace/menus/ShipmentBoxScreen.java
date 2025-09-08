package com.awwwsl.worldmarketplace.menus;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.NotNull;

public class ShipmentBoxScreen extends AbstractContainerScreen<ShipmentBoxMenu> {
    public ShipmentBoxScreen(ShipmentBoxMenu menu, Inventory inventory, Component component) {
        super(menu, inventory, component);
    }

    @Override
    protected void renderBg(@NotNull GuiGraphics p_283065_, float p_97788_, int p_97789_, int p_97790_) {

    }
}
