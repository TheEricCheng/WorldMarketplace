package com.awwwsl.worldmarketplace.content;

import lombok.*;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.List;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ItemTradeTemplate implements ITradeTemplate<ItemTrade> {
    private String id;
    private String itemName;
    private int level;
    private BigDecimal basePrice;
    private BigDecimal priceOffset;
    private boolean isSell;
    @Contract("-> new")
    @Override
    public @NotNull ItemTrade createTrade() {
        return new ItemTrade();
    }

    public static List<ItemTradeTemplate> newDefault() {
        return List.of(
            new ItemTradeTemplate("desert_coal_selling", "minecraft:coal", 1, new BigDecimal("3.8"), new BigDecimal("0.6"), true)
        );
    }
}
