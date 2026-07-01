package com.bidhutkarki.nepalidate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NepaliDateTest {

    @Test
    void gettersReturnComponents() {
        NepaliDate date = NepaliDate.of(2080, 5, 12);
        assertEquals(2080, date.getYear());
        assertEquals(5, date.getMonthValue());
        assertEquals(NepaliMonth.BHADRA, date.getMonth());
        assertEquals(12, date.getDay());
    }

    @Test
    void factoryWithEnumMatchesFactoryWithInt() {
        assertEquals(NepaliDate.of(2080, 1, 15), NepaliDate.of(2080, NepaliMonth.BAISHAKH, 15));
    }

    @Test
    void toStringIsZeroPadded() {
        assertEquals("2080-01-05", NepaliDate.of(2080, 1, 5).toString());
    }

    @Test
    void equalsAndHashCode() {
        NepaliDate a = NepaliDate.of(2080, 1, 1);
        NepaliDate b = NepaliDate.of(2080, 1, 1);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void comparableOrdersChronologically() {
        assertTrue(NepaliDate.of(2080, 1, 1).compareTo(NepaliDate.of(2080, 1, 2)) < 0);
        assertTrue(NepaliDate.of(2080, 2, 1).compareTo(NepaliDate.of(2080, 1, 30)) > 0);
        assertEquals(0, NepaliDate.of(2080, 1, 1).compareTo(NepaliDate.of(2080, 1, 1)));
    }

    @Test
    void rejectsInvalidMonth() {
        assertThrows(IllegalArgumentException.class, () -> NepaliDate.of(2080, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> NepaliDate.of(2080, 13, 1));
    }

    @Test
    void rejectsInvalidDay() {
        assertThrows(IllegalArgumentException.class, () -> NepaliDate.of(2080, 1, 0));
        // Baishakh 2080 has 31 days.
        assertThrows(IllegalArgumentException.class, () -> NepaliDate.of(2080, 1, 32));
    }

    @Test
    void rejectsUnsupportedYear() {
        assertThrows(IllegalArgumentException.class, () -> NepaliDate.of(1999, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> NepaliDate.of(3000, 1, 1));
    }

    @Test
    void interopHelpersDelegateToConverter() {
        NepaliDate bs = NepaliDate.of(2080, 1, 1);
        assertEquals(bs.toLocalDate(), DateConverter.bsToAd(bs));
        assertEquals(bs, NepaliDate.fromLocalDate(bs.toLocalDate()));
    }
}
