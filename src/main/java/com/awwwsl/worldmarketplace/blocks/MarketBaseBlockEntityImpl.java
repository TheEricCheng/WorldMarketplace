package com.awwwsl.worldmarketplace.blocks;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.ChunkPos;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MarketBaseBlockEntityImpl implements IMarketBaseBlockEntity, BlockUtils.ImplExclude {

    @Nullable
    private ChunkPos marketPos;

    @Override
    public @Nullable ChunkPos getMarketPos() {
        return marketPos;
    }

    @Override
    public void setMarketPos(@Nullable ChunkPos pos) {
        this.marketPos = pos;
    }

    @Contract("_ -> param1")
    public @NotNull CompoundTag load(@NotNull CompoundTag compoundTag) {
        if(compoundTag.contains("marketPos")) {
            this.marketPos = new ChunkPos(compoundTag.getLong("marketPos"));
        }
        return compoundTag;
    }

    @Contract("null -> new; !null -> param1")
    public @NotNull CompoundTag saveAdditional(@Nullable CompoundTag compoundTag) {
        if(compoundTag == null) {
            compoundTag = new CompoundTag();
        }
        if (marketPos != null) {
            compoundTag.putLong("marketPos", marketPos.toLong());
        }
        return compoundTag;
    }
}
