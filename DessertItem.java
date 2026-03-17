package DessertShop;


public abstract class DessertItem implements Packaging, Comparable<DessertItem>{
	
	
	private String name;
	private double taxPercent = 0.0725;
	private String packaging;
	
	
	
	public String getPackaging() {
		return packaging;
	}

	public void setPackaging(String packaging) {
		this.packaging = packaging;
	}
	
	
	

	public double getTaxPercent() {
		return taxPercent;
	}

	public void setTaxPercent(double taxPercent) {
		this.taxPercent = taxPercent;
	}
	
	

	public DessertItem() {
		
		this.name = "";
						
	}
	
	public DessertItem(String n) {
		
		this.name = n;
		
	}
	
			
	

	public String getName() {
		return name;
	}

	public void setName(String n) {
		this.name = n;
	}
	
	
	public abstract double calculateCost();
	
	public double calculateTax() {
		return taxPercent*calculateCost();
	
	}
	
	public int compareTo(DessertItem other) {
		if(this.calculateCost() > other.calculateCost()) {
			return 1;
		}else if (this.calculateCost() < other.calculateCost()) {
			return -1;
		}
		return 0;
	}
	
	
	
	
	

}
