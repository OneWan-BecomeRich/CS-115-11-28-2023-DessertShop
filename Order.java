package DessertShop;

import java.util.ArrayList;

public class Order implements Payable{
	
	private ArrayList<DessertItem> order;
	private PayType payMethond;
	
	
	
	public Order() {
	 order = new ArrayList<DessertItem>();
	 payMethond = PayType.CASH;
	 
	
	}


	public ArrayList<DessertItem> getOrderList() {
		return order;
	}
	
	
	
	
	public void addItem(DessertItem dessert) {
		if(dessert instanceof Candy) {
			for(DessertItem existing : this.order) {
				if(existing instanceof Candy) {
					if(((Candy) dessert).sameItem((Candy)existing)) {
						((Candy)existing).setCandyWeight(((Candy)existing).getCandyWeight() + ((Candy)dessert).getCandyWeight());
						return;
					}
				}
			}
		}
		
		if(dessert instanceof Cookie) {
			for(DessertItem existing : this.order) {
				if(existing instanceof Cookie) {
					if(((Cookie) dessert).sameItem((Cookie)existing)) {
						((Cookie)existing).setCookieQty(((Cookie)existing).getCookieQty() + ((Cookie)dessert).getCookieQty());
						return;
					}
				}
			}
		}
		
		
		
		order.add(dessert);
	}
	
	
	
	
	
	
	
	
	public int orderSize() {
		return order.size();
	}
	
	
	
	
	public double orderCost() {
		double total = 0;
		for(DessertItem dessert: order) {
			total += dessert.calculateCost();
			
		}
		return total;
	}


		
	
	public double orderTax() {
		double total1 = 0;
		for(DessertItem dessert: order) {
			total1 += dessert.calculateTax();
			
		}
		return total1;
		
		
	}
	
	
	
	public PayType getPayType() {
		return payMethond;
	}
	
	
	public void setPayType(PayType payMethond) {
		this.payMethond = payMethond;
	}
	
	
	
	
	
	
			
	
     public String toString() {
    	 String finalOutput = "";
    	 finalOutput += "\n---------------------------Receipt------------------------------------------\n";
    	 for(DessertItem order : this.order) { 
    		 finalOutput += order +"\n";	 
     }
    	 
    	 finalOutput += "----------------------------------------------------------------------------\n";
    	 
    	 String line1 = String.format("Total number of items in order: %d\n", this.orderSize()); 
    	 String orderSubtotals = String.format("$%.2f", this.orderCost());
    	 String orderSubtotals1 = String.format("[Tax: $%.2f]", this.orderTax());
    	 String line2P1 = String.format("Order Subtotals:%42s %16s\n\n" , orderSubtotals, orderSubtotals1);
    	 String orderSubtotals2 = String.format("$%.2f", this.orderCost() + this.orderTax());
    	 String line2P2 = String.format("Order Total:%46s\n", orderSubtotals2);
    	 String line2P3 = String.format("----------------------------------------------------------------------------");
    	 String line2 =String.format("%s%s%s", line2P1, line2P2, line2P3);
    	 return finalOutput + line1 + line2 + "\n" + "Paid for with " + this.getPayType();
    	 
    	 
    	 
	}


	

     
     
     
     
     
     
     
     
     
}
	
	

	
	
	
	
	
	

	
		
	


