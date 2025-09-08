package com.awwwsl.worldmarketplace;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public class ModNetwork {
    public static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
        ResourceLocation.parse(WorldmarketplaceMod.MODID + ":main_channel"),
        () -> PROTOCOL_VERSION,
        PROTOCOL_VERSION::equals,
        PROTOCOL_VERSION::equals
    );

    @SuppressWarnings("UnusedAssignment")
    public static void register() {
        int id = 0;
        CHANNEL.registerMessage(
            id++,
            EconomyManager.BalanceSyncPackage.class,
            EconomyManager.BalanceSyncPackage::encode,
            EconomyManager.BalanceSyncPackage::decode,
            EconomyManager.BalanceSyncPackage::handle
        );
    }
}
