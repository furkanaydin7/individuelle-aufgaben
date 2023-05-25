package artWebshop;

public class Address {
	
	protected static int nextID = 0;
	
	protected final int ID;
	protected AddressType addressType;
	protected String streetAddress;
	protected String country;
	protected int postCode;
	
	public Address() {
		this.ID = nextID++;
	}

	public AddressType getAddressType() {
		return addressType;
	}

	public void setAddressType(AddressType addressType) {
		this.addressType = addressType;
	}

	public String getStreetAddress() {
		return streetAddress;
	}

	public void setStreetAddress(String streetAddress) {
		this.streetAddress = streetAddress;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public int getPostCode() {
		return postCode;
	}

	public void setPostCode(int postCode) {
		this.postCode = postCode;
	}

}
