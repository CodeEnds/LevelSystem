package me.foxyg3n.levelsystem.utils;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

public class PlayerUtils {

    public static ItemStack getPlayerTool(Player player) {
        PlayerInventory inventory = player.getInventory();

        ItemStack itemInMainHand = inventory.getItemInMainHand();
        if (!itemInMainHand.getType().isAir()) return itemInMainHand;

        ItemStack itemInOffHand = inventory.getItemInOffHand();
        if (!itemInOffHand.getType().isAir()) return itemInOffHand;

        return null;
    }

}
