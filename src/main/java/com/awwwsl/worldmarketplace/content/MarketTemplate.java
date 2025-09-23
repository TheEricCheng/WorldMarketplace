package com.awwwsl.worldmarketplace.content;

import lombok.*;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public final class MarketTemplate {
    private String id;
    private String villageName;
    private Set<String> itemTradeTemplateId;
    private Set<String> fluidTradeTemplateId;

    public Market createMarket(@NotNull NamePool namePool) {
        val market = new Market();
        market.setName(villageName); // Poll name from namePool
        return market;
    }

    @NotNull
    public static List<MarketTemplate> newDefault() {
        return List.of(
            new MarketTemplate("desert_village_market", "minecraft:village_desert", Set.of("desert_coal_selling"), Set.of("desert_water_buying"))
        );
    }
}
