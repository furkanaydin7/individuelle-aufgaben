package artWebshop;

import java.util.ArrayList;

public class Customer {
	
	protected static int nextID = 0;
	
	protected final int ID;
	protected String firstName;
	protected String lastName;
	protected String email;
	protected ArrayList<Address> addresses;
	
	public Customer(String firstName, String lastName, String email) {
		this.ID = nextID++;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		addresses = new ArrayList<>();
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public ArrayList<Address> getAddresses() {
		return addresses;
	}

	public void setAddresses(ArrayList<Address> addresses) {
		this.addresses = addresses;
	}

	public int getID() {
		return ID;
	}

}
