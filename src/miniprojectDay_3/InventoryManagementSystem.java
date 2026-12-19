package miniprojectDay_3;

import java.util.Scanner;

public class InventoryManagementSystem {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Inventory ivt=new Inventory();
		while(true) {
			
			System.out.println("*******************");
			System.out.println("1.Add New Product");
			System.out.println("2.Show All Stock");
			System.out.println("3.Update Stock(Add/Reduce)");
			System.out.println("4.Search Product");
			System.out.println("5.Exit ");
			System.out.println("*******************");
			System.out.println("enter your choice");
			int choice=Integer.parseInt(s.nextLine());
			switch(choice) {
			case 1:ivt.addProduct();
				   break;
			       
			case 2:ivt.showInventory();
				   break;
				   
			case 3:System.out.println("Enter product id");
			       String id=s.nextLine();
				  ivt.updateStock(id);
				   break;
			case 4:System.out.println("Enter product id");
		          String id1=s.nextLine();
			      ivt.searchProduct(id1);
				break;
			case 5:System.out.println("thanks for use this program");
			       return;
			       
			default:System.out.println("Invalid choice");
			
			}
			
		}
	}

}
