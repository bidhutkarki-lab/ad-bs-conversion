package com.bidhutkarki.nepalidate.internal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.bidhutkarki.nepalidate.DateConverter;
import com.bidhutkarki.nepalidate.NepaliDate;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class NepaliCalendarDataTest {

    @Test
    void everyYearHas365Or366Days() {
        for (int year = NepaliCalendarData.MIN_BS_YEAR; year <= NepaliCalendarData.MAX_BS_YEAR; year++) {
            int days = NepaliCalendarData.daysInYear(year);
            assertTrue(days == 365 || days == 366, "BS " + year + " has an invalid length: " + days);
        }
    }

    @Test
    void noBackToBackLeapYears() {
        // A solar calendar should not have two consecutive 366-day years; this guards the
        // most common data-entry mistake.
        boolean prevLeap = false;
        for (int year = NepaliCalendarData.MIN_BS_YEAR; year <= NepaliCalendarData.MAX_BS_YEAR; year++) {
            boolean leap = NepaliCalendarData.daysInYear(year) == 366;
            assertTrue(!(leap && prevLeap), "Back-to-back 366-day years at BS " + year);
            prevLeap = leap;
        }
    }

    @Test
    void everyMonthHas29To32Days() {
        for (int year = NepaliCalendarData.MIN_BS_YEAR; year <= NepaliCalendarData.MAX_BS_YEAR; year++) {
            for (int month = 1; month <= 12; month++) {
                int days = NepaliCalendarData.daysInMonth(year, month);
                assertTrue(days >= 29 && days <= 32, "BS " + year + "-" + month + " has " + days + " days");
            }
        }
    }

    @Test
    void testMyBirthday() {
        // BS 2049-02-03 converts to AD 1992-05-16.
        LocalDate actual = DateConverter.bsToAd(NepaliDate.of(2049, 2, 3));
        assertEquals(LocalDate.of(1992, 5, 16), actual);
    }
}
