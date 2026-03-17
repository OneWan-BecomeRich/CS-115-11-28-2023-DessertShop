package DessertShop;

public class Candy extends DessertItem implements SameItem<Candy>{
	
	
	 private Double candyWeight;
	 private Double pricePerPound;

	
	
	public Candy() {
		super();
		super.setPackaging("(Bag)");
		candyWeight = 0.0;
		pricePerPound = 0.0;	
		
	}

	public Candy(String n, double c, double p) {
		super(n);
		super.setPackaging("(Bag)");
		candyWeight = c;
		pricePerPound = p;
	}

	
	
	public double getCandyWeight() {
		return candyWeight;
	}

	public void setCandyWeight(double c) {
		candyWeight = c;
	}

	public Double getPricePerPound() {
		return pricePerPound;
	}

	public void setPricePerPound(double p) {
		pricePerPound = p;
	}
	
	public double calculateCost() {
		return pricePerPound*candyWeight;
	}

	
	
	public boolean sameItem(Candy other) {
		if(this.getName().equals(other.getName()) && this.getPricePerPound().equals(other.getPricePerPound())) {
			return true;
		}
		return false;
	}
	
	
	
	
	
	
    public String toString() {
		String line1 = String.format("%-8s\033[1m%s\033[0m ", this.getName(), this.getPackaging());
		String line2Pt1 =String.format("%.2flbs. @ $%.2f/lb.:", this.getCandyWeight(),this.getPricePerPound());
		String line2Pt2 =String.format("$%.2f", this.calculateCost());
		String line2Pt3 =String.format("[Tax: $%.2f]", this.calculateTax());
		String line2 = String.format("%s\n\t%-45s%s%17s", line1, line2Pt1, line2Pt2, line2Pt3);
		
		return line2;
	}
	
	

}
