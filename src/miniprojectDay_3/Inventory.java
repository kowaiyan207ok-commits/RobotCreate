package miniprojectDay_3;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Inventory {
	
	Map<String,Product> map=new HashMap<>();
	Scanner s=new Scanner(System.in);
	
	public void addProduct() {
		System.out.println("Enter item's id");
		String id=s.nextLine();
		System.out.println("Enter item's name");
		String name=s.nextLine();
		System.out.println("Enter item's price");
	    BigDecimal price=inputPrice();
		System.out.println("Enter item's quantity");
	    int qty=Integer.parseInt(s.nextLine());
	    Product p=new Product(id,name,price,qty);
	    map.put(id,p);
	    System.out.println("Successfully add new Item");
	    
		}
		
	
	
	public void showInventory() {
		for(Map.Entry<String, Product>entry:map.entrySet()) {
			Product pd=entry.getValue();
			System.out.println(pd);
		}
		
	}
	
	public void updateStock(String id) {
		boolean idFlag=false;
		for(Map.Entry<String, Product>entry:map.entrySet()) {
			Product pp=entry.getValue();
			if(pp.getId().equals(id)) {
				idFlag=true;
				updateMenu(pp);
				
			}
			
		}
		if(!idFlag) {
			System.out.println("Not found this's id");
		}
		
	}
	private void updateMenu(Product pp1) {
            System.out.println("1. Increase Quantity(Stock In)");
            System.out.println("2. Decrease Quantity(Stock Out/Sell)");
            System.out.println("3. Update Price");
            int choose=Integer.parseInt(s.nextLine());
            switch(choose) {
            case 1:System.out.println("Enter quantity to add");
                   int addQty=Integer.parseInt(s.nextLine());
                   pp1.setQuantity(pp1.getQuantity()+addQty);
                   System.out.println("Stock increased successfully!");
                   break;
            case 2:System.out.println("Enter quantity to reduce");
                   int reduceQty=Integer.parseInt(s.nextLine());
                   pp1.setQuantity(pp1.getQuantity()-reduceQty);
                   System.out.println("Stock decreased successfully!");
                   break;
            
            case 3:System.out.println("Enter new price");
                   BigDecimal newPrice=inputPrice();
                   pp1.setPrice(newPrice);
                   System.out.println("Price updated successfully!");
                   break;
                   
            default:System.out.println("Invaild choose");
            
            }
		
		
		
	}



	public void searchProduct(String id) {
		boolean idFlag=false;
		for(Map.Entry<String, Product>entry:map.entrySet()) {
			Product pp=entry.getValue();
			if(pp.getId().equals(id)) {
				idFlag=true;
				System.out.println(pp);
			}
			
		}
		if(!idFlag) {
			System.out.println("Not found this's id");
		}
		
	}
	public BigDecimal inputPrice() {
		return new BigDecimal(s.nextLine());
	}

}
