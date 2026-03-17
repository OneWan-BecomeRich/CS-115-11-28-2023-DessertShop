package DessertShop;

public interface Payable {
	
	
	
	
	enum PayType{
		PHONE, CASH, CARD
	}
	
	public abstract PayType getPayType();
	public abstract void setPayType(PayType paymentMethod);
	

}
