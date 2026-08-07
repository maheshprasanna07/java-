package task6;
import java.util.Scanner;
public class project {
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		 System.out.print("Enter the name : ");
		 String name  = sc.nextLine();
    
		 System.out.print("Enter the phone number : ");
		 String no  = sc.nextLine();
		  

		        int choice, quantity;
		        double price = 0, total;

		        System.out.println("================================");
		        System.out.println("      BIKE STORE     ");
		        System.out.println("================================");
		        System.out.println("1. TVS (EV BIKE)   ");
		        System.out.println("2.  PLUSER (NS 160)    ");
		        System.out.println("3. Yamaha FZ       ");
		        System.out.println("4. DUKE     ");
		        System.out.println("5. Exit");

		        System.out.print("\nEnter Your Choice: ");
		        choice = sc.nextInt();

		        switch (choice) {
		            case 1:
		               
		                System.out.println("Selected Bike: TVS (EV BIKE) ");
		                break;

		            case 2:
		             
		                System.out.println("Selected Bike:  PLUSER (NS 160)");
		                break;

		            case 3:
		               
		                System.out.println("Selected Bike: Yamaha FZ");
		                break;

		            case 4:
		               
		                System.out.println("Selected Bike:  DUKE  ");
		                break;

		            case 5:
		                System.out.println("Thank You for Visiting!");
		                return;

		            default:
		                System.out.println("Invalid Choice!");
		                return;
		                
		        }

		        System.out.print("Enter price: ");
		        price = sc.nextInt();
		    
		        
		        
		        System.out.print("Enter quantity: ");
		        quantity= sc.nextInt();
		        
		        

		        total = price * quantity;

		        System.out.println("\n========== BILL ==========");
		        break;
		        
		        System.out.println("Bike Price   : Rs." + price);
		        break;
		        
		        System.out.println("Quantity     : " + quantity);
		        
		        System.out.println("Total Amount : Rs." + total);
		        
		        System.out.println("==========================");
		        
		        
		        
		        System.out.println("Thank You! Visit Again.");

		        sc.close();
		    }
		


	}


