package com.awwwsl.worldmarketplace.client;

import com.awwwsl.worldmarketplace.WorldmarketplaceMod;
import lombok.val;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static com.awwwsl.worldmarketplace.WorldmarketplaceMod.MODID;

@Mod.EventBusSubscriber(modid = MODID)
public class HudRenderer {
    @SubscribeEvent
    public static void onClientRenderGUI(RenderGuiEvent.Post event) {
        if(Minecraft.getInstance().options.renderDebug) {
            return;
        }
        val player = Minecraft.getInstance().player;
        val font = Minecraft.getInstance().font;
        if (player != null) {
            val graphics = event.getGuiGraphics();
            graphics.drawString(font, Component.literal(WorldmarketplaceMod.DECIMAL_FORMAT.format(WorldmarketplaceClientMod.getBalance())), 10, 10, 0xFFFFFF);
        }
    }
}
