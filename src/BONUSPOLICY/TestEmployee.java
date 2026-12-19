package BONUSPOLICY;

import java.util.Scanner;

public class TestEmployee {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter your name");
		String name=s.nextLine();
		System.out.println("enter your base Salary ");
		double salary=s.nextDouble();
		FullTimeEmployee obj=new FullTimeEmployee(name,salary);
		double totalSalary=obj.calculateTotalSalary();
		System.out.println("your salary is :"+totalSalary);

	}

}
