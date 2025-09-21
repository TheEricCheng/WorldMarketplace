package com.awwwsl.worldmarketplace.blocks;

import com.awwwsl.worldmarketplace.BlockShapes;
import com.awwwsl.worldmarketplace.ModRegistry;
import com.awwwsl.worldmarketplace.WorldmarketplaceMod;
import lombok.val;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CommunityCenterBlock extends HorizontalDirectionalBlock implements EntityBlock {
    public CommunityCenterBlock() {
        super(Properties.of()
                .noOcclusion()
                .isViewBlocking(BlockUtils::statePredicateNever)
                .isSuffocating(BlockUtils::statePredicateNever)
        );
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(BlockUtils.MULTI_BLOCK_PART, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.@NotNull Builder<Block, BlockState> blockBlockStateBuilder) {
        super.createBlockStateDefinition(blockBlockStateBuilder);
        blockBlockStateBuilder.add(FACING);
        blockBlockStateBuilder.add(BlockUtils.MULTI_BLOCK_PART);
    }

    @SuppressWarnings("deprecation")
    @Override
    public @NotNull VoxelShape getShape(@NotNull BlockState blockState, @NotNull BlockGetter blockGetter, @NotNull BlockPos blockPos, @NotNull CollisionContext collisionContext) {
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 0 && blockState.getValue(FACING) == Direction.NORTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_NEG1_NEG1_0_NORTH;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 1 && blockState.getValue(FACING) == Direction.NORTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_0_NEG1_0_NORTH;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 2 && blockState.getValue(FACING) == Direction.NORTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_1_NEG1_0_NORTH;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 3 && blockState.getValue(FACING) == Direction.NORTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_NEG1_0_0_NORTH;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 4 && blockState.getValue(FACING) == Direction.NORTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_0_0_0_NORTH;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 5 && blockState.getValue(FACING) == Direction.NORTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_1_0_0_NORTH;

        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 0 && blockState.getValue(FACING) == Direction.SOUTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_NEG1_NEG1_0_SOUTH;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 1 && blockState.getValue(FACING) == Direction.SOUTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_0_NEG1_0_SOUTH;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 2 && blockState.getValue(FACING) == Direction.SOUTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_1_NEG1_0_SOUTH;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 3 && blockState.getValue(FACING) == Direction.SOUTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_NEG1_0_0_SOUTH;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 4 && blockState.getValue(FACING) == Direction.SOUTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_0_0_0_SOUTH;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 5 && blockState.getValue(FACING) == Direction.SOUTH) return BlockShapes.COMMUNITY_CENTER_OFFSET_1_0_0_SOUTH;

        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 0 && blockState.getValue(FACING) == Direction.WEST) return BlockShapes.COMMUNITY_CENTER_OFFSET_NEG1_NEG1_0_WEST;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 1 && blockState.getValue(FACING) == Direction.WEST) return BlockShapes.COMMUNITY_CENTER_OFFSET_0_NEG1_0_WEST;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 2 && blockState.getValue(FACING) == Direction.WEST) return BlockShapes.COMMUNITY_CENTER_OFFSET_1_NEG1_0_WEST;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 3 && blockState.getValue(FACING) == Direction.WEST) return BlockShapes.COMMUNITY_CENTER_OFFSET_NEG1_0_0_WEST;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 4 && blockState.getValue(FACING) == Direction.WEST) return BlockShapes.COMMUNITY_CENTER_OFFSET_0_0_0_WEST;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 5 && blockState.getValue(FACING) == Direction.WEST) return BlockShapes.COMMUNITY_CENTER_OFFSET_1_0_0_WEST;

        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 0 && blockState.getValue(FACING) == Direction.EAST) return BlockShapes.COMMUNITY_CENTER_OFFSET_NEG1_NEG1_0_EAST;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 1 && blockState.getValue(FACING) == Direction.EAST) return BlockShapes.COMMUNITY_CENTER_OFFSET_0_NEG1_0_EAST;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 2 && blockState.getValue(FACING) == Direction.EAST) return BlockShapes.COMMUNITY_CENTER_OFFSET_1_NEG1_0_EAST;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 3 && blockState.getValue(FACING) == Direction.EAST) return BlockShapes.COMMUNITY_CENTER_OFFSET_NEG1_0_0_EAST;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 4 && blockState.getValue(FACING) == Direction.EAST) return BlockShapes.COMMUNITY_CENTER_OFFSET_0_0_0_EAST;
        if(blockState.getValue(BlockUtils.MULTI_BLOCK_PART) == 5 && blockState.getValue(FACING) == Direction.EAST) return BlockShapes.COMMUNITY_CENTER_OFFSET_1_0_0_EAST;
        return BlockShapes.COMMUNITY_CENTER_OFFSET_0_0_0_NORTH;
    }
    @SuppressWarnings("deprecation")
    @Override
    public @NotNull RenderShape getRenderShape(@NotNull BlockState blockState) {
        var part = blockState.getValue(BlockUtils.MULTI_BLOCK_PART);
        if (part == 4) return RenderShape.MODEL;
        else return RenderShape.INVISIBLE;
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

    @SuppressWarnings("deprecation")
    @Override
    public void onRemove(@NotNull BlockState blockState, @NotNull Level level, @NotNull BlockPos blockPos, @NotNull BlockState newState, boolean isMoving) {
        val state = blockState.getValue(BlockUtils.MULTI_BLOCK_PART);
        var origin = blockPos;
        super.onRemove(blockState, level, blockPos, newState, isMoving);
        switch(state) {
            case 0 -> origin = blockPos;
            case 1 -> origin = blockPos.relative(blockState.getValue(FACING).getClockWise());
            case 2 -> origin = blockPos.relative(blockState.getValue(FACING).getClockWise(), 2);
            case 3 -> origin = blockPos.relative(Direction.UP);
            case 4 -> origin = blockPos.relative(Direction.UP).relative(blockState.getValue(FACING).getClockWise());
            case 5 -> origin = blockPos.relative(Direction.UP).relative(blockState.getValue(FACING).getClockWise(), 2);
            default -> throw new IllegalStateException("Unexpected value: " + state);
        }
        for(int dy = 0; dy >=-1; dy--) for(int dx = 0; dx <= 2; dx++) {
            BlockPos pos = origin.offset(0, dy, 0).relative(blockState.getValue(FACING).getCounterClockWise(), dx);
            if(pos.equals(blockPos)) continue;
            if(level.getBlockState(pos).getBlock() instanceof CommunityCenterBlock) {
                level.destroyBlock(pos, false);
            } else {
                WorldmarketplaceMod.LOGGER.warn("Community Center multi-block structure is broken at {}", pos);
            }
        }
    }

    public static class Item extends BlockItem {
        public Item() {
            super(ModRegistry.COMMUNITY_CENTER_BLOCK.get(), new Properties());
        }

        @Override
        public @NotNull InteractionResult place(@NotNull BlockPlaceContext context) {
            Level level = context.getLevel();
            Player player = context.getPlayer();
            BlockPos origin = context.getClickedPos();
            ItemStack stack = context.getItemInHand();

            if (player == null) return InteractionResult.FAIL;

            Direction facing = context.getHorizontalDirection().getOpposite();

            boolean canPlaceAll = true;
            for (int dx = -1; dx <= 1; dx++) for (int dy = 0; dy <= 2; dy++) {
                BlockPos pos = origin.offset(0, dy, 0).relative(facing.getClockWise(), dx);
                if (!level.getBlockState(pos).canBeReplaced(context)) {
                    canPlaceAll = false;
                    break;
                }
            }
            if (!canPlaceAll) return InteractionResult.FAIL;

            BlockState baseState = this.getBlock().defaultBlockState();
            if (baseState.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
                baseState = baseState.setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
            }

            int partIndex = 0;
            // multi_block_part
            // 0 1 2
            // 3 4 5
            for (int dy = 1; dy >= 0; dy--) for (int dx = 1; dx >= -1; dx--) {
                BlockPos pos = origin.offset(0, dy, 0).relative(facing.getClockWise(), dx);

                baseState = baseState.setValue(BlockUtils.MULTI_BLOCK_PART, partIndex);
                level.setBlock(pos, baseState, 3);

                BlockState state = level.getBlockState(pos);
                BlockEntity tile = level.getBlockEntity(pos);
                if (tile != null) {
                    state.getBlock().setPlacedBy(level, pos, state, player, stack);
                }
                partIndex++;
            }

            SoundType sound = baseState.getSoundType(level, origin, player);
            level.playSound(player, origin, sound.getPlaceSound(), SoundSource.BLOCKS,
                    (sound.getVolume() + 1.0F) / 2.0F, sound.getPitch() * 0.8F);
            level.gameEvent(GameEvent.BLOCK_PLACE, origin, GameEvent.Context.of(player, baseState));

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }

            return InteractionResult.sidedSuccess(level.isClientSide);
        }
    }
}
