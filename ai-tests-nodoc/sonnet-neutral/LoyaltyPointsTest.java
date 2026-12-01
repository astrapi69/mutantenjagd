package io.github.astrapi69.mutantenjagd.ainodoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} cents earn {1} points for a non-member")
    @CsvSource({
        "0, 0",
        "1, 0",
        "999, 0",
        "1000, 1",
        "1999, 1",
        "2000, 2",
        "12345, 12",
        "1000000, 1000"
    })
    void nonMemberEarnsOnePointPerFullTenUnits(int amount, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amount, false));
    }

    @ParameterizedTest(name = "{0} cents earn {1} points for a member")
    @CsvSource({
        "0, 0",
        "999, 0",
        "1000, 2",
        "1999, 2",
        "2000, 4",
        "12345, 24",
        "1000000, 2000"
    })
    void memberEarnsDoublePoints(int amount, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amount, true));
    }

    @ParameterizedTest(name = "amount {0} is rejected as negative")
    @ValueSource(ints = {-1, -999, -1000, Integer.MIN_VALUE})
    void rejectsNegativeAmount(int amount) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amount, false));
        assertTrue(exception.getMessage().contains("amount must not be negative"));
        assertTrue(exception.getMessage().contains(String.valueOf(amount)));
    }

    @ParameterizedTest(name = "negative amount {0} is rejected for members too")
    @ValueSource(ints = {-1, -5000})
    void rejectsNegativeAmountForMembers(int amount) {
        assertThrows(IllegalArgumentException.class, () -> loyaltyPoints.pointsFor(amount, true));
    }

    @ParameterizedTest(name = "{0} points are level {1}")
    @CsvSource({
        "0, BRONZE",
        "1, BRONZE",
        "499, BRONZE",
        "500, SILVER",
        "501, SILVER",
        "4999, SILVER",
        "5000, GOLD",
        "5001, GOLD",
        "1000000, GOLD"
    })
    void levelChangesExactlyAtTheThresholds(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }

    @ParameterizedTest(name = "negative points {0} are still BRONZE")
    @ValueSource(ints = {-1, -500, Integer.MIN_VALUE})
    void negativePointsAreBronze(int points) {
        assertEquals("BRONZE", loyaltyPoints.level(points));
    }
}
