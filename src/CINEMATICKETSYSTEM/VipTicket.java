package CINEMATICKETSYSTEM;

public class VipTicket extends Ticket implements Discountable{

	public VipTicket(String movieName, double price) {
		super(movieName, price);
		
	}

	@Override
	public double applyDiscount(double discountPrice) {
		
	   double finalPrice=discountPrice-(discountPrice*0.20);
	   return finalPrice;
	}

	@Override
	double calculateFinalPrice() {
		
		return this.applyDiscount(getPrice()+5);
	}

	
}
