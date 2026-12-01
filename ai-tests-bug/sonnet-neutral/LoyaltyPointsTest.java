package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "zero amount, 0, 0",
        "just below ten euros, 999, 0",
        "exactly ten euros, 1000, 1",
        "just below twenty euros, 1999, 1",
        "twenty euros, 2000, 2",
        "one hundred euros, 10000, 10"
    })
    void customerGetsOnePointPerFullTenEuros(String caseName, int amount, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amount, false));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "zero amount, 0, 0",
        "just below ten euros, 999, 0",
        "exactly ten euros, 1000, 2",
        "just below twenty euros, 1999, 2",
        "one hundred euros, 10000, 20"
    })
    void memberGetsDoublePoints(String caseName, int amount, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amount, true));
    }

    @ParameterizedTest(name = "amount {0}")
    @ValueSource(ints = {-1, -1000, Integer.MIN_VALUE})
    void rejectsNegativeAmount(int amount) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amount, false));
        assertEquals("amount must not be negative: " + amount, exception.getMessage());
    }

    @Test
    void rejectsNegativeAmountForMembersToo() {
        assertThrows(IllegalArgumentException.class, () -> loyaltyPoints.pointsFor(-1, true));
    }

    @ParameterizedTest(name = "{0} points -> {1}")
    @CsvSource({
        "0, BRONZE",
        "1, BRONZE",
        "500, BRONZE",
        "999, BRONZE",
        "1000, SILVER",
        "1001, SILVER",
        "4999, SILVER",
        "5000, GOLD",
        "5001, GOLD",
        "1000000, GOLD"
    })
    void levelFollowsPointThresholds(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }

    @Test
    void negativePointsAreBronze() {
        assertEquals("BRONZE", loyaltyPoints.level(-1));
    }
}
