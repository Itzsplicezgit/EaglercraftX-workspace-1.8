package net.minecraft.server;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ChatComponentText;

public class ModLoad {

    public static void onPlayerJoin(EntityPlayerMP player) {
        if (player == null) return;

        player.addChatMessage(new ChatComponentText("§f--------------------------------------------------"));
        player.addChatMessage(new ChatComponentText("§f"));
        player.addChatMessage(new ChatComponentText("§fHylex mods loaded:"));
        player.addChatMessage(new ChatComponentText("§fTotal: §a6"));
        player.addChatMessage(new ChatComponentText("§fWatching Birch: Buttercup_irl"));
        player.addChatMessage(new ChatComponentText("§fScissor Shears: Buttercup_irl"));
        player.addChatMessage(new ChatComponentText("§fDark Fantasy Visuals: Starfish Studios"));
        player.addChatMessage(new ChatComponentText("§fMore Mob Variants: Nyuppo"));
        player.addChatMessage(new ChatComponentText("§fVariants and Ventures: Faboslav"));
        player.addChatMessage(new ChatComponentText("§fFarmer's Delight: VectorWing"));
        player.addChatMessage(new ChatComponentText("§f"));
        player.addChatMessage(new ChatComponentText("§f--------------------------------------------------"));
    }
}