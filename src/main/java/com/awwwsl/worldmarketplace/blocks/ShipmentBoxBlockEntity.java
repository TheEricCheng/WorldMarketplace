package com.awwwsl.worldmarketplace.blocks;

import com.awwwsl.worldmarketplace.ModRegistry;
import com.awwwsl.worldmarketplace.menus.ShipmentBoxMenu;
import com.simibubi.create.content.logistics.box.PackageItem;
import lombok.experimental.Delegate;
import lombok.val;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.items.IItemHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ShipmentBoxBlockEntity extends BlockEntity implements MenuProvider, IMarketBaseBlockEntity {
    @Delegate(excludes = BlockUtils.ImplExclude.class)
    private final MarketBaseBlockEntityImpl marketBase = new MarketBaseBlockEntityImpl();

    @Override
    protected void saveAdditional(@NotNull CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        marketBase.saveAdditional(compoundTag);
    }

    @Override
    public void load(@NotNull CompoundTag compoundTag) {
        super.load(compoundTag);
        marketBase.load(compoundTag);
    }

    public ShipmentBoxBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModRegistry.SHIPMENT_BOX_BLOCK_ENTITY.get(), blockPos, blockState);
    }

    @Override
    public @NotNull Component getDisplayName() {
        return Component.literal("Shipment Box"); // TODO: translate
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, @NotNull Inventory inventory, @NotNull Player player) {
        val market = this.getMarket();
        if(market == null) return null;
        return new ShipmentBoxMenu(containerId, inventory, market);
    }

    @Override
    public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side) {
        if(cap == ForgeCapabilities.ITEM_HANDLER) {
            return LazyOptional.of(() -> ITEM_HANDLER).cast();
        }
        else if(cap == ForgeCapabilities.FLUID_HANDLER) {
            return LazyOptional.of(() -> FLUID_HANDLER).cast();
        }
        return LazyOptional.empty();
    }

    private static final ShipmentBoxFluidHandler FLUID_HANDLER = new ShipmentBoxFluidHandler();
    private static final ShipmentBoxItemHandler ITEM_HANDLER = new ShipmentBoxItemHandler();
}

class ShipmentBoxFluidHandler implements IFluidHandler {

    @Override
    public int getTanks() {
        return 4;
    }

    @Override
    public @NotNull FluidStack getFluidInTank(int tank) {
        return FluidStack.EMPTY;
    }

    @Override
    public int getTankCapacity(int tank) {
        return Integer.MAX_VALUE;
    }

    @Override
    public boolean isFluidValid(int tank, @NotNull FluidStack stack) {
        return false;
    }

    @Override
    public int fill(FluidStack resource, FluidAction action) {
        return 0;
    }

    @Override
    public @NotNull FluidStack drain(FluidStack resource, FluidAction action) {
        return FluidStack.EMPTY;
    }

    @Override
    public @NotNull FluidStack drain(int maxDrain, FluidAction action) {
        return FluidStack.EMPTY;
    }
}

class ShipmentBoxItemHandler implements IItemHandler {
    @Override
    public int getSlots() {
        return 4;
    }

    @Override
    public @NotNull ItemStack getStackInSlot(int slot) {
        return ItemStack.EMPTY;
    }

    @Override
    public @NotNull ItemStack insertItem(int slot, @NotNull ItemStack stack, boolean simulate) {
        if(stack.getItem() instanceof PackageItem) {
            val contents = PackageItem.getContents(stack);
        }
        // TODO: implement
        return stack;
    }

    @Override
    public @NotNull ItemStack extractItem(int slot, int amount, boolean simulate) {
        return ItemStack.EMPTY;
    }

    @Override
    public int getSlotLimit(int slot) {
        return Integer.MAX_VALUE;
    }

    @Override
    public boolean isItemValid(int slot, @NotNull ItemStack stack) {
        if(stack.getItem() instanceof PackageItem) {
            return true;
        }
        return isItemValidInternal(stack);
    }

    private boolean isItemValidInternal(@NotNull ItemStack stack) {
        return false; // TODO: implement
    }
}
