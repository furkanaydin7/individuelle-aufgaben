package artWebshop;

import java.time.LocalDate;
import java.util.Scanner;

public class ArtWebshopMain {

	public static void main(String[] args) {
		ArtWebshop artWebshop = new ArtWebshop();
		Scanner in = new Scanner(System.in);
		int answer = -1;
		
		while (answer != 0) {
			System.out.println("Art Webshop");
            System.out.println("1: Add Customer");
            System.out.println("2: Show Customers");
            System.out.println("3: Remove Customer");
            System.out.println("4: Add Artwork");
            System.out.println("5: Show Artworks");
            System.out.println("6: Remove Artwork");
            System.out.println("7: Transaction");
            System.out.println("8: Show Transactions");
            System.out.println("0: Quit");
            System.out.print("Enter a number: ");
            System.out.println();
            
            answer = in.nextInt();
            
    		if (answer == 1) {
    			System.out.println("Enter first name:");
    			String firstName = in.next();
    			System.out.println("Enter last name:");
    			String lastName = in.next();
    			System.out.println("Enter email:");
    			String email = in.next();
    			
    			Customer customer = new Customer(firstName, lastName, email);
    			artWebshop.addCustomer(customer);
    		}
    		else if (answer == 2) {
    			artWebshop.showCustomers();
    		}
    		else if (answer == 3) {
    			System.out.println("Enter ID of the customer:");
    			int customerID = in.nextInt();
    			
    			artWebshop.removeCustomer(customerID);
    		}
    		else if (answer == 4) {
    			System.out.println("Enter the type of the artwork (Sculpture/Painting):");
    			String artworkType = in.next();
    			System.out.println("Enter title of the artwork:");
    			String title = in.next();
    			System.out.println("Enter price of the artwork:");
    			double price = in.nextDouble();
    			System.out.println("Enter 'true' or 'false' for originality of the artwork:");
    			boolean original = in.nextBoolean();
    			
    			if (artworkType.equals("Sculpture")) {
    				System.out.println("Enter material of the sculpture: (Wood/Clay/Bronze)");
    				String materialStr = in.next();
    				Material material = Material.valueOf(materialStr);
    				
    				Sculpture sculpture = new Sculpture(title, price, original, material);
    				artWebshop.addArtwork(sculpture);
    			}
    			else if (artworkType.equals("Painting")) {
    				System.out.println("Enter paint type of the painting (Watercolor/Oil):");
    				String paintTypeStr = in.next();
    				PaintType paintType = PaintType.valueOf(paintTypeStr);
    				
    				Painting painting = new Painting(title, price, original, paintType);
    				artWebshop.addArtwork(painting);
    			}
    		}
    		else if (answer == 5) {
    			artWebshop.showArtworks();
    		}
    		else if (answer == 6) {
    			System.out.println("Enter ID of the artwork:");
    			int artworkID = in.nextInt();
    			
    			artWebshop.removeArtwork(artworkID);
    		}
    		else if (answer == 7) {
    			System.out.println("Transaction: ");
    			System.out.println("Enter customer ID:");
    			int customerID = in.nextInt();
    			System.out.println("Enter artwork ID: ");
    			int artworkID = in.nextInt();
    			System.out.println("Enter quantity: ");
    			int quantity = in.nextInt();
    			System.out.println("Enter the payment method (Cash/Paypal/Visa/Mastercard): ");
    			String paymentStr = in.next();
    			PaymentMethod payment = PaymentMethod.valueOf(paymentStr);
    			System.out.println("Enter the transaction date: ");
    			System.out.println("Year:");
    			int year = in.nextInt();
    			System.out.println("Month:");
    			int month = in.nextInt();
    			System.out.println("Day:");
    			int day = in.nextInt();
    			LocalDate date = LocalDate.of(year, month, day);
    			
    			artWebshop.transaction(customerID, artworkID, quantity, payment, date);
    		}
    		else if (answer == 8) {
    			artWebshop.showTransactions();
    		}
		}

	}

}
