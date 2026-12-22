package me.foxyg3n.levelsystem.commands;

import dev.jorel.commandapi.CommandAPICommand;
import me.foxyg3n.levelsystem.LevelSystem;
import me.foxyg3n.levelsystem.utils.Messenger;

import java.util.logging.Level;

public class LevelSystemCommand extends Command {

    public LevelSystemCommand() {
        command = new CommandAPICommand("levelsystem")
                .withPermission("levelsystem.command.reload")
                .withSubcommands(reload());
    }

    private CommandAPICommand reload() {
        return new CommandAPICommand("reload")
                .withPermission("levelsystem.command.reload")
                .executes((sender, args) -> {
                    try {
                        LevelSystem.getInstance().reloadPluginConfig();
                        Messenger.sendMessage(sender, "&aPomyślnie przeładowano konfigurację LevelSystem!");
                    } catch (Exception e) {
                        LevelSystem.getPluginLogger().log(Level.SEVERE, "Błąd podczas przeładowywania config.yml", e);
                        Messenger.sendMessage(sender, "&cBłąd podczas przeładowywania konfiguracji! Sprawdź konsolę.");
                    }
                });
    }

}
