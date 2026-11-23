package _day3_10;

public class Clothing extends Product {
	private int returnDay;
	
	public Clothing(String id, String name, double price, int stock,int returnDay) {
		super(id, name, price, stock);
		this.returnDay=returnDay;
	}
	public int getReturnDay() {
		return this.returnDay;
	}

	

	@Override
	public void generateReport() {
		System.out.println("Clothing Report:"+this.getId()+" |"+this.getName()+"|"+this.getPrice()+"|"
				+this.getStock()+"|"+this.getReturnDay());
		
	}

	@Override
	double calculateTax() {
		
		return this.getPrice()*0.05 ;
	}

}
