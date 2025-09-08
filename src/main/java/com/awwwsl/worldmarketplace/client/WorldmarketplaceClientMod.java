package com.awwwsl.worldmarketplace.client;

import com.awwwsl.worldmarketplace.ModRegistry;
import lombok.Getter;
import lombok.Setter;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import java.math.BigDecimal;

import static com.awwwsl.worldmarketplace.WorldmarketplaceMod.MODID;

@Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class WorldmarketplaceClientMod {

    @Getter
    @Setter
    private static BigDecimal balance = BigDecimal.ZERO;
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        ModRegistry.clientRegister();
    }

}
