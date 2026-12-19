package MiniProject_Day1;

import java.util.Scanner;

public class BankAccountSystem {

	public static void main(String[] args) {
         Scanner s=new Scanner(System.in);
         BankAccount bank=new BankAccount();
         while(true) {
        	    System.out.println("========================");
        	    System.out.println(" Choose what you want");
        	    System.out.println("1.add money");
        	    System.out.println("2. withdraw");
        	    System.out.println("3. exit");
        	    System.out.println("========================");
        	    int choice=Integer.parseInt(s.nextLine());
        	    
        	    switch(choice) {
        	    case 1: System.out.print("Enter bank account balance:");
        	            double balance=Double.parseDouble(s.nextLine());
        	            System.out.println("Enter your bank account pin");
        	            String pin=s.nextLine();
        	             bank.deposit(balance);
        	             bank.setPin(pin);
        	             
        	             System.out.println(" Deposit Successful!");
        	            break;
        	    case 2:System.out.print("enter want to withdraw amount :");
        	           double amount=Double.parseDouble(s.nextLine());
        	           System.out.println("enter your pin");
        	           String pin1=s.nextLine();
        	           bank.withdraw(amount, pin1);
        	           break;
        	    case 3:System.out.println("thank you ");
        	           return;
        	           
        	   default :System.out.println("invalid type!");
        	    }
        	    
        	 
         }

	}

}		
