package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} cents earn {1} points for a non-member")
    @CsvSource({
        "0, 0",
        "999, 0",
        "1000, 1",
        "1999, 1",
        "2000, 2",
        "10000, 10"
    })
    void earnsOnePointPerFullTenEuros(int amountInCents, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, false));
    }

    @ParameterizedTest(name = "{0} cents earn {1} points for a member")
    @CsvSource({
        "0, 0",
        "999, 0",
        "1000, 2",
        "1999, 2",
        "10000, 20"
    })
    void doublesThePointsForMembers(int amountInCents, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, true));
    }

    @Test
    void doublesThePointsOfTheLargestPossibleAmountWithoutOverflow() {
        assertEquals(4_294_966, loyaltyPoints.pointsFor(Integer.MAX_VALUE, true));
    }

    @ParameterizedTest(name = "a negative amount of {0} cents is rejected (member: {1})")
    @CsvSource({
        "-1, false",
        "-1000, true"
    })
    void rejectsNegativeAmountWithItsValueInTheMessage(int amountInCents, boolean member) {
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amountInCents, member));

        assertEquals("amount must not be negative: " + amountInCents, thrown.getMessage());
    }

    @ParameterizedTest(name = "{0} points reach the level {1}")
    @CsvSource({
        "0, BRONZE",
        "999, BRONZE",
        "1000, SILVER",
        "4999, SILVER",
        "5000, GOLD",
        "100000, GOLD"
    })
    void mapsPointsToTheirLevel(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }
}
