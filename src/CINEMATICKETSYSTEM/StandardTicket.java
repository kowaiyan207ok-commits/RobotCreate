package CINEMATICKETSYSTEM;

public class StandardTicket extends Ticket implements Discountable{

	public StandardTicket(String movieName, double price) {
		super(movieName, price);
		
	}

	@Override
	public double applyDiscount(double discountPrice) {
	 
		double finalPrice=discountPrice-(discountPrice*0.10);
		return finalPrice;
	}

	@Override
	double calculateFinalPrice() {
		return this.applyDiscount(getPrice());
		
	}

}
