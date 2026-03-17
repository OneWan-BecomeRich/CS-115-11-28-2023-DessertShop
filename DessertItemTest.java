package DessertShop;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DessertItemTest {

	@Test
	void testGetTaxPercent() {
		DessertItem d1= new Candy("C", 10.0, 100.0);
		double taxPercent = d1.getTaxPercent();
		assertEquals(0.0725, taxPercent);

	}

	@Test
	void testSetTaxPercent() {
		DessertItem d1= new Candy("C", 10.0, 100.0);
		d1.setTaxPercent(0.1);
		double taxPercent = d1.getTaxPercent();
		assertEquals(0.1, taxPercent);
		

	}
	
	
	@Test
	void testGetpackaging() {
		DessertItem d1= new Candy("C", 10.0, 100.0);
		String pk = d1.getPackaging();
		assertEquals("(Bag)", pk);

	}

	@Test
	void testSetPackaging() {
		DessertItem d1= new Candy("C", 10.0, 100.0);
		d1.setPackaging("bbox");
		String pk = d1.getPackaging();
		assertEquals("bbox", pk);

	}
	
	
	@Test
	void testCompareTo() {
		DessertItem d2= new Candy("C", 20.0, 200.0);
		DessertItem d3= new Candy("C", 30.0, 300.0);
		Assertions.assertEquals(-1, d2.compareTo(d3),"-1");
		
		d2= new Candy("C", 20.0, 200.0);
		d3= new Candy("C", 20.0, 200.0);
		Assertions.assertEquals(0, d2.compareTo(d3),"0");
		
		d2= new Candy("C", 30.0, 300.0);
		d3= new Candy("C", 20.0, 200.0);
		Assertions.assertEquals(1, d2.compareTo(d3),"1");
		
		
		
		
		
		
	}
	
	

}
