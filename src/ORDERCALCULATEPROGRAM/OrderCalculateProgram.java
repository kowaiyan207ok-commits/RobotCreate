package ORDERCALCULATEPROGRAM;

import java.util.Scanner;

public class OrderCalculateProgram {
	
	public static void main(String []args) {
	OrderCalculateProgram ocp=new OrderCalculateProgram();
	      Scanner s=new Scanner(System.in);
	     System.out.println("Enter type 1.item1  2.item2");
	      String item=ocp.inputReq(s);
	      switch(item) {
	      case "1" :System.out.println("Enter item name");
	                String itemName=ocp.inputReq(s);
	                ocp.calculatePrice(itemName);
	                break;
	                
	      case "2" :System.out.println("Enter item name1") ;
	                String item1=ocp.inputReq(s);
	                System.out.println("Enter item name2");
	                String item2=ocp.inputReq(s);
	                ocp.calculatePrice(item1, item2);
	                break;
	                
	      default :System.out.println("wrong input!");          
	      
	      
	      s.close();
	      
	      
	      
	      
	      }
	
	
	}
	
	
	
	
	
	private String inputReq(Scanner sc) {
		return sc.nextLine();
	}
	
	public double calculatePrice(String item1) {
		return finalPrice(10.0);
	}
    public double calculatePrice(String item1,String item2) {
    	return finalPrice(18.0);
    }
    public double finalPrice(double price) {
    	System.out.println("your total amount :"+price);
    	return price ;
    }
}
