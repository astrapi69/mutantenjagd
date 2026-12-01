package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} ct, member={1} -> {2} points")
    @CsvSource({
        // zero is a valid amount
        "0,       false, 0",
        "0,       true,  0",
        // below one full ten euros
        "1,       false, 0",
        "999,     false, 0",
        "999,     true,  0",
        // exactly one full ten euros
        "1000,    false, 1",
        "1000,    true,  2",
        // just below and at two full ten euros
        "1999,    false, 1",
        "1999,    true,  2",
        "2000,    false, 2",
        "2000,    true,  4",
        // larger amounts, doubling is multiplication, not addition
        "3000,    false, 3",
        "3000,    true,  6",
        "12345,   false, 12",
        "12345,   true,  24",
        "1000000, false, 1000",
        "1000000, true,  2000"
    })
    void pointsForReturnsTheExactPoints(int amountInCents, boolean member, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, member));
    }

    @ParameterizedTest(name = "negative amount {0}, member={1} is rejected")
    @CsvSource({ "-1, false", "-1, true", "-1000, false", "-2147483648, true" })
    void rejectsNegativeAmount(int amountInCents, boolean member) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amountInCents, member));
        assertEquals("amount must not be negative: " + amountInCents, exception.getMessage());
    }

    @ParameterizedTest(name = "{0} points -> {1}")
    @CsvSource({
        "-2147483648, BRONZE",
        "-1,          BRONZE",
        "0,           BRONZE",
        "1,           BRONZE",
        "999,         BRONZE",
        "1000,        SILVER",
        "1001,        SILVER",
        "4999,        SILVER",
        "5000,        GOLD",
        "5001,        GOLD",
        "2147483647,  GOLD"
    })
    void levelReturnsTheExactLevel(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }
}
