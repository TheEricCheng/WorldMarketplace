package com.awwwsl.worldmarketplace.blocks;

import com.awwwsl.worldmarketplace.ModRegistry;
import com.awwwsl.worldmarketplace.menus.CommunityCenterMenu;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Delegate;
import lombok.val;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CommunityCenterBlockEntity extends BlockEntity implements MenuProvider, IMarketBaseBlockEntity {
    @Delegate(excludes = BlockUtils.ImplExclude.class)
    private final MarketBaseBlockEntityImpl marketBase = new MarketBaseBlockEntityImpl();

    @Getter
    @Setter
    private BlockPos controllerBlockPos;
    public CommunityCenterBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModRegistry.COMMUNITY_CENTER_ENTITY.get(), blockPos, blockState);
    }


    @Override
    public void load(@NotNull CompoundTag compoundTag) {
        super.load(compoundTag);
        marketBase.load(compoundTag);
        if (compoundTag.contains("controller")) {
            controllerBlockPos = BlockPos.of(compoundTag.getLong("controller"));
        }
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        marketBase.saveAdditional(compoundTag);
        if(controllerBlockPos != null) {
            compoundTag.putLong("controller", controllerBlockPos.asLong());
        }
    }

    @Override
    public @NotNull Component getDisplayName() {
        return Component.literal("Community Center"); // TODO: translate
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, @NotNull Inventory inventory, @NotNull Player player) {
        val market = this.getMarket();
        if(market == null) return null;
        return new CommunityCenterMenu(containerId, inventory, market);
    }
}
