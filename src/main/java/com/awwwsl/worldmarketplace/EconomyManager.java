package com.awwwsl.worldmarketplace;

import com.awwwsl.worldmarketplace.client.WorldmarketplaceClientMod;
import lombok.val;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Supplier;

@Mod.EventBusSubscriber(modid = WorldmarketplaceMod.MODID)
public class EconomyManager {
    private ModSavedData getBalanceSavedData() {
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null) {
            throw new IllegalStateException("Server is not running");
        }
        val level = server.overworld();
        return ModSavedData.get(level);
    }
    public BigDecimal getBalance(UUID uuid) {
        return getBalanceSavedData().getBalances().getOrDefault(uuid, BigDecimal.ZERO);
    }

    public void setBalance(UUID uuid, BigDecimal balance) {
        val savedData = getBalanceSavedData();
        val old = savedData.getBalances().put(uuid, balance);
        if (old == null || old.compareTo(balance) != 0) {
            val players = ServerLifecycleHooks.getCurrentServer().getPlayerList();
            players.getPlayers().stream()
                    .filter(p -> p.getUUID().equals(uuid))
                    .findFirst()
                    .ifPresent(player -> {
                        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new BalanceSyncPackage(balance.toString()));
                    });
        }
        savedData.setDirty();
    }

    public record BalanceSyncPackage(String balance) {
        public static void encode(@NotNull BalanceSyncPackage msg, @NotNull FriendlyByteBuf buf) {
            buf.writeUtf(msg.balance);
        }

        @Contract("_ -> new")
        public static @NotNull BalanceSyncPackage decode(@NotNull FriendlyByteBuf buf) {
            return new BalanceSyncPackage(buf.readUtf(32767));
        }

        public static void handle(BalanceSyncPackage msg, @NotNull Supplier<NetworkEvent.Context> ctx) {
            ctx.get().enqueueWork(() -> {
                WorldmarketplaceClientMod.setBalance(new BigDecimal(msg.balance));
            });
            ctx.get().setPacketHandled(true);
        }
    }

    @SubscribeEvent
    public static void onPlayerLoginEvent(net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent event) {
        val player =(ServerPlayer)event.getEntity();
        val balance = WorldmarketplaceMod.GLOBAL_ECONOMY_MANAGER.getBalance(player.getUUID());
        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new BalanceSyncPackage(balance.toString()));
    }
}
