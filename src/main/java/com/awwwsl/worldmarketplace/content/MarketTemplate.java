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

    public Market createMarket(MarketCreateContext marketCreateContext, @NotNull NamePool namePool) {
        val market = new Market();

        return market;
    }

    @NotNull
    public static List<MarketTemplate> newDefault() {
        return List.of(
            new MarketTemplate("desert_village_market", "minecraft:village_desert", List.of("desert_coal_selling"))
        );
    }
}
