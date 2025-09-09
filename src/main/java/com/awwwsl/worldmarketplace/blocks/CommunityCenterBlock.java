package com.awwwsl.worldmarketplace.blocks;

import com.awwwsl.worldmarketplace.ModRegistry;
import lombok.val;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CommunityCenterBlock extends HorizontalDirectionalBlock implements EntityBlock {
    public CommunityCenterBlock() {
        super(Properties.of()
                .noOcclusion()
                .isViewBlocking(BlockUtils::statePredicateNever)
                .isSuffocating(BlockUtils::statePredicateNever)
        );
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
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

    @SuppressWarnings("deprecation")
    @Override
    public void onRemove(@NotNull BlockState blockState, @NotNull Level level, @NotNull BlockPos blockPos, @NotNull BlockState newState, boolean isMoving) {
        if(level.getBlockEntity(blockPos) instanceof CommunityCenterBlockEntity blockEntity) {
            val pos = blockEntity.getControllerBlockPos();
        }
        super.onRemove(blockState, level, blockPos, newState, isMoving);
    }

    public static class Item extends BlockItem {
        public Item() {
            super(ModRegistry.COMMUNITY_CENTER_BLOCK.get(), new Item.Properties());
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

            for (int dx = -1; dx <= 1; dx++) for (int dy = 0; dy <= 2; dy++) {
                BlockPos pos = origin.offset(0, dy, 0).relative(facing.getClockWise(), dx);

                level.setBlock(pos, baseState, 3);

                BlockState state = level.getBlockState(pos);
                BlockEntity tile = level.getBlockEntity(pos);
                if (tile != null) {
                    state.getBlock().setPlacedBy(level, pos, state, player, stack);
                }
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