package com.awwwsl.worldmarketplace.content;

import lombok.Getter;
import lombok.ToString;
import net.minecraft.nbt.CompoundTag;

@ToString
public final class ItemTrade implements ITrade, ICompoundTagSerializable<ItemTrade> {

    @Getter
    private boolean isSellTrade;

    @Override
    public ItemTrade read(CompoundTag compoundTag) {
        return null;
    }

    @Override
    public CompoundTag write(CompoundTag compoundTag) {
        return null;
    }
}
