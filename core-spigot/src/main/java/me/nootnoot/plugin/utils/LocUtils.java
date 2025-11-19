package me.nootnoot.plugin.utils;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.Vector;

public class LocUtils {

    public static Location clone(Location loc) {
        return loc == null ? null : loc.clone();
    }

    public static double distance2D(Location a, Location b) {
        if (!sameWorld(a, b)) return Double.MAX_VALUE;
        double dx = a.getX() - b.getX();
        double dz = a.getZ() - b.getZ();
        return Math.sqrt(dx * dx + dz * dz);
    }

    public static double distance3D(Location a, Location b) {
        if (!sameWorld(a, b)) return Double.MAX_VALUE;
        return a.distance(b);
    }

    public static boolean sameWorld(Location a, Location b) {
        if (a == null || b == null) return false;
        return a.getWorld().equals(b.getWorld());
    }

    public static Location add(Location loc, double x, double y, double z) {
        return loc.clone().add(x, y, z);
    }

    public static Location subtract(Location loc, double x, double y, double z) {
        return loc.clone().subtract(x, y, z);
    }

    public static Location center(Location loc) {
        return new Location(loc.getWorld(),
                Math.floor(loc.getX()) + 0.5,
                Math.floor(loc.getY()),
                Math.floor(loc.getZ()) + 0.5,
                loc.getYaw(),
                loc.getPitch());
    }

    public static Vector direction(Location from, Location to) {
        return to.clone().subtract(from).toVector().normalize();
    }

    public static Location midpoint(Location a, Location b) {
        if (!sameWorld(a, b)) return null;
        return new Location(a.getWorld(),
                (a.getX() + b.getX()) / 2,
                (a.getY() + b.getY()) / 2,
                (a.getZ() + b.getZ()) / 2,
                a.getYaw(),
                a.getPitch());
    }

    public static boolean withinRadius(Location a, Location b, double radius) {
        return distance3D(a, b) <= radius;
    }

    public static boolean withinBox(Location loc, Location min, Location max) {
        if (!sameWorld(loc, min) || !sameWorld(min, max)) return false;
        double x = loc.getX(), y = loc.getY(), z = loc.getZ();
        return x >= Math.min(min.getX(), max.getX()) &&
                x <= Math.max(min.getX(), max.getX()) &&
                y >= Math.min(min.getY(), max.getY()) &&
                y <= Math.max(min.getY(), max.getY()) &&
                z >= Math.min(min.getZ(), max.getZ()) &&
                z <= Math.max(min.getZ(), max.getZ());
    }

    public static Location round(Location loc) {
        return new Location(loc.getWorld(),
                Math.round(loc.getX()),
                Math.round(loc.getY()),
                Math.round(loc.getZ()),
                loc.getYaw(),
                loc.getPitch());
    }

    public static String toString(Location loc) {
        return loc.getWorld().getName() + "," +
                loc.getX() + "," +
                loc.getY() + "," +
                loc.getZ() + "," +
                loc.getYaw() + "," +
                loc.getPitch();
    }

    public static Location fromString(String s) {
        String[] p = s.split(",");
        World w = Bukkit.getWorld(p[0]);
        double x = Double.parseDouble(p[1]);
        double y = Double.parseDouble(p[2]);
        double z = Double.parseDouble(p[3]);
        float yaw = Float.parseFloat(p[4]);
        float pitch = Float.parseFloat(p[5]);
        return new Location(w, x, y, z, yaw, pitch);
    }

    public static Location offsetHorizontal(Location loc, double forward, double right) {
        double rad = Math.toRadians(loc.getYaw());
        double sin = Math.sin(rad);
        double cos = Math.cos(rad);
        double dx = (forward * -sin) + (right * cos);
        double dz = (forward * cos) + (right * sin);
        return loc.clone().add(dx, 0, dz);
    }

    public static Location offset(Location loc, double forward, double right, double up) {
        return offsetHorizontal(loc, forward, right).add(0, up, 0);
    }

    public static boolean sameBlock(Location a, Location b) {
        return sameWorld(a, b) &&
                a.getBlockX() == b.getBlockX() &&
                a.getBlockY() == b.getBlockY() &&
                a.getBlockZ() == b.getBlockZ();
    }
}
