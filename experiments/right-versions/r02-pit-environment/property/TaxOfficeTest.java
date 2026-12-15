package io.github.astrapi69.mutantenjagd.environment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxOfficeTest {

    // passes only where the build sets mutantenjagd.country to DE
    @Test
    void germanVatIsNineteenPercent() {
        assertEquals(19, new TaxOffice().vatPercent());
    }
}
