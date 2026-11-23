package PAYMENT_SYSTEM;

import java.util.Scanner;

public class Payment {
	public void pay(double amount) {
		System.out.println("Paying $"+amount+" with Cash");
	}
	public void pay(double amount,String cardType) {
		System.out.println("Paying $"+amount+" using "+cardType+" card.");
	}
	public static void main(String args[]) {
		 
		 Scanner s=new Scanner(System.in);
		 Payment payment=new Payment();
		 CreditCardPayment creditCard=new CreditCardPayment();
		 System.out.println("Enter amount");
		 double amount=s.nextDouble();
		 System.out.println("Enter cardType 1.Payment || 2.CreditCard");
		 String type=s.next();
		 switch(type) {
		 
		 case "Payment" :payment.pay(amount);
		                  payment.pay(amount, type);
		                  break;
		            
		 case "CreditCard" : creditCard.pay(amount);
			               creditCard.pay(amount, type);
		                   break;
		           
		  default :System.out.println("Wrong input!");
		 }
		 
		  }
		 
		} 
		 
		 //*************************************************************
	
	 class CreditCardPayment extends Payment{
		
		@Override
		public void pay(double amount, String cardType) {
			
			double totalAmount=(amount*1.02);
			System.out.println("Paying $"+totalAmount+" Via "+cardType+ "(includes 2% fee).");
		}
	}
	




	
  
	 
	 
		 
