package me.nootnoot.utils;

public final class MathUtils {


    public static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    public static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    public static boolean inRange(int value, int min, int max) {
        return value >= min && value <= max;
    }

    public static boolean inRange(double value, double min, double max) {
        return value >= min && value <= max;
    }

    public static double round(double value, int decimals) {
        double scale = Math.pow(10, decimals);
        return Math.round(value * scale) / scale;
    }

    public static double floor(double value, int decimals) {
        double scale = Math.pow(10, decimals);
        return Math.floor(value * scale) / scale;
    }

    public static double ceil(double value, int decimals) {
        double scale = Math.pow(10, decimals);
        return Math.ceil(value * scale) / scale;
    }

    public static double average(double... values) {
        if (values.length == 0) return 0;
        double sum = 0;
        for (double d : values) sum += d;
        return sum / values.length;
    }

    public static double percent(double value, double percent) {
        return value * (percent / 100.0);
    }

    public static double percentOf(double value, double total) {
        return (value / total) * 100.0;
    }

    public static int min(int... values) {
        int min = Integer.MAX_VALUE;
        for (int v : values) min = Math.min(min, v);
        return min;
    }

    public static int max(int... values) {
        int max = Integer.MIN_VALUE;
        for (int v : values) max = Math.max(max, v);
        return max;
    }

    public static double min(double... values) {
        double min = Double.MAX_VALUE;
        for (double v : values) min = Math.min(min, v);
        return min;
    }

    public static double max(double... values) {
        double max = -Double.MAX_VALUE;
        for (double v : values) max = Math.max(max, v);
        return max;
    }

    public static int randomInt(int min, int max) {
        return min + (int)(Math.random() * (max - min + 1));
    }

    public static double randomDouble(double min, double max) {
        return min + Math.random() * (max - min);
    }

    public static boolean chance(double percent) {
        return Math.random() < (percent / 100.0);
    }

    public static double map(double value, double inMin, double inMax, double outMin, double outMax) {
        return (value - inMin) * (outMax - outMin) / (inMax - inMin) + outMin;
    }

    public static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }

    public static double distance(double x1, double x2) {
        return Math.abs(x1 - x2);
    }

    public static double distance2D(double x1, double y1, double x2, double y2) {
        double dx = x1 - x2;
        double dy = y1 - y2;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static double distance3D(double x1, double y1, double z1, double x2, double y2, double z2) {
        double dx = x1 - x2;
        double dy = y1 - y2;
        double dz = z1 - z2;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    public static double toRadians(double degrees) {
        return degrees * Math.PI / 180.0;
    }

    public static double toDegrees(double radians) {
        return radians * 180.0 / Math.PI;
    }

    public static double normalizeAngle(double angle) {
        angle %= 360.0;
        if (angle < 0) angle += 360.0;
        return angle;
    }

    public static int sign(double value) {
        return (value > 0 ? 1 : (value < 0 ? -1 : 0));
    }

    public static boolean equals(double a, double b, double tolerance) {
        return Math.abs(a - b) <= tolerance;
    }
}

