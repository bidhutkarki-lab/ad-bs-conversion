package com.bidhutkarki.nepalidate;

import com.bidhutkarki.nepalidate.internal.NepaliCalendarData;
import java.time.LocalDate;
import java.util.Objects;

/**
 * An immutable date in the Bikram Sambat (BS) calendar.
 *
 * <p>A {@code NepaliDate} is validated on construction against the supported BS calendar
 * data, so every instance represents a real calendar date. Use {@link #toLocalDate()} and
 * {@link #fromLocalDate(LocalDate)} (or {@link DateConverter}) to convert to and from the
 * Gregorian (AD) calendar.
 */
public final class NepaliDate implements Comparable<NepaliDate> {

    private final int year;
    private final int month;
    private final int day;

    private NepaliDate(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    /**
     * Creates a BS date, validating it against the supported calendar data.
     *
     * @param year  BS year within the supported range
     * @param month BS month, 1 (Baishakh) through 12 (Chaitra)
     * @param day   day of month, valid for the given year and month
     * @throws IllegalArgumentException if the combination is not a real BS date
     */
    public static NepaliDate of(int year, int month, int day) {
        int maxDay = NepaliCalendarData.daysInMonth(year, month); // validates year and month
        if (day < 1 || day > maxDay) {
            throw new IllegalArgumentException(
                "Day " + day + " is invalid for BS " + year + "-" + month
                    + " (valid range 1.." + maxDay + ")");
        }
        return new NepaliDate(year, month, day);
    }

    /** Creates a BS date using a {@link NepaliMonth} enum value. */
    public static NepaliDate of(int year, NepaliMonth month, int day) {
        return of(year, month.getValue(), day);
    }

    /** Converts a Gregorian date to its BS equivalent. */
    public static NepaliDate fromLocalDate(LocalDate date) {
        return DateConverter.adToBs(date);
    }

    /** The BS year. */
    public int getYear() {
        return year;
    }

    /** The 1-based BS month number (1 = Baishakh, 12 = Chaitra). */
    public int getMonthValue() {
        return month;
    }

    /** The BS month as an enum. */
    public NepaliMonth getMonth() {
        return NepaliMonth.of(month);
    }

    /** The day of the month. */
    public int getDay() {
        return day;
    }

    /** Converts this BS date to its Gregorian equivalent. */
    public LocalDate toLocalDate() {
        return DateConverter.bsToAd(this);
    }

    @Override
    public int compareTo(NepaliDate other) {
        if (year != other.year) {
            return Integer.compare(year, other.year);
        }
        if (month != other.month) {
            return Integer.compare(month, other.month);
        }
        return Integer.compare(day, other.day);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NepaliDate)) {
            return false;
        }
        NepaliDate other = (NepaliDate) obj;
        return year == other.year && month == other.month && day == other.day;
    }

    @Override
    public int hashCode() {
        return Objects.hash(year, month, day);
    }

    /** Returns the date as {@code YYYY-MM-DD} (zero-padded), e.g. {@code 2080-01-01}. */
    @Override
    public String toString() {
        return String.format("%04d-%02d-%02d", year, month, day);
    }
}
