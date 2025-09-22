package com.awwwsl.worldmarketplace;

import com.awwwsl.worldmarketplace.content.FluidTradeTemplate;
import com.awwwsl.worldmarketplace.content.ItemTradeTemplate;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import lombok.val;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;

@Mod.EventBusSubscriber(modid = WorldmarketplaceMod.MODID)
public class ModCommands {
    private ModCommands() {
    }

    @SubscribeEvent
    public static void register(@NotNull RegisterCommandsEvent event) {
        val dispatcher = event.getDispatcher();
        dispatcher.register(
                commandWorldmarketplace()
        );
    }

    public static LiteralArgumentBuilder<CommandSourceStack> commandWorldmarketplace() {
        return Commands.literal("worldmarketplace")
                .then(commandBalance())
                .then(commandDebug());
    }

    private static ArgumentBuilder<CommandSourceStack, ?> commandDebug() {
        return Commands.literal("debug").requires(ModCommands::HasPermission)
                .then(Commands.literal("dump_market_template").requires(ModCommands::HasPermission).executes(ctx -> {
                    ctx.getSource().sendSuccess(() -> Component.literal(ModConfig.MarketConfig.marketTemplate.toString()), false);
                    return 1;
                }))
                .then(Commands.literal("dump_trade_template").requires(ModCommands::HasPermission)
                        .executes(ctx -> {
                            ctx.getSource().sendSuccess(() -> Component.literal(ModConfig.MarketConfig.tradeTemplates.toString()), false);
                            return 1;
                        })
                    .then(Commands.literal("item").requires(ModCommands::HasPermission).executes(ctx -> {
                        ctx.getSource().sendSuccess(() -> Component.literal(ModConfig.MarketConfig.tradeTemplates.stream().filter(e -> e instanceof ItemTradeTemplate).map(e -> (ItemTradeTemplate) e).toList().toString()), false);
                        return 1;
                    }))
                    .then(Commands.literal("fluid").requires(ModCommands::HasPermission).executes(ctx -> {
                        ctx.getSource().sendSuccess(() -> Component.literal(ModConfig.MarketConfig.tradeTemplates.stream().filter(e -> e instanceof FluidTradeTemplate).map(e -> (FluidTradeTemplate) e).toList().toString()), false);
                        return 1;
                    }))
                ).then(Commands.literal("dump_all_markets").requires(ModCommands::HasPermission).executes(ctx -> {
                    val player = ctx.getSource().getPlayer();
                    if(player == null) {
                        ctx.getSource().sendFailure(Component.literal("This command can only be run by a player"));
                        return 0;
                    }
                    val markets = ModSavedData.get(player.serverLevel()).getMarkets();
                    ctx.getSource().sendSuccess(() -> Component.literal("Markets: " + markets.toString()), false);
                    return 1;
                }))
                .then(Commands.literal("dump_market_at_this_chunk").requires(ModCommands::HasPermission).executes(ctx -> {
                    val player = ctx.getSource().getPlayer();
                    if(player == null) {
                        ctx.getSource().sendFailure(Component.literal("This command can only be run by a player"));
                        return 0;
                    }
                    val chunkPos = player.chunkPosition();
                    val markets = ModSavedData.get(player.serverLevel()).getMarkets();
                    if(markets.containsKey(chunkPos)) {
                        ctx.getSource().sendSuccess(() -> Component.literal("Market found at this chunk: " + markets.get(chunkPos).toString()), false);
                    } else {
                        ctx.getSource().sendSuccess(() -> Component.literal("No market found at this chunk."), false);
                    }
                    return 1;
                }));
    }

    private static ArgumentBuilder<CommandSourceStack, ?> commandBalance() {
        return Commands.literal("balance")
                .then(balanceGetCommand())
                .then(balanceResetCommand())
                .then(balanceSetCommand());
    }

    private static ArgumentBuilder<CommandSourceStack, ?> balanceGetCommand() {
        return Commands.literal("get")
                .executes(context -> {
                    val player = context.getSource().getPlayerOrException();
                    val balance = WorldmarketplaceMod.GLOBAL_ECONOMY_MANAGER.getBalance(player.getUUID());
                    context.getSource().sendSuccess(
                            () -> Component.literal("Your balance is: " + WorldmarketplaceMod.DECIMAL_FORMAT.format(balance)),
                            false
                    );
                    return 1;
                })
                .then(Commands.argument("player", EntityArgument.player())
                        .requires(src -> src.hasPermission(2))
                        .executes(context -> {
                            val player = EntityArgument.getPlayer(context, "player");
                            val balance = WorldmarketplaceMod.GLOBAL_ECONOMY_MANAGER.getBalance(player.getUUID());
                            context.getSource().sendSuccess(
                                    () -> Component.literal(player.getName().getString() + "'s balance is: " + WorldmarketplaceMod.DECIMAL_FORMAT.format(balance)),
                                    false
                            );
                            return 1;
                        }));
    }

    private static ArgumentBuilder<CommandSourceStack, ?> balanceResetCommand() {
        return Commands.literal("reset")
                .requires(source -> source.hasPermission(2))
                .executes(context -> {
                    val player = context.getSource().getPlayerOrException();
                    WorldmarketplaceMod.GLOBAL_ECONOMY_MANAGER.setBalance(player.getUUID(), ModConfig.getStartBalanceValue());
                    return 1;
                });
    }

    private static ArgumentBuilder<CommandSourceStack, ?> balanceSetCommand() {
        return Commands.literal("set")
                .requires(src -> src.hasPermission(2))
                .then(Commands.argument("amount", StringArgumentType.greedyString())
                        .requires(source -> source.hasPermission(2))
                        .executes(context -> {
                            val player = context.getSource().getPlayerOrException();
                            val amountStr = StringArgumentType.getString(context, "amount");
                            try {
                                val amount = new BigDecimal(amountStr);
                                if (amount.compareTo(BigDecimal.ZERO) < 0) {
                                    context.getSource().sendFailure(Component.literal("Amount must be non-negative"));
                                    return 0;
                                }
                                WorldmarketplaceMod.GLOBAL_ECONOMY_MANAGER.setBalance(player.getUUID(), amount);
                                context.getSource().sendSuccess(
                                        () -> Component.literal("Set balance of " + player.getName().getString() +
                                                " to " + WorldmarketplaceMod.DECIMAL_FORMAT.format(amount)),
                                        true
                                );
                                return 1;
                            } catch (NumberFormatException e) {
                                context.getSource().sendFailure(Component.literal("Invalid amount: " + amountStr));
                                return 0;
                            }
                        })
                );
    }

    private static boolean HasPermission(CommandSourceStack source) {
        return source.hasPermission(2);
    }
}
