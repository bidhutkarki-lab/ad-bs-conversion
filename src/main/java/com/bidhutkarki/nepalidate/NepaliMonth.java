package com.bidhutkarki.nepalidate;

/**
 * The twelve months of the Bikram Sambat (BS) calendar, in order.
 *
 * <p>{@link #getValue()} returns the 1-based month number (Baishakh = 1, Chaitra = 12).
 */
public enum NepaliMonth {
    BAISHAKH(1),
    JESTHA(2),
    ASHADH(3),
    SHRAWAN(4),
    BHADRA(5),
    ASHWIN(6),
    KARTIK(7),
    MANGSIR(8),
    POUSH(9),
    MAGH(10),
    FALGUN(11),
    CHAITRA(12);

    private final int value;

    NepaliMonth(int value) {
        this.value = value;
    }

    /** The 1-based month number (1 = Baishakh, 12 = Chaitra). */
    public int getValue() {
        return value;
    }

    /**
     * Returns the month for a 1-based month number.
     *
     * @param value month number, 1 through 12
     * @throws IllegalArgumentException if {@code value} is not in 1..12
     */
    public static NepaliMonth of(int value) {
        if (value < 1 || value > 12) {
            throw new IllegalArgumentException("Nepali month must be 1..12 but was " + value);
        }
        return values()[value - 1];
    }
}
