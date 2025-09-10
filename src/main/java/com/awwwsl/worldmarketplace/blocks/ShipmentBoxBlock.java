package com.awwwsl.worldmarketplace.blocks;

import com.awwwsl.worldmarketplace.BlockShapes;
import com.google.common.collect.ImmutableMap;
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
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

public class ShipmentBoxBlock extends HorizontalDirectionalBlock implements EntityBlock {
    public ShipmentBoxBlock() {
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
    protected @NotNull ImmutableMap<BlockState, VoxelShape> getShapeForEachState(@NotNull Function<BlockState, VoxelShape> p_152459_) {
        return ImmutableMap.<BlockState, VoxelShape>builder()
                .put(this.defaultBlockState().setValue(FACING, Direction.NORTH), BlockShapes.SHIPMENT_BOX_NORTH)
                .put(this.defaultBlockState().setValue(FACING, Direction.EAST), BlockShapes.SHIPMENT_BOX_EAST)
                .put(this.defaultBlockState().setValue(FACING, Direction.SOUTH), BlockShapes.SHIPMENT_BOX_SOUTH)
                .put(this.defaultBlockState().setValue(FACING, Direction.WEST), BlockShapes.SHIPMENT_BOX_WEST)
                .build();
    }

    @Override
    public @Nullable BlockState getStateForPlacement(@NotNull BlockPlaceContext blockPlaceContext) {
        var defaultState = super.getStateForPlacement(blockPlaceContext);
        if(defaultState == null) defaultState = this.defaultBlockState();
        return defaultState.setValue(FACING, blockPlaceContext.getHorizontalDirection().getOpposite());
    }
    @Override
    protected void createBlockStateDefinition(StateDefinition.@NotNull Builder<Block, BlockState> blockBlockStateBuilder) {
        super.createBlockStateDefinition(blockBlockStateBuilder);
        blockBlockStateBuilder.add(FACING);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(@NotNull BlockPos blockPos, @NotNull BlockState blockState) {
        return new ShipmentBoxBlockEntity(blockPos, blockState);
    }
}
