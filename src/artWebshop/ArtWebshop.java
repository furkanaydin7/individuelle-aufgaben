package artWebshop;

import java.time.LocalDate;
import java.util.ArrayList;

public class ArtWebshop {
	
	protected ArrayList<Customer> customers;
	protected ArrayList<Artwork> artworks;
	protected ArrayList<Transaction> transactions;
	
	public ArtWebshop() {
		customers = new ArrayList<>();
		artworks = new ArrayList<>();
		transactions = new ArrayList<>();
	}
	
	public void addCustomer(Customer customer) {
		customers.add(customer);
		System.out.println("Customer added");
	}
	
	public void showCustomers() {
		for (Customer customer : customers) {
			System.out.println(customer.getFirstName() + " " + customer.getLastName() + ", ID: " + customer.getID());
		}
	}
	
	public void removeCustomer(int customerID) {
		for (Customer customer : customers) {
			if (customer.getID() == customerID && customer != null) {
				customers.remove(customer);
				System.out.println("Customer removed.");
			}
			else {
				System.out.println("Customer not found.");
			}
		}
	}
	
	public void addArtwork(Artwork artwork) {
		artworks.add(artwork);
		if (artwork.getClass() == Sculpture.class) {
			System.out.println("Sculpture added");
		}
		else {
			System.out.println("Painting added");
		}
	}
	public void showArtworks() {
		for (Artwork artwork : artworks) {
			if (artwork.getClass() == Sculpture.class) {
				System.out.println("Artwork: Sculpture" + ", ID: " + artwork.getID() + ", Title: " + artwork.getTitle() +
						", Price: " + artwork.getPrice() + ", Material: " + Sculpture.material.toString() +
						", Original: " + artwork.isOriginal());
			}
			if (artwork.getClass() == Painting.class) {
				System.out.println("Artwork: Painting" + ", ID: " + artwork.getID() + ", Title: " + artwork.getTitle() +
						", Price: " + artwork.getPrice() + ", Type: " + Painting.type.toString() +
						", Original: " + artwork.isOriginal());
			}
			System.out.println();
		}
	}
	
	public void removeArtwork(int artworkID) {
		for (Artwork artwork : artworks) {
			if (artwork.getID() == artworkID && artwork != null) {
				artworks.remove(artwork);
				System.out.println("Artwork removed.");
			}
			else {
				System.out.println("Artwork not found.");
			}
		}
	}
	
	public void transaction(int customerID, int artworkID, int quantity, PaymentMethod payment, LocalDate date) {
		Customer customer = getCustomer(customerID);
		Artwork artwork = getArtwork(artworkID);
		
		Transaction transaction = new Transaction(customer, artwork, quantity, artwork.getPrice(), payment, date);
		
		if (transaction.getCustomer() != null && transaction.getArtwork() != null && transaction.getQuantity() > 0 
				&& transaction.getPrice() > 0 && transaction.getPayment() != null && transaction.getDate() != null) {
			transactions.add(transaction);
			System.out.println("Transaction done.");
			System.out.println();
		}
		else {
			System.out.println("Can't do this transaction.");
			System.out.println();
		}
	}
	
	public void showTransactions() {
		System.out.println("Transactions:");
		for (Transaction transaction : transactions) {
			System.out.println("Transaction: " + transaction.getID());
			System.out.println("Customer: " + transaction.getCustomer().getFirstName() + " " + transaction.getCustomer().getLastName());
			System.out.println("Artwork: " + transaction.getArtwork().getTitle());
			System.out.println("Quantity: " + transaction.getQuantity() + ", Price: " + transaction.getPrice());
			System.out.println("Payment method: " + transaction.getPayment());
			System.out.println("Date: " + transaction.getDate());
			System.out.println();
		}
	}
	
	private Customer getCustomer(int customerID) {
		for (Customer customer : customers) {
			if (customer.getID() == customerID) {
				return customer;
			}
		}
		return null;
	}
	
	private Artwork getArtwork(int artworkID) {
		for (Artwork artwork : artworks) {
			if (artwork.getID() == artworkID) {
				return artwork;
			}
		}
		return null;
	}

}
