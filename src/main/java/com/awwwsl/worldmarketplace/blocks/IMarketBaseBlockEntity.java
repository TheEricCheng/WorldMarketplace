package com.awwwsl.worldmarketplace.blocks;

import com.awwwsl.worldmarketplace.ModSavedData;
import com.awwwsl.worldmarketplace.content.Market;
import lombok.val;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

public interface IMarketBaseBlockEntity {
    @Nullable
    ChunkPos getMarketPos();
    void setMarketPos(@Nullable ChunkPos pos);
    default @Nullable Market getMarket() {
        val pos = getMarketPos();
        if(pos == null) {
            return null;
        }
        return ModSavedData.get((ServerLevel)((BlockEntity) this).getLevel()).getMarkets().get(pos);
    }
}
