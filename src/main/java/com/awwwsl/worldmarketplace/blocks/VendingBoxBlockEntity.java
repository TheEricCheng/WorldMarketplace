package com.awwwsl.worldmarketplace.blocks;

import com.awwwsl.worldmarketplace.ModRegistry;
import com.awwwsl.worldmarketplace.menus.VendingBoxMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class VendingBoxBlockEntity extends MarketBaseBlockEntity implements MenuProvider {
    public VendingBoxBlockEntity(BlockPos p_155229_, BlockState p_155230_) {
        super(ModRegistry.VENDING_BOX_BLOCK_ENTITY.get(), p_155229_, p_155230_);
    }

    @Override
    public @NotNull Component getDisplayName() {
        return Component.literal("vending_box"); // TODO: translate
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, @NotNull Inventory inventory, @NotNull Player player) {
        return new VendingBoxMenu(containerId, inventory);
    }
}
