package DessertShop;

public class IceCream extends DessertItem {
	
	
	private int scoopCount;
	private double pricePerScoop;
	
	
	
	public IceCream() {
		super();
		super.setPackaging("(Bowl)");
		scoopCount = 0;
		pricePerScoop = 0;
		
	}

	public IceCream(String n, int sc, double pps) {
		super(n);
		super.setPackaging("(Bowl)");
		scoopCount = sc;
		pricePerScoop = pps;
		
	}

	public int getScoopCount() {
		return scoopCount;
	}

	public void setScoopCount(int sc) {
		this.scoopCount = sc;
	}

	public double getPricePerScoop() {
		return pricePerScoop;
	}

	public void setPricePerScoop(double pps) {
		this.pricePerScoop = pps;
	}
	
	public double calculateCost() {
	
		return this.pricePerScoop * this.scoopCount;
	}
	
	public String toString() {
		String line1 = String.format("%-8s\033[1m%s\033[0m ", this.getName(), this.getPackaging() );
		String line2Pt1 =String.format("%d scoops @ $%.2f/scoop :", this.getScoopCount(),this.getPricePerScoop());
		String line2Pt2 =String.format("$%.2f", this.calculateCost());
		String line2Pt3 =String.format("[Tax: $%.2f]", this.calculateTax());
		String line2 = String.format("%s\n\t%-45s%s%17s", line1, line2Pt1, line2Pt2, line2Pt3);
		return line2;
	}
	
	
	

}
