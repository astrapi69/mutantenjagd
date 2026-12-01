package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest
    @CsvSource({
        "0,0",
        "999,0",
        "1000,1",
        "1999,1",
        "2000,2",
        "9999,9",
        "10000,10",
        "123456,123"
    })
    void nonMembersEarnOnePointPerFullTenEuros(int amountInCents, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, false));
    }

    @ParameterizedTest
    @CsvSource({
        "0,0",
        "999,0",
        "1000,2",
        "1999,2",
        "3000,6",
        "9999,18",
        "10000,20",
        "123456,246"
    })
    void membersEarnDoubleThePointsOfTheSamePurchase(int amountInCents, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, true));
    }

    @Test
    void largestIntAmountDoesNotOverflowForMembers() {
        assertEquals(2_147_483, loyaltyPoints.pointsFor(Integer.MAX_VALUE, false));
        assertEquals(4_294_966, loyaltyPoints.pointsFor(Integer.MAX_VALUE, true));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, Integer.MIN_VALUE})
    void rejectsNegativeAmountWithReason(int amountInCents) {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amountInCents, false));
        assertEquals("amount must not be negative: " + amountInCents, exception.getMessage());
    }

    @Test
    void rejectsNegativeAmountForMembersWithReason() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(-1, true));
        assertEquals("amount must not be negative: -1", exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({
        "0,BRONZE",
        "1,BRONZE",
        "999,BRONZE",
        "1000,SILVER",
        "4999,SILVER",
        "5000,GOLD",
        "10000,GOLD"
    })
    void levelChangesExactlyAtOneThousandAndFiveThousandPoints(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }

    @Test
    void levelOfLargestIntPointsIsGold() {
        assertEquals("GOLD", loyaltyPoints.level(Integer.MAX_VALUE));
    }

    @Test
    void nonMemberSpendingTwentyFiveHundredEurosReachesBronzeWithTwoHundredFiftyPoints() {
        int points = loyaltyPoints.pointsFor(250_000, false);
        assertEquals(250, points);
        assertEquals("BRONZE", loyaltyPoints.level(points));
    }

    @Test
    void memberSpendingTwentyFiveThousandEurosReachesGoldWithFiveThousandPoints() {
        int points = loyaltyPoints.pointsFor(2_500_000, true);
        assertEquals(5_000, points);
        assertEquals("GOLD", loyaltyPoints.level(points));
    }

    @Test
    void nonMemberSpendingTwentyFourThousandNineHundredNinetyNineEurosStaysSilver() {
        int points = loyaltyPoints.pointsFor(2_499_999, false);
        assertEquals(2_499, points);
        assertEquals("SILVER", loyaltyPoints.level(points));
    }
}
