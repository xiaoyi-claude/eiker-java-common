package com.eiker.common.util;

import lombok.experimental.UtilityClass;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for common date and time formatting and parsing operations.
 * All methods operate on {@link LocalDate} / {@link LocalDateTime} and are time-zone agnostic.
 */
@UtilityClass
public class DateUtil {

    /** Canonical datetime pattern used across Eiker services: {@code yyyy-MM-dd HH:mm:ss}. */
    public static final DateTimeFormatter DATETIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /** Canonical date-only pattern: {@code yyyy-MM-dd}. */
    public static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Format a {@link LocalDateTime} to the canonical datetime string.
     *
     * @param dateTime datetime to format; returns {@code null} when input is {@code null}
     * @return formatted string, e.g. {@code "2026-05-11 09:30:00"}
     */
    public static String format(LocalDateTime dateTime) {
        return dateTime == null ? null : dateTime.format(DATETIME_FORMATTER);
    }

    /**
     * Format a {@link LocalDate} to the canonical date string.
     *
     * @param date date to format; returns {@code null} when input is {@code null}
     * @return formatted string, e.g. {@code "2026-05-11"}
     */
    public static String format(LocalDate date) {
        return date == null ? null : date.format(DATE_FORMATTER);
    }

    /**
     * Parse a canonical datetime string to {@link LocalDateTime}.
     *
     * @param dateTimeStr string in {@code yyyy-MM-dd HH:mm:ss} format; {@code null} returns {@code null}
     * @return parsed LocalDateTime
     */
    public static LocalDateTime parseDateTime(String dateTimeStr) {
        return dateTimeStr == null ? null : LocalDateTime.parse(dateTimeStr, DATETIME_FORMATTER);
    }

    /**
     * Parse a canonical date string to {@link LocalDate}.
     *
     * @param dateStr string in {@code yyyy-MM-dd} format; {@code null} returns {@code null}
     * @return parsed LocalDate
     */
    public static LocalDate parseDate(String dateStr) {
        return dateStr == null ? null : LocalDate.parse(dateStr, DATE_FORMATTER);
    }

    /**
     * Return the current datetime as a formatted string.
     *
     * @return current local datetime in {@code yyyy-MM-dd HH:mm:ss} format
     */
    public static String now() {
        return format(LocalDateTime.now());
    }

    /**
     * Return today's date as a formatted string.
     *
     * @return today in {@code yyyy-MM-dd} format
     */
    public static String today() {
        return format(LocalDate.now());
    }
}
