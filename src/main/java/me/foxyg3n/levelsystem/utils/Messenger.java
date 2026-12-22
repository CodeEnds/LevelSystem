package me.foxyg3n.levelsystem.utils;

import me.foxyg3n.levelsystem.LevelSystem;
import me.foxyg3n.levelsystem.config.Config;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Messenger {

    public static void sendMessage(Player player, String message) {
        sendMessage((CommandSender) player, message);
    }

    public static void sendMessage(CommandSender sender, String message) {
        Config config = LevelSystem.getInstance().getPluginConfig();
        String prefix = config != null && config.prefix != null ? config.prefix : "";
        if (!prefix.isEmpty() && !prefix.endsWith(" ")) {
            prefix = prefix + " ";
        }
        String normalized = (prefix + message).replace('§', '&');
        sender.sendMessage(LegacyComponentSerializer.legacyAmpersand().deserialize(normalized));
    }

}
