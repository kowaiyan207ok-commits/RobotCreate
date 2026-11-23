package miniproject_Day2;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Library {
	Scanner s=new Scanner(System.in);
	Map<String,Book> map=new HashMap<>();
	
	public void addBook() {
		System.out.println("Enter book's id");
		String id=s.nextLine();
		System.out.println("Enter book's title");
		String title=s.nextLine();
		System.out.println("Enter book's author");
		String author=s.nextLine();
		
		Book bk=new Book(id,title,author);
		bk.setIsAvailable(true);
		map.put(id, bk);
		System.out.println("Successfully add new a book!");
	}
	
	public void showAllBook() {
		for(Map.Entry<String, Book> entry:map.entrySet()) {
			Book result=entry.getValue();
			System.out.println(result);
		}
		
	}
	
	public void borrowBook(String bookId) {
		boolean flag=false;
		for(Map.Entry<String, Book> entry:map.entrySet()) {
			
			if(entry.getKey().equalsIgnoreCase(bookId)) {
				flag=true;
				 Book book= entry.getValue();
			 if(book.isAvailable==true) {
				 
					System.out.println(book);
				    book.setIsAvailable(false);
				    System.out.println("Successfully borrow this book!");
				    break;
			 }else {
				 System.out.println("this book's not available!");
			 }
			  
			}
			
			  }
		if(!flag){
			System.out.println(" This's not found  id in the library!");
		} 
			
		
		
	}
	
	public void returnBook(String returnId) {
		boolean flag=false;
		for(Map.Entry<String, Book> entry:map.entrySet()) {
			Book book=entry.getValue();
		    if(entry.getKey().equalsIgnoreCase(returnId)) {
		    	flag=true;
		    	if(book.isAvailable==false) {
					 System.out.println(book);
					 book.setIsAvailable(true);
					 System.out.println("Successfully return this book!");
				 }else {
					 System.out.println("this book's  available!");
				 }
		    }
		}
		if(!flag) {
			System.out.println("Invaild id try again,please");
		}
	}
	

}
