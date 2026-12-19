package EXCEPTIONS;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TrycatchException {

	public static void main(String[] args) {
		try(Scanner s=new Scanner(System.in);){
			Order order=new Order();
		System.out.println("Enter you want to amount");
		int qty=s.nextInt();
		order.OrderProcess(qty);
		}catch(OrderFailed e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		catch(InputMismatchException e) {
			System.out.println("Invalid input :Please enter numbers only.");
			
		}
		catch(ArithmeticException e) {
			System.out.println(e.getMessage());
			System.err.println(e.getMessage());
		}
		finally {
			System.out.println("Thank you for visiting our store!");
		}
	}

}

   class OrderFailed extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public OrderFailed(String message) {
		super(message);
	}
	   
   }
   
   class Order{
	    private int Quantity=50;
	   public void OrderProcess( int Qty )throws OrderFailed {
		   if(Quantity<Qty) {
			   throw new OrderFailed("Order failed: We do not have enouhg laptops in stock.");
		   }
		   else if(Qty<=0) {
			   throw new ArithmeticException("Order failed:Please enter a valid quantity greater than zero.");
		   }
	   
		     Quantity-=Qty;
	          System.out.println("Order successful! Remaining stock :["+Quantity+"]");
	   }
	  
		   
	   
	   
	   
	   
	   
	   } 
	   
	   
	   
	   
	   
  