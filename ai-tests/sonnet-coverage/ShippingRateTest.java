package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ShippingRateTest
{
	private final ShippingRate shippingRate = new ShippingRate();

	@ParameterizedTest(name = "{0} g standard below free limit costs {1} cents")
	@CsvSource({ "1, 399", "1000, 399", "1001, 699", "5000, 699", "5001, 1649", "31500, 1649" })
	void chargesStandardRateByWeightTier(int weightInGrams, int expectedCost)
	{
		assertEquals(expectedCost, shippingRate.costInCents(weightInGrams, 9_999, false));
	}

	@Test
	void shipsStandardForFreeFromOneHundredEuros()
	{
		assertEquals(0, shippingRate.costInCents(500, 10_000, false));
	}

	@ParameterizedTest(name = "{0} g express costs {1} cents even for a high order value")
	@CsvSource({ "1000, 899", "5000, 1199", "31500, 2149" })
	void addsExpressSurchargeAndIgnoresFreeShipping(int weightInGrams, int expectedCost)
	{
		assertEquals(expectedCost, shippingRate.costInCents(weightInGrams, 50_000, true));
	}

	@ParameterizedTest(name = "weight {0} is rejected as not positive")
	@ValueSource(ints = { 0, -1 })
	void rejectsNonPositiveWeight(int weightInGrams)
	{
		IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class,
			() -> shippingRate.costInCents(weightInGrams, 0, false));
		assertEquals("weight must be positive: " + weightInGrams, thrown.getMessage());
	}

	@Test
	void rejectsParcelsAboveMaximumWeight()
	{
		IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class,
			() -> shippingRate.costInCents(31_501, 0, false));
		assertEquals("too heavy for a parcel: 31501", thrown.getMessage());
	}
}
