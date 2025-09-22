package com.awwwsl.worldmarketplace.content;

import lombok.*;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public final class MarketTemplate {
    private String id;
    private String villageName;
    private List<String> tradeTemplateId;

    public Market createMarket(@NotNull NamePool namePool) {
        val market = new Market();
        market.setName(villageName); // Poll name from namePool
        return market;
    }

    @NotNull
    public static List<MarketTemplate> newDefault() {
        return List.of(
            new MarketTemplate("desert_village_market", "minecraft:village_desert", List.of("desert_coal_selling", "desert_water_buying"))
        );
    }
}
