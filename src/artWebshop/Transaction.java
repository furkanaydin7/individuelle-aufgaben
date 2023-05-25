package artWebshop;

import java.time.LocalDate;

public class Transaction {
	protected static int nextID = 0;
	
	protected final int ID;
	protected Customer customer;
	protected Artwork artwork;
	protected int quantity;
	protected double price;
	protected PaymentMethod payment;
	protected LocalDate date;
	
	public Transaction(Customer customer, Artwork artwork, int quantity, double price, PaymentMethod payment, LocalDate date) {
		this.ID = nextID++;
		this.customer = customer;
		this.artwork = artwork;
		this.quantity = quantity;
		this.price = price;
		this.payment = payment;
		this.date = date;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Artwork getArtwork() {
		return artwork;
	}

	public void setArtwork(Artwork artwork) {
		this.artwork = artwork;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return quantity * getArtwork().getPrice();
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public PaymentMethod getPayment() {
		return payment;
	}

	public void setPayment(PaymentMethod payment) {
		this.payment = payment;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public int getID() {
		return ID;
	}

} 
