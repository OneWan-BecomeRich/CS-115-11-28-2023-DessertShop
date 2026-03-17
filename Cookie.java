package DessertShop;

public class Cookie extends DessertItem implements SameItem<Cookie>{
	
	
	private int cookieQty;
	private double pricePerDozen;
	

	public Cookie() {
		super();
		super.setPackaging("(Box)");
		cookieQty = 0;
		pricePerDozen = 0.0;
	
	}

	public Cookie(String n, int cq, double pd) {
		super(n);
		super.setPackaging("(Box)");
		cookieQty = cq;
		pricePerDozen = pd;
		
	}

	public int getCookieQty() {
		return cookieQty;
	}

	public void setCookieQty(int cq) {
		this.cookieQty = cq;
	}

	public Double getPricePerDozen() {
		return pricePerDozen;
	}

	public void setPricePerDozen(double pd) {
		this.pricePerDozen = pd;
	}
	
	public double calculateCost() {
		return (pricePerDozen/12)*cookieQty;
	}
	
	
	public boolean sameItem(Cookie other) {
		if(this.getName().equals(other.getName()) && this.getPricePerDozen().equals(other.getPricePerDozen())) {
			return true;
		}
		return false;
	}
	
	
	
	
	
	
	public String toString() {
		String line1 = String.format("%-8s\033[1m%s\033[0m  ", this.getName(), this.getPackaging());
		String line2Pt1 =String.format("%d cookies @ $%.2f/dozen:", this.getCookieQty(),this.getPricePerDozen());
		String line2Pt2 =String.format("$%.2f", this.calculateCost());
		String line2Pt3 =String.format("[Tax: $%.2f]", this.calculateTax());
		String line2 = String.format("%s\n\t%-45s%s%17s", line1, line2Pt1, line2Pt2, line2Pt3);
		return line2;
	}
	
	
	
	
	

}
