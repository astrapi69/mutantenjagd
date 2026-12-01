package io.github.astrapi69.mutantenjagd.legacy;

/** Chapter 9 experiment: a class of the legacy package without any test. */
public class InvoiceNumber {

    public String format(int year, int number) {
        if (number < 1) {
            throw new IllegalArgumentException("number must be positive: " + number);
        }
        return year + "-" + number;
    }

    public boolean isCurrent(int year, int currentYear) {
        return year == currentYear;
    }
}
