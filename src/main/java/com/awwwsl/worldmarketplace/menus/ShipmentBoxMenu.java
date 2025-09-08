package com.awwwsl.worldmarketplace.menus;

import com.awwwsl.worldmarketplace.ModRegistry;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ShipmentBoxMenu extends AbstractContainerMenu {
    public ShipmentBoxMenu(int containerId, Inventory inventory) {
        super(ModRegistry.SHIPMENT_BOX_MENU_TYPE.get(), containerId);
    }

    public ShipmentBoxMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
        this(containerId, inventory);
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