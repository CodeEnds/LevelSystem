package me.foxyg3n.levelsystem.events;

import me.foxyg3n.levelsystem.level.PlayerLevelInfo;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.util.Ticks;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.player.PlayerEvent;
import org.jetbrains.annotations.NotNull;

public class LevelUpEvent extends PlayerEvent {

    private static final HandlerList HANDLERS = new HandlerList();

    private final PlayerLevelInfo playerLevelInfo;

    public LevelUpEvent(Player player, PlayerLevelInfo playerLevelInfo) {
        super(player);
        this.playerLevelInfo = playerLevelInfo;
        if (player != null) {
            player.playSound(
                    player.getLocation(),
                    Sound.ENTITY_PLAYER_LEVELUP,
                    1.0f,
                    1.0f
            );
            player.getWorld().spawnParticle(
                    Particle.TOTEM_OF_UNDYING,
                    player.getLocation().add(0, 1, 0),
                    30,
                    0.5, 1.0, 0.5,
                    0.2
            );
            player.showTitle(Title.title(
                    Component.text("NOWY ", NamedTextColor.YELLOW)
                            .append(Component.text("POZIOM!", NamedTextColor.GOLD)),
                    Component.empty(),
                    Title.Times.times(
                            Ticks.duration(10),
                            Ticks.duration(60),
                            Ticks.duration(10)
                    )
            ));
        }
    }

    public PlayerLevelInfo getPlayerLevelInfo() {
        return playerLevelInfo;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

}
