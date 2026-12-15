package io.github.astrapi69.mutantenjagd.legacy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class InvoiceNumberTest {

    private final InvoiceNumber invoiceNumber = new InvoiceNumber();

    @Test
    void formatsYearAndNumber() {
        assertEquals("2026-1", invoiceNumber.format(2026, 1));
    }

    @Test
    void rejectsNumberZero() {
        assertThrows(IllegalArgumentException.class, () -> invoiceNumber.format(2026, 0));
    }

    @Test
    void theCurrentYearIsCurrent() {
        assertTrue(invoiceNumber.isCurrent(2026, 2026));
    }

    @Test
    void lastYearIsNotCurrent() {
        assertFalse(invoiceNumber.isCurrent(2025, 2026));
    }
}
