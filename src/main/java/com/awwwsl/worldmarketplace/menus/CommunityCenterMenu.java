package com.awwwsl.worldmarketplace.menus;

import com.awwwsl.worldmarketplace.ModRegistry;
import com.awwwsl.worldmarketplace.content.Market;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class CommunityCenterMenu extends AbstractContainerMenu {

    @NotNull
    private Market market;

    public CommunityCenterMenu(int containerId, @NotNull Inventory inventory, @NotNull Market market) {
        super(ModRegistry.COMMUNITY_CENTER_MENU_TYPE.get(), containerId);
        this.market = market;
    }

    public CommunityCenterMenu(int containerId, @NotNull Inventory inventory, FriendlyByteBuf buf) {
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
