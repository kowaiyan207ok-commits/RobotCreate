package EXCEPTIONS;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ThrowsException {
  
	public static void main(String[] args) {
		BusinessLogic bb=new BusinessLogic();
		Scanner s=new Scanner(System.in);
		try{double amount=s.nextDouble();
		bb.withdraw(amount);
		}catch(InsufficientThrows e) {
			System.out.println(e.getMessage());
		}
		catch(InputMismatchException e) {
			System.out.println("please enter a valid number");
		}
		
		catch(Exception e) {
			System.out.println("An unexpected error occurred!");
		}
		finally {
			s.close();
		}
		System.out.println("Normal flow program");

	}

}


   class InsufficientThrows extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	   public InsufficientThrows(String message) {
		   super(message);
	   }
   
   }
   
   class BusinessLogic{
	   private double balance=700.9;
	    public void withdraw(double amount)throws InsufficientThrows {
	    	
	    		if(balance<amount)  {
	    			throw new InsufficientThrows("Insufficient balance!");
	    		}	
	    		balance-=amount;
	    		System.out.println("Withdrawal amount:"+amount);
	    		System.out.println("Remaining balance :"+balance);
	    	
	    	
	    }
	   
	   
   }
   
   
