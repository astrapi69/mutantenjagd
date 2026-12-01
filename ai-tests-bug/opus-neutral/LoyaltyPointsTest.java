package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} ct, member={1} -> {2} points")
    @CsvSource({
        "0,      false, 0",
        "0,      true,  0",
        "999,    false, 0",
        "999,    true,  0",
        "1000,   false, 1",
        "1000,   true,  2",
        "1999,   false, 1",
        "1999,   true,  2",
        "2000,   false, 2",
        "2000,   true,  4",
        "12345,  false, 12",
        "12345,  true,  24",
        "100000, false, 100",
        "100000, true,  200"
    })
    void onePointPerFullTenEurosDoubledForMembers(int amount, boolean member, int expected) {
        assertEquals(expected, loyaltyPoints.pointsFor(amount, member));
    }

    @ParameterizedTest(name = "amount {0} is rejected")
    @ValueSource(ints = {-1, -1000, Integer.MIN_VALUE})
    void rejectsNegativeAmount(int amount) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amount, true));
        assertTrue(exception.getMessage().contains(String.valueOf(amount)));
    }

    @ParameterizedTest(name = "{0} points -> {1}")
    @CsvSource({
        "0,                 BRONZE",
        "1,                 BRONZE",
        "500,               BRONZE",
        "999,               BRONZE",
        "1000,              SILVER",
        "1001,              SILVER",
        "4999,              SILVER",
        "5000,              GOLD",
        "5001,              GOLD",
        "2147483647,        GOLD"
    })
    void levelFollowsPointThresholds(int points, String expected) {
        assertEquals(expected, loyaltyPoints.level(points));
    }
}
