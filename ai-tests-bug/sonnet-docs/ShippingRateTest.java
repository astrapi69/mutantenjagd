package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest
{
	private final ShippingRate shippingRate = new ShippingRate();

	@ParameterizedTest(name = "{0}")
	@CsvSource({ "lightest parcel,1,399", "upper edge of light tier,1000,399",
			"lower edge of medium tier,1001,699", "upper edge of medium tier,5000,699",
			"lower edge of heavy tier,5001,1649", "heaviest parcel,31500,1649" })
	void standardShippingCostFollowsWeightTier(String caseName, int weightInGrams,
		int expectedCost)
	{
		assertEquals(expectedCost, shippingRate.costInCents(weightInGrams, 5_000, false));
	}

	@ParameterizedTest(name = "{0}")
	@CsvSource({ "light,500,899", "medium,3000,1199", "heavy,20000,2149" })
	void expressAddsFiveHundredCents(String caseName, int weightInGrams, int expectedCost)
	{
		assertEquals(expectedCost, shippingRate.costInCents(weightInGrams, 5_000, true));
	}

	@Test
	void standardShippingIsFreeExactlyFromOneHundredEuros()
	{
		assertEquals(0, shippingRate.costInCents(500, 10_000, false));
	}

	@Test
	void standardShippingIsNotFreeJustBelowOneHundredEuros()
	{
		assertEquals(399, shippingRate.costInCents(500, 9_999, false));
	}

	@Test
	void standardShippingIsFreeAboveOneHundredEuros()
	{
		assertEquals(0, shippingRate.costInCents(20_000, 50_000, false));
	}

	@Test
	void expressIsNeverFreeEvenForHighOrderValue()
	{
		assertEquals(899, shippingRate.costInCents(500, 10_000, true));
		assertEquals(899, shippingRate.costInCents(500, 100_000, true));
	}

	@ParameterizedTest(name = "weight {0}")
	@ValueSource(ints = { 0, -1, Integer.MIN_VALUE })
	void rejectsNonPositiveWeight(int weightInGrams)
	{
		assertThrows(IllegalArgumentException.class,
			() -> shippingRate.costInCents(weightInGrams, 5_000, false));
	}

	@ParameterizedTest(name = "weight {0}")
	@ValueSource(ints = { 31_501, 100_000, Integer.MAX_VALUE })
	void rejectsTooHeavyParcel(int weightInGrams)
	{
		assertThrows(IllegalArgumentException.class,
			() -> shippingRate.costInCents(weightInGrams, 5_000, true));
	}
}
