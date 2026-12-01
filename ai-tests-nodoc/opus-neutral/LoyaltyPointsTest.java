package io.github.astrapi69.mutantenjagd.ainodoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} cents, non-member -> {1} points")
    @CsvSource({
        "0,       0",
        "1,       0",
        "999,     0",
        "1000,    1",
        "1999,    1",
        "2000,    2",
        "123456,  123"
    })
    void nonMemberEarnsOnePointPerFullThousandCents(int amount, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amount, false));
    }

    @ParameterizedTest(name = "{0} cents, member -> {1} points")
    @CsvSource({
        "0,       0",
        "999,     0",
        "1000,    2",
        "1999,    2",
        "2000,    4",
        "123456,  246"
    })
    void memberEarnsDoublePoints(int amount, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amount, true));
    }

    @ParameterizedTest(name = "amount {0} is rejected")
    @ValueSource(ints = { -1, -1000, Integer.MIN_VALUE })
    void rejectsNegativeAmountForNonMember(int amount) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amount, false));
        assertEquals("amount must not be negative: " + amount, exception.getMessage());
    }

    @ParameterizedTest(name = "amount {0} is rejected for members too")
    @ValueSource(ints = { -1, -1000, Integer.MIN_VALUE })
    void rejectsNegativeAmountForMember(int amount) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amount, true));
        assertEquals("amount must not be negative: " + amount, exception.getMessage());
    }

    @ParameterizedTest(name = "{0} points -> {1}")
    @CsvSource({
        "-1,                 BRONZE",
        "0,                  BRONZE",
        "499,                BRONZE",
        "500,                SILVER",
        "501,                SILVER",
        "4999,               SILVER",
        "5000,               GOLD",
        "5001,               GOLD",
        "2147483647,         GOLD"
    })
    void levelFollowsPointThresholds(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }
}
