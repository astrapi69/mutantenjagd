package io.github.astrapi69.mutantenjagd.environment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxOfficeTest {

    @Test
    void germanVatIsNineteenPercent() {
        assertEquals(19, new TaxOffice("DE").vatPercent());
    }

    @Test
    void otherCountriesHaveNoGermanVat() {
        assertEquals(0, new TaxOffice("FR").vatPercent());
    }
}
