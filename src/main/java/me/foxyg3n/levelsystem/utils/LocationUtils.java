package me.foxyg3n.levelsystem.utils;

import org.bukkit.Location;

public class LocationUtils {

    public static Location fixToCenter(Location location) {
        double x = Math.floor(location.getX()) + 0.5;
        double z = Math.floor(location.getZ()) + 0.5;
        location.setX(x);
        location.setZ(z);
        return location;
    }

}
