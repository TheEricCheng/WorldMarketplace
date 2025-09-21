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
public class FluidTradeTemplate implements ITradeTemplate<FluidTrade> {
    private String id;
    private String fluidName;
    private int level;
    private BigDecimal price;
    private boolean isSell;

    @Contract("-> new")
    @Override
    public @NotNull FluidTrade createTrade() {
        return new FluidTrade();
    }

    public static List<FluidTradeTemplate> newDefault() {
        return List.of(
            new FluidTradeTemplate("desert_water_buying", "minecraft:water", 1, new BigDecimal("1.0"), false)
        );
    }

}
