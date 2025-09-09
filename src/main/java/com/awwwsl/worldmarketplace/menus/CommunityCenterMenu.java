package com.awwwsl.worldmarketplace.menus;

import com.awwwsl.worldmarketplace.ModRegistry;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CommunityCenterMenu extends AbstractContainerMenu {

    public CommunityCenterMenu(int containerId, @NotNull Inventory inventory) {
        super(ModRegistry.COMMUNITY_CENTER_MENU_TYPE.get(), containerId);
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
