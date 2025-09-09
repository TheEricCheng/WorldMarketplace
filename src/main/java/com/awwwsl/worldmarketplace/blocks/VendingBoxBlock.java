package com.awwwsl.worldmarketplace.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class VendingBoxBlock extends HorizontalDirectionalBlock implements EntityBlock {
    public VendingBoxBlock() {
        super(Properties.of()
                .noOcclusion()
                .isViewBlocking(BlockUtils::statePredicateNever)
                .isSuffocating(BlockUtils::statePredicateNever)
        );
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    public static Item.Properties getItemProperties() {
        return new Item.Properties();
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.@NotNull Builder<Block, BlockState> blockBlockStateBuilder) {
        super.createBlockStateDefinition(blockBlockStateBuilder);
        blockBlockStateBuilder.add(FACING);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(@NotNull BlockPos p_153215_, @NotNull BlockState p_153216_) {
        return new CommunityCenterBlockEntity(p_153215_, p_153216_);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(@NotNull BlockPlaceContext blockPlaceContext) {
        var defaultState = super.getStateForPlacement(blockPlaceContext);
        if(defaultState == null) defaultState = this.defaultBlockState();
        return defaultState.setValue(FACING, blockPlaceContext.getHorizontalDirection().getOpposite());
    }
}
