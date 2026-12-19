package _day3_10;

public class Electronics extends Product {
	private int warrantyMonths;
	public Electronics(String id, String name, double price, int stock,int wm) {
		super(id, name, price, stock);
		this.warrantyMonths=wm;
	}
	public int getWarrantyMonths() {
		return this.warrantyMonths;
		}

	
	

	@Override
	public void generateReport() {
		System.out.println("Electronics Report:"+this.getId()+" |"+this.getName()+"|"+this.getPrice()+"|"
				+this.getStock()+"|"+this.warrantyMonths);
		
		
		
	}

	@Override
	double calculateTax() {
		
		return this.getPrice()*0.10;
	}

}
