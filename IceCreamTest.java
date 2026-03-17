package DessertShop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class IceCreamTest {

	@Test
	void testCalculateCost() {
		IceCream iceCream1 = new IceCream("Pistachio", 2, .79);
		double calculateCost = iceCream1.calculateCost();
		assertEquals(1.58, calculateCost);
	}

	@Test
	void testCalculateTax() {
		IceCream iceCream1 = new IceCream("Pistachio", 2, .79);
		double calculateTax = iceCream1.calculateTax();
		assertEquals(0.11455, calculateTax);
	}

}
