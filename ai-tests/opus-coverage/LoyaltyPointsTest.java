package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} ct, member {1} -> {2} points")
    @CsvSource({
        "0, false, 0",
        "0, true, 0",
        "999, false, 0",
        "999, true, 0",
        "1000, false, 1",
        "1000, true, 2",
        "1999, false, 1",
        "25000, false, 25",
        "25000, true, 50"
    })
    void pointsPerFullTenEurosDoubledForMembers(int amount, boolean member, int expected) {
        assertEquals(expected, loyaltyPoints.pointsFor(amount, member));
    }

    @ParameterizedTest(name = "amount {0} is negative")
    @ValueSource(ints = {-1, Integer.MIN_VALUE})
    void rejectsNegativeAmount(int amount) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amount, true));
        assertEquals("amount must not be negative: " + amount, exception.getMessage());
    }

    @ParameterizedTest(name = "{0} points -> {1}")
    @CsvSource({
        "0, BRONZE",
        "999, BRONZE",
        "1000, SILVER",
        "4999, SILVER",
        "5000, GOLD",
        "100000, GOLD"
    })
    void levelByPointThresholds(int points, String expected) {
        assertEquals(expected, loyaltyPoints.level(points));
    }
}
