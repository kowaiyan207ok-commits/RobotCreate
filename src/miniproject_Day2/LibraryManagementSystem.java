package miniproject_Day2;

import java.util.Scanner;

public class LibraryManagementSystem {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Library library=new Library();
		while(true) {
			System.out.println("*******************");
			System.out.println("1.Add New Book");
			System.out.println("2.Show All Book");
			System.out.println("3.Borrow Book");
			System.out.println("4.return Book");
			System.out.println("5.Exit ");
			System.out.println("*******************");
			System.out.println("enter your choice");
			int choice=Integer.parseInt(s.nextLine());
			
			switch(choice) {
			case 1:library.addBook();
				   break;
			       
			case 2:library.showAllBook();
				   break;
				   
			case 3:System.out.println("Enter borrow book's id");
			       String id=s.nextLine();
				  library.borrowBook(id);
				   break;
			case 4:System.out.println("Enter return book's id");
		          String returnid=s.nextLine();
			      library.returnBook(returnid);
				break;
			case 5:System.out.println("thanks for use this library system");
			       return;
			       
			default:System.out.println("Invalid choice");
			
			}
			
		}

	}

}
