package CINEMATICKETSYSTEM;

import java.util.Scanner;

public class TestTicket {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Discountable [] tickets=new Discountable[2];
		for(int i=0;i<tickets.length;i++) {
		System.out.println("Enter Ticket type==1.Standard Ticket or 2.Vip Ticket");
		int type=s.nextInt();
		s.nextLine();
		System.out.println("Enter Movie Name");
		String movie=s.nextLine();
		System.out.println("Enter Tickets Price");
		double price=s.nextDouble();
		if(type==1) {
			tickets[i]=new StandardTicket(movie,price);
		}else {
			tickets[i]=new VipTicket(movie,price);
		}
		double finalPrice=tickets[i].applyDiscount(price);
		System.out.println("Your Final Ticket  Price is :"+finalPrice);
		System.out.println("=====================");
		}
		
		
		
		
	}

}
