package me.foxyg3n.levelsystem.listeners;

import me.foxyg3n.levelsystem.LevelSystem;
import me.foxyg3n.levelsystem.utils.EventHelper;
import me.foxyg3n.levelsystem.utils.LocationUtils;
import me.foxyg3n.levelsystem.utils.PlayerUtils;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Map;

public class BlockBreakListener implements Listener {

    private static final Map<Material, Double> blocks = LevelSystem.getInstance().getPluginConfig().blocks;

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        Block block = event.getBlock();

        if (!blocks.containsKey(block.getType())) return;

        ItemStack tool = PlayerUtils.getPlayerTool(player);
        if (tool == null || tool.getEnchantments().containsKey(Enchantment.SILK_TOUCH)) return;

        Location blockLocation = LocationUtils.fixToCenter(block.getLocation());
        Double expFromBlock = blocks.get(block.getType());
        EventHelper.handleExpGain(player, blockLocation, expFromBlock);
    }

}
