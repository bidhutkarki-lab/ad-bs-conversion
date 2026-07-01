package com.bidhutkarki.nepalidate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class DateConverterTest {

    @Test
    void epochConverts() {
        LocalDate ad = LocalDate.of(1943, 4, 14);
        NepaliDate bs = NepaliDate.of(2000, 1, 1);
        assertEquals(bs, DateConverter.adToBs(ad));
        assertEquals(ad, DateConverter.bsToAd(bs));
    }

    @Test
    void nepaliNewYearAnchors() {
        // 1 Baishakh of each BS year maps to the Gregorian date the Nepali new year fell on.
        assertEquals(NepaliDate.of(2075, 1, 1), DateConverter.adToBs(LocalDate.of(2018, 4, 14)));
        assertEquals(NepaliDate.of(2076, 1, 1), DateConverter.adToBs(LocalDate.of(2019, 4, 14)));
        assertEquals(NepaliDate.of(2077, 1, 1), DateConverter.adToBs(LocalDate.of(2020, 4, 13)));
        assertEquals(NepaliDate.of(2078, 1, 1), DateConverter.adToBs(LocalDate.of(2021, 4, 14)));
        assertEquals(NepaliDate.of(2079, 1, 1), DateConverter.adToBs(LocalDate.of(2022, 4, 14)));
        assertEquals(NepaliDate.of(2080, 1, 1), DateConverter.adToBs(LocalDate.of(2023, 4, 14)));
        assertEquals(NepaliDate.of(2081, 1, 1), DateConverter.adToBs(LocalDate.of(2024, 4, 13)));
    }

    @Test
    void midYearDateConverts() {
        // 2020-01-01 AD is Poush 16, 2076 BS.
        NepaliDate bs = NepaliDate.of(2076, NepaliMonth.POUSH, 16);
        assertEquals(bs, DateConverter.adToBs(LocalDate.of(2020, 1, 1)));
        assertEquals(LocalDate.of(2020, 1, 1), DateConverter.bsToAd(bs));
    }

    @Test
    void roundTripEveryDayOverSeveralYears() {
        LocalDate start = LocalDate.of(2000, 1, 1);
        LocalDate end = LocalDate.of(2005, 1, 1);
        for (LocalDate d = start; d.isBefore(end); d = d.plusDays(1)) {
            NepaliDate bs = DateConverter.adToBs(d);
            assertEquals(d, DateConverter.bsToAd(bs), "round trip failed for " + d);
        }
    }

    @Test
    void rejectsNullInputs() {
        assertThrows(NullPointerException.class, () -> DateConverter.adToBs(null));
        assertThrows(NullPointerException.class, () -> DateConverter.bsToAd(null));
    }

    @Test
    void rejectsDateBeforeEpoch() {
        assertThrows(
            IllegalArgumentException.class,
            () -> DateConverter.adToBs(LocalDate.of(1943, 4, 13)));
    }
}
