package com.handson.foodStock.util;

import org.springframework.lang.Nullable;

import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Objects;
import java.util.TimeZone;

public class Dates {

    public static final DateTimeFormatter SHORT_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static final ZoneId TIME_ZONE = ZoneId.of("Asia/Jerusalem");

    private Dates() {
    }

    public static String dateToStr(@Nullable LocalDate date) {
        return date == null ? null : date.format(SHORT_DATE);
    }

    public static Date atUtc(@Nullable LocalDateTime dateTime) {
        return atUtc(dateTime, TIME_ZONE);
    }

    public static Date atUtc(@Nullable LocalDateTime dateTime, ZoneId zone) {
        if (dateTime == null) return null;
        Instant instant = dateTime.atZone(zone).toInstant();
        return Date.from(instant);
    }

    public static Date atUtc(@Nullable LocalDate date) {
        return atUtc(date, TIME_ZONE);
    }

    public static Date atUtc(@Nullable LocalDate date, ZoneId zone) {
        if (date == null) return null;
        LocalDateTime dateTime = date.atStartOfDay();
        return atUtc(dateTime, zone);
    }

    public static LocalDateTime atLocalTime(Date date) {
        return atLocalTime(date, TIME_ZONE);
    }

    public static LocalDateTime atLocalTime(Date date, ZoneId zone) {
        if (date == null) return null;
        return LocalDateTime.ofInstant(date.toInstant(), zone);
    }

    public static Date nowUTC() {
        return Date.from(Instant.now());
    }

    public static String getFullDateTime() {
        return OffsetDateTime.now(ZoneOffset.UTC).toString();
    }

    public static boolean equals(@Nullable Date date1, @Nullable Date date2) {
        if (date1 != null && date2 != null) {
            return date1.getTime() == date2.getTime();
        } else {
            return Objects.equals(date1, date2);
        }
    }
}
