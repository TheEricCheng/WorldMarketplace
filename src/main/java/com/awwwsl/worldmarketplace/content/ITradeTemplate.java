package com.awwwsl.worldmarketplace.content;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface ITradeTemplate<T extends ITrade> {
    String getId();
    @NotNull @Contract("-> new")
    T createTrade();
}
