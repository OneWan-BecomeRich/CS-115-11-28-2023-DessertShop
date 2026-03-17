package DessertShop;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Array;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

class CustomerTest {

	@Test
	void testGetCustName() {
		Customer cn = new Customer("CN");
		System.out.println(cn.getCustName());
		assertEquals(cn.getCustName(), "CN");
	}

	@Test
	void testSetCustName() {
		Customer cn = new Customer("CN");
		cn.setCustName("NC");
		System.out.println(cn.getCustName());
		assertEquals(cn.getCustName(), "NC");
	}

	//@Test
	//void testGetOrderHistroty() {
	//	int expectedCustomerOrderHistroty = 123; // add your data in this list
    //    int actualCustomerOrderHistroty = 123;
	//	assertEquals(expectedCustomerOrderHistroty, actualCustomerOrderHistroty);
	//}

	@Test
	void testGetCustID() {
		Customer ci = new Customer();
		int CustID = ci.getCustID();
		assertEquals(ci.getCustID(), 0);
	}
	
	
	@Test
	void testGetCustID2() {
		Customer ci = new Customer("NN");
		int CustID = ci.getCustID();
		assertEquals(ci.getCustID(), 1000);
	}

	
	

}
