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
    private final List<ItemTrade> itemTrades;
    private final List<FluidTrade> fluidTrades;

    public void addItemTrade(ItemTrade trade) {
        this.itemTrades.add(trade);
    }

    public void addFluidTrade(FluidTrade trade) {
        this.fluidTrades.add(trade);
    }

    public void addItemTrades(final List<ItemTrade> trades) {
        this.itemTrades.addAll(trades);
    }

    public void addFluidTrades(final List<FluidTrade> trades) {
        this.fluidTrades.addAll(trades);
    }

    public Market() {
        this.itemTrades = new ArrayList<>();
        this.fluidTrades = new ArrayList<>();
    }

    public @NotNull List<ItemTrade> getItemTrades() {
        return itemTrades;
    }

    public @NotNull List<FluidTrade> getLiquidTrades() {
        return fluidTrades;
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
