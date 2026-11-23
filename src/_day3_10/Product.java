package _day3_10;

public abstract class Product implements Reportable{
	private String id;
	private String name;
	private double price;
	private int stock;
	public Product(String id, String name, double price, int stock) {
		
		this.id = id;
		this.name = name;
		this.price = price;
		this.stock = stock;
	}
	
	
	public String getId() {
		return id;
	}


	public String getName() {
		return name;
	}



	public double getPrice() {
		return price;
	}


	public int getStock() {
		return stock;
	}
	



	public void setId(String id) {
		this.id = id;
	}


	public void setName(String name) {
		this.name = name;
	}


	public void setPrice(double price) {
		this.price = price;
	}


	public void setStock(int stock) {
		this.stock = stock;
	}


	public void reduceStock(int amount)throws OutOfStockException {
		if(amount>stock) {
			throw new OutOfStockException("Not enough Stock for "+name); 
		}else {
			stock-=amount;
		}
	}
	
	abstract double calculateTax();
	

}


	


	

	

	