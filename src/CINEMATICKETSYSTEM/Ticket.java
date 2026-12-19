package CINEMATICKETSYSTEM;

public abstract class Ticket   {
	
	private String movieName;
	private double price;
	public Ticket(String movieName, double price) {
		
		this.movieName = movieName;
		this.price = price;
	}

	abstract double calculateFinalPrice();

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	} 
}
