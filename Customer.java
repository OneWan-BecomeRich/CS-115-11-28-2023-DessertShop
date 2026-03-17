package DessertShop;

import java.util.ArrayList;

public class Customer {
	
	
	private String custName;
	private ArrayList<Order>orderHistroty;
	private int custID;
	private static int nextCustID = 1000;
	
	public Customer(String custName) {
		this.custName = custName;
		orderHistroty = new ArrayList<Order>();
		custID = nextCustID;
		nextCustID ++;
	}
	
	public Customer() {
		custName = "";
		custID = 0;	
	}
	
	
	
	
	
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public ArrayList<Order> getOrderHistroty() {
		return orderHistroty;
	}
	public int getCustID() {
		return custID;
	}
	public void addToHistory(Order o) {
		orderHistroty.add(o);
	}
	
	
	
	
	
	
	
	

}
