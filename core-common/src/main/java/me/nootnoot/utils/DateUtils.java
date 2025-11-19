package me.nootnoot.utils;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public final class DateUtils {

    private DateUtils() {}

    private static final ZoneId UTC = ZoneId.of("UTC");
    private static final ZoneId SYSTEM = ZoneId.systemDefault();

    public static LocalDate today() {
        return LocalDate.now();
    }

    public static LocalDateTime now() {
        return LocalDateTime.now();
    }

    public static ZonedDateTime nowUtc() {
        return ZonedDateTime.now(UTC);
    }

    public static ZonedDateTime nowSystem() {
        return ZonedDateTime.now(SYSTEM);
    }

    public static String format(LocalDate date, String pattern) {
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }

    public static String format(LocalDateTime date, String pattern) {
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }

    public static String format(ZonedDateTime date, String pattern) {
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }

    public static LocalDate parseDate(String value, String pattern) {
        return LocalDate.parse(value, DateTimeFormatter.ofPattern(pattern));
    }

    public static LocalDateTime parseDateTime(String value, String pattern) {
        return LocalDateTime.parse(value, DateTimeFormatter.ofPattern(pattern));
    }

    public static ZonedDateTime parseZoned(String value, String pattern, ZoneId zone) {
        return LocalDateTime.parse(value, DateTimeFormatter.ofPattern(pattern)).atZone(zone);
    }

    public static LocalDate addDays(LocalDate date, long days) {
        return date.plusDays(days);
    }

    public static LocalDateTime addSeconds(LocalDateTime dt, long seconds) {
        return dt.plusSeconds(seconds);
    }

    public static LocalDateTime addMinutes(LocalDateTime dt, long minutes) {
        return dt.plusMinutes(minutes);
    }

    public static LocalDateTime addHours(LocalDateTime dt, long hours) {
        return dt.plusHours(hours);
    }

    public static LocalDateTime addDays(LocalDateTime dt, long days) {
        return dt.plusDays(days);
    }

    public static long daysBetween(LocalDate a, LocalDate b) {
        return ChronoUnit.DAYS.between(a, b);
    }

    public static long secondsBetween(LocalDateTime a, LocalDateTime b) {
        return ChronoUnit.SECONDS.between(a, b);
    }

    public static long minutesBetween(LocalDateTime a, LocalDateTime b) {
        return ChronoUnit.MINUTES.between(a, b);
    }

    public static long hoursBetween(LocalDateTime a, LocalDateTime b) {
        return ChronoUnit.HOURS.between(a, b);
    }

    public static boolean isBefore(LocalDateTime a, LocalDateTime b) {
        return a.isBefore(b);
    }

    public static boolean isAfter(LocalDateTime a, LocalDateTime b) {
        return a.isAfter(b);
    }

    public static boolean isBetween(LocalDateTime dt, LocalDateTime start, LocalDateTime end) {
        return !dt.isBefore(start) && !dt.isAfter(end);
    }

    public static LocalDateTime atStartOfDay(LocalDate date) {
        return date.atStartOfDay();
    }

    public static LocalDateTime atEndOfDay(LocalDate date) {
        return date.atTime(LocalTime.MAX);
    }

    public static ZonedDateTime toUtc(LocalDateTime dt) {
        return dt.atZone(SYSTEM).withZoneSameInstant(UTC);
    }

    public static ZonedDateTime toSystem(ZonedDateTime zdt) {
        return zdt.withZoneSameInstant(SYSTEM);
    }

    public static LocalDateTime fromEpochSeconds(long epoch) {
        return LocalDateTime.ofInstant(Instant.ofEpochSecond(epoch), SYSTEM);
    }

    public static long toEpochSeconds(LocalDateTime dt) {
        return dt.atZone(SYSTEM).toEpochSecond();
    }

    public static long toEpochMillis(LocalDateTime dt) {
        return dt.atZone(SYSTEM).toInstant().toEpochMilli();
    }

    public static LocalDateTime fromEpochMillis(long epoch) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(epoch), SYSTEM);
    }

    public static boolean sameDay(LocalDateTime a, LocalDateTime b) {
        return a.toLocalDate().equals(b.toLocalDate());
    }

    public static boolean sameMonth(LocalDateTime a, LocalDateTime b) {
        return a.getYear() == b.getYear() && a.getMonth() == b.getMonth();
    }

    public static boolean sameYear(LocalDateTime a, LocalDateTime b) {
        return a.getYear() == b.getYear();
    }
}

