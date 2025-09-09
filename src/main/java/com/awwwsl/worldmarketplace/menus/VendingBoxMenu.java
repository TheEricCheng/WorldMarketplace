package com.awwwsl.worldmarketplace.menus;

import com.awwwsl.worldmarketplace.ModRegistry;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class VendingBoxMenu extends AbstractContainerMenu {
    public VendingBoxMenu(int containerId, Inventory inventory) {
        super(ModRegistry.VENDING_BOX_MENU_TYPE.get(), containerId);
    }

    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player player, int slotIndex) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        return true;
    }
}
