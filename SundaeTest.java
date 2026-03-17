package DessertShop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SundaeTest {
	@Test
	void testName() {
		Sundae sundae1 = new Sundae("Vanilla", 3, .69, "Hot Fudge", 1.29);
		sundae1.setToppingName("br");
		System.out.println(sundae1.getName());
		assertEquals(sundae1.getToppingName(), "br");
	}

	@Test
	void testCalculateCost() {
		Sundae sundae1 = new Sundae("Vanilla", 3, .69, "Hot Fudge", 1.29);
		double calculateCost = sundae1.calculateCost();
		assertEquals(3.36, calculateCost);
	}

	@Test
	void testCalculateTax() {
		Sundae sundae1 = new Sundae("Vanilla", 3, .69, "Hot Fudge", 1.29);
		double calculateTax = sundae1.calculateTax();
		assertEquals(0.24359999999999998, calculateTax);
	}

}
