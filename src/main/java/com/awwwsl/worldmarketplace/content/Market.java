package com.awwwsl.worldmarketplace.content;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.val;
import net.minecraft.nbt.CompoundTag;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

@ToString
public class Market implements ICompoundTagSerializable<Market> {
    @Getter
    @Setter
    private String name;
    private final List<ITrade> trades;

    public void addTrade(ITrade trade) {
        this.trades.add(trade);
    }

    public void addTrades(final List<ITrade> trades) {
        this.trades.addAll(trades);
    }

    public Market() {
        this.trades = new ArrayList<>();
    }

    public @NotNull List<ItemTrade> getItemTrades() {
        return trades.stream()
                .filter(trade -> trade instanceof ItemTrade)
                .map(trade -> (ItemTrade) trade)
                .toList();
    }
    public @NotNull List<FluidTrade> getLiquidTrades() {
        return trades.stream()
                .filter(trade -> trade instanceof FluidTrade)
                .map(trade -> (FluidTrade) trade)
                .toList();
    }

    @Override
    public Market read(CompoundTag compoundTag) {
        this.setName(compoundTag.getString("name"));
        for(val tag : compoundTag.getList("trades", CompoundTag.TAG_COMPOUND)) {
            val compound = (CompoundTag) tag;
        }
        return this;
    }

    public static Market fromCompound(CompoundTag compoundTag) {
        return new Market().read(compoundTag);
    }

    @Override
    public CompoundTag write(CompoundTag compoundTag) {
        compoundTag.putString("name", this.getName());
        return compoundTag;
    }
}
