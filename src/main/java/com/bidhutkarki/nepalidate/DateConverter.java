package com.bidhutkarki.nepalidate;

import com.bidhutkarki.nepalidate.internal.NepaliCalendarData;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 * Converts dates between the Gregorian (AD) and Bikram Sambat (BS) calendars.
 *
 * <p>Conversions are anchored at BS {@code 2000-01-01} = AD {@code 1943-04-14} and are
 * only defined for dates whose BS year falls within the supported range
 * (see {@link com.bidhutkarki.nepalidate.internal.NepaliCalendarData}). This corresponds
 * to Gregorian dates from {@code 1943-04-14} up to (but not including) the day after the
 * last supported BS date.
 */
public final class DateConverter {

    private DateConverter() {}

    /** Earliest Gregorian date that can be converted (BS 2000-01-01). */
    public static final LocalDate MIN_AD_DATE = NepaliCalendarData.REFERENCE_AD;

    /**
     * Converts a Gregorian (AD) date to a Bikram Sambat (BS) date.
     *
     * @param adDate the Gregorian date to convert
     * @return the equivalent BS date
     * @throws NullPointerException     if {@code adDate} is null
     * @throws IllegalArgumentException if the date is outside the supported range
     */
    public static NepaliDate adToBs(LocalDate adDate) {
        Objects.requireNonNull(adDate, "adDate must not be null");

        long remaining = ChronoUnit.DAYS.between(NepaliCalendarData.REFERENCE_AD, adDate);
        if (remaining < 0) {
            throw new IllegalArgumentException(
                "AD date " + adDate + " is before the supported range (min " + MIN_AD_DATE + ")");
        }

        int year = NepaliCalendarData.MIN_BS_YEAR;
        int month = 1;
        while (true) {
            if (!NepaliCalendarData.isSupportedYear(year)) {
                throw new IllegalArgumentException(
                    "AD date " + adDate + " is after the supported range");
            }
            int daysInMonth = NepaliCalendarData.daysInMonth(year, month);
            if (remaining < daysInMonth) {
                break;
            }
            remaining -= daysInMonth;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }
        return NepaliDate.of(year, month, (int) remaining + 1);
    }

    /**
     * Converts a Bikram Sambat (BS) date to a Gregorian (AD) date.
     *
     * @param bsDate the BS date to convert
     * @return the equivalent Gregorian date
     * @throws NullPointerException if {@code bsDate} is null
     */
    public static LocalDate bsToAd(NepaliDate bsDate) {
        Objects.requireNonNull(bsDate, "bsDate must not be null");

        long totalDays = 0;
        for (int y = NepaliCalendarData.MIN_BS_YEAR; y < bsDate.getYear(); y++) {
            totalDays += NepaliCalendarData.daysInYear(y);
        }
        for (int m = 1; m < bsDate.getMonthValue(); m++) {
            totalDays += NepaliCalendarData.daysInMonth(bsDate.getYear(), m);
        }
        totalDays += bsDate.getDay() - 1L;

        return NepaliCalendarData.REFERENCE_AD.plusDays(totalDays);
    }
}
