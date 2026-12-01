package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} cents earns {1} points for a non-member")
    @CsvSource({
        "0,0",
        "999,0",
        "1000,1",
        "1999,1",
        "2000,2"
    })
    void earnsOnePointPerFullTenEuros(int amountInCents, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, false));
    }

    @ParameterizedTest(name = "{0} cents earns {1} points for a member")
    @CsvSource({
        "0,0",
        "999,0",
        "1000,2",
        "1999,2",
        "2000,4"
    })
    void doublesThePointsForMembers(int amountInCents, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, true));
    }

    @ParameterizedTest(name = "negative amount {0} cents is rejected")
    @ValueSource(ints = {-1, -1000})
    void rejectsNegativeAmountAndNamesTheValue(int amountInCents) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amountInCents, false));
        assertEquals("amount must not be negative: " + amountInCents, exception.getMessage());
    }

    @ParameterizedTest(name = "{0} points is level {1}")
    @CsvSource({
        "0,BRONZE",
        "999,BRONZE",
        "1000,SILVER",
        "4999,SILVER",
        "5000,GOLD",
        "100000,GOLD"
    })
    void mapsPointsToLevel(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }
}
