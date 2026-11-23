package _day3_10;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menus {
	
	public static void showMenus() {
	Scanner sc=new Scanner(System.in);

	List<Product>product=new ArrayList<>();
	while(true) {
	System.out.println("1.Electronics Management");
	System.out.println("2.Clothing Management");
	System.out.println("3.Show All Inventory Report");
    System.out.println("4.Exit");
	System.out.println("+++++++++++++++++++++++++++");
	System.out.println("choose an option");
	
	
	try{
		int choice=Integer.parseInt(sc.nextLine());
	switch(choice) {
	
	case 1:electronics(sc,product);
	       break;
	case 2:clothing(sc,product);
	       break;
	case 3:showAll(sc,product);
	       break;
	case 4:System.out.println("Thanks for use this program");
	       return;
	default:System.out.println("Invaild choice");
	
	}
	}catch(NumberFormatException e) {
		System.out.println("Error: Please enter a valid number(e.g. 1,2,3,4)");
	}
	
	 }
	
	}
	
	
	
	    //This's ShowAll Inventory
      private static void showAll(Scanner sc, List<Product> product) {
		if(product.isEmpty()) {
			System.out.println("No items.Please add new items.");
		}else {
			for(Product p:product) {
				p.generateReport();
				System.out.println("Tax :"+p.calculateTax());
			}
			System.out.println("==================");
		}
		
	}




	  //This's Clothing menus
	private static void clothing(Scanner s,List<Product>product) {
		System.out.println("Clothing Menu");
		System.out.println("1.Add Item");
		System.out.println("2.Show Items");
		System.out.println("++++++++++++++");
		System.out.println("choose an option");
		try{int choice=Integer.parseInt(s.nextLine());
		switch(choice) {
		case 1:System.out.println("Enter item  id");
		       String id=s.nextLine();
		       System.out.println("Enter item name");
		       String name=s.nextLine();
		       System.out.println("Enter   price");
		       double price=Double.parseDouble(s.nextLine());
		       System.out.println("Enter  quantity");
		       int qty=Integer.parseInt(s.nextLine());
		       System.out.println("Enter return day ");
		       int day=Integer.parseInt(s.nextLine());
		       Clothing cc=new Clothing(id,name,price,qty,day);
		       product.add(cc);
		       System.out.println("Successfully add new Clothing");
		       
	           break;
	  case 2: boolean found=false;
	          for(Product p:product) {
	        	   if(p instanceof Clothing) {
	        		   p.generateReport();
	        		   System.out.println("Tax :"+p.calculateTax());
	        		   found=true;
	        	   }
	          }
	          if(!found) {
	        	     System.out.println("No clothing items found! Please add new items");
	          }
	      
		       break;
     default:System.out.println("Invaild choice");
		}
		}catch(NumberFormatException e) {
			System.out.println("Please enter a valid number!(e.g. 1,2)");
		}
	}
	//This's Electronics menus
	private static void electronics(Scanner s,List<Product> product) {
		System.out.println("Electronics Menu");
		System.out.println("1.Add Item");
		System.out.println("2.Show Items");
		System.out.println("3.Update Items");
		System.out.println("4.Delete Items");
		System.out.println("++++++++++++++");
		System.out.println("choose an option");
		try{int choice=Integer.parseInt(s.nextLine());
		switch(choice) {
		case 1:System.out.println("Enter item  id");
		       String id=s.nextLine();
		       System.out.println("Enter item name");
		       String name=s.nextLine();
		       System.out.println("Enter   price");
		       double price=Double.parseDouble(s.nextLine());
		       System.out.println("Enter  quantity");
		       int qty=Integer.parseInt(s.nextLine());
		       System.out.println("Enter warrantyMonths ");
		       int wm=Integer.parseInt(s.nextLine());
		       Electronics ee=new Electronics(id,name,price,qty,wm);
		       product.add(ee);
		       System.out.println("Successfully add new electronic");
	           break;
	  case 2:  boolean found=false;
	           for(Product p:product) {
	        	   if(p instanceof Electronics) {
	        		   p.generateReport();
	        		   System.out.println("Tax :"+p.calculateTax());
	        		   found =true;
	        	   }
	           }
		       if(!found) {
		    	     System.out.println("No electronics items found.Please add new items.");
		       }
	            break;
	  
	  case 3:  System.out.println("Enter update id") ;
	           updateElectronics(s,product);
	           break;
	  case 4:  System.out.println("Enter delete id");
	           deleteElectronic(s,product);
	           break;
	    default:System.out.println("Invaild choice");
		
		}
		}catch(NumberFormatException e) {
			System.out.println("Please enter a valid number! (e.g.1,2)");
		}
	}



	private static void deleteElectronic(Scanner s, List<Product> product) {
		
		try{
			System.out.println("Enter id");
			       String deleteid=s.nextLine();
			       boolean removed=product.removeIf(p -> p.getId().equalsIgnoreCase(deleteid));
			       if(removed) {
			    	   System.out.println("Successfully deleted the item!");
			       }
			       if(!removed) {
			    	    System.out.println("Item not found with id:"+deleteid);
			       }
			       
			       
			
			
			}catch(NumberFormatException e) {
			System.out.println("Please enter a valid(e.g.1,2,3,4) ");
		}
		
	}



	private static void updateElectronics(Scanner s, List<Product> product) {
		System.out.println("1. Update Price Only");
		System.out.println("2. Update Stock Only");
		System.out.println("3. Update Both");
		System.out.println("4. Back ");
		System.out.println("++++++++++++++");
		System.out.println("Choose an option");
		try{
			int choice=Integer.parseInt(s.nextLine());
			switch(choice) {
			case 1:System.out.println("Enter update id");
			       String id=s.nextLine();
				   System.out.println("Enter new price");
			       double nPrice=Double.parseDouble(s.nextLine());
			       boolean found=false;
			       for(Product p:product) {
			    	   if(p.getId().equalsIgnoreCase(id)) {
			    	    if(p instanceof Electronics) {
			    	    	  p.setPrice(nPrice);
			    	    	  found=true;
			    	    	  System.out.println("Successfully update electronic's price.");
			    	    }
			       
			        }
			    	   }
			       if(!found) {
			    	    System.out.println("Not found id!");
			        }
			       
			       break;
			       
			case 2:System.out.println("Enter update id");
			       String sid=s.nextLine();
			       System.out.println("Enter update stock quantity");
			       int qty=Integer.parseInt(s.nextLine());
			       boolean found1=false;
			       for(Product p:product) {
			    	   if(p.getId().equalsIgnoreCase(sid)) {
			    	    if(p instanceof Electronics) {
			    	    	  p.setStock(qty);
			    	    	  found1=true;
			    	    	  System.out.println("Successfully update electronic's stock.");
			    	    }
			       }
			       }
			       if(!found1) {
			    	    System.out.println("Not found id!");
			       }
			       break;
			       
			case 3:System.out.println("Enter update id");
		           String bId=s.nextLine();
		           System.out.println("Enter new price");
			       double price=Double.parseDouble(s.nextLine());
			       System.out.println("Enter update stock quantity");
			       int qty1=Integer.parseInt(s.nextLine());
			       boolean found2=false;
			       for(Product p:product) {
			    	   if(p.getId().equalsIgnoreCase(bId)) {
			    	    if(p instanceof Electronics) {
			    	    	  p.setStock(qty1);
			    	    	  p.setPrice(price);
			    	    	  found2=true;
			    	    	  System.out.println("Successfully update electronic's stock and price");
			    	    }
			       }
			      }
			       if(!found2) {
			    	    System.out.println("Not found id!");
			       }
			       
			       
				  break;
				  
			case 4:showMenus();
				  break;
			default:System.out.println("Invalid choice");	  
			       
			       
			       
			}
			
			}catch(NumberFormatException e) {
			System.out.println("Please enter a valid(e.g.1,2,3,4) ");
		}
		
	}
	

}

			
			
			
			
			
			
			
			
			
		