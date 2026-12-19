package SHAPE;

import java.util.Scanner;

public class TestShape {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter circle is radius");
		double radius=s.nextDouble();
		Circle circle=new Circle(radius);
		double area=circle.calculateArea();
		System.out.println("This circle area is :"+String.format("%.2f", area));

	}

}
