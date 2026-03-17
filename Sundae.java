package DessertShop;

public class Sundae extends IceCream {
	
	private String toppingName;
	private double toppingPrice;

	
	public Sundae() {
		super();
		super.setPackaging("(Boat)");
		toppingName = "";
		toppingPrice = 0.0;
		
	}

	public Sundae(String n, int sc, double pps, String tn, double tp) {
		super(n, sc, pps);
		super.setPackaging("(Boat)");
		toppingName = tn;
		toppingPrice = tp;
		
	}

	public String getToppingName() {
		return toppingName;
	}

	public void setToppingName(String tn) {
		this.toppingName = tn;
	}

	public double getToppingPrice() {
		return toppingPrice;
	}

	public void setToppingPrice(double tp) {
		this.toppingPrice = tp;
	}
	
	public double calculateCost() {
		
		return super.calculateCost() + this.toppingPrice;
	}
	
	public String toString() {
		String line1 = String.format("%-8s\033[1m%s\033[0m\n  ", this.getName(), this.getPackaging());
		String line2 =String.format("	%d scoops of %s ice cream @ $%.2f/scoop", this.getScoopCount(),this.getName(),this.getPricePerScoop());
		String line3Pt1 =String.format("%s topping of  @ $%.2f:", this.getToppingName(),this.getToppingPrice());
		String line3Pt2 =String.format("$%.2f", this.calculateCost());
		String line3Pt3 =String.format("[Tax: $%.2f]", this.calculateTax());
		String line3 =String.format("\n\t%-45s%s%17s", line3Pt1, line3Pt2, line3Pt3);
		return line1 + line2 + line3;
	}
		
		
	
	

}
