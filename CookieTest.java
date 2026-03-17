package DessertShop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CookieTest {

	@Test
	void testCalculateCost() {
		Cookie cookie1 = new Cookie("Chocolate Chip", 6, 3.99);
		double calculateCost = cookie1.calculateCost();
		assertEquals(1.995, calculateCost);
	}

	@Test
	void testCalculateTax() {
		Cookie cookie1 = new Cookie("Chocolate Chip", 6, 3.99);
		double calculateTax = cookie1.calculateTax();
		assertEquals(0.1446375, calculateTax);	
	}
	
	
	
	@Test
	void testSameItem() {
		Cookie c1= new Cookie("C", 6, 3.99);
		Cookie c3= new Cookie("C", 7, 3.99);
		assertTrue(c1.sameItem(c3));
	}
	
	
	@Test
	void testNotSameItem() {
		Cookie c1= new Cookie("C", 6, 3.99);
		Cookie c2= new Cookie("CC", 7, 4.99);
		assertFalse(c1.sameItem(c2));
	}
	
	
	

}
