package DessertShop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CandyTest {

	@Test
	void testCalculateCost() {
		Candy c1 = new Candy("C", 10.0, 100.0);
		double calculateCost = c1.calculateCost();
		assertEquals(1000.0, calculateCost);

		

	}

	@Test
	void testCalculateTax() {
		Candy c1 = new Candy("C", 10.0, 100.0);
		double calculateTax = c1.calculateTax();
		assertEquals(72.5, calculateTax);	
	}
	
	
	
	
	@Test
	void testSameItem() {
		Candy c1= new Candy("C", 20.0, 200.0);
		Candy c3= new Candy("C", 30.0, 200.0);
		assertTrue(c1.sameItem(c3));
	}
	
	
	@Test
	void testNotSameItem() {
		Candy c1= new Candy("C", 20.0, 200.0);
		Candy c2= new Candy("C",20.0, 300.0);
		assertFalse(c1.sameItem(c2));
	}
	
	
	
	
	

}
