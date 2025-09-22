package com.awwwsl.worldmarketplace.menus;

import com.awwwsl.worldmarketplace.ModRegistry;
import com.awwwsl.worldmarketplace.content.Market;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class ShipmentBoxMenu extends AbstractContainerMenu {
    @NotNull
    private final Market market;

    public ShipmentBoxMenu(int containerId, Inventory inventory, @NotNull Market market) {
        super(ModRegistry.SHIPMENT_BOX_MENU_TYPE.get(), containerId);
        this.market = market;
    }

    public ShipmentBoxMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
        this(containerId, inventory, Market.fromCompound(buf.readNbt()));
    }

    public static void constructByteBuf(FriendlyByteBuf buf, Market market) {
        buf.writeNbt(market.write());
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