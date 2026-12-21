package me.foxyg3n.levelsystem.utils;

import io.lumine.mythic.api.MythicProvider;
import io.lumine.mythic.api.adapters.AbstractLocation;
import io.lumine.mythic.api.mobs.MythicMob;
import io.lumine.mythic.bukkit.MythicBukkit;
import io.lumine.mythic.bukkit.utils.serialize.Position;
import io.lumine.mythic.core.drops.DropTable;
import io.lumine.mythic.core.mobs.ActiveMob;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

import java.util.Optional;

public class MythicUtils {

    public static Optional<ActiveMob> getFromEntity(Entity entity) {
        return MythicBukkit.inst().getMobManager().getActiveMob(entity.getUniqueId());
    }

    public static Optional<MythicMob> getMythicMob(String name) {
        return MythicProvider.get().getMobManager().getMythicMob(name);
    }

    public static Optional<DropTable> getDropTable(String name) {
        return MythicProvider.get().getDropManager().getDropTable(name);
    }

    public static AbstractLocation toAbstractLocation(Location location) {
        return new AbstractLocation(Position.of(location));
    }

}
