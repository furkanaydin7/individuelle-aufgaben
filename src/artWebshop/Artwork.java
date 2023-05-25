package artWebshop;

public class Artwork {
	
	protected static int nextID = 0;
	
	protected final int ID;
	protected String title;
	protected double price;
	protected boolean original;
	
	public Artwork(String title, double price, boolean original) {
		this.ID = nextID++;
		this.title = title;
		this.price = price;
		this.original = original;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public boolean isOriginal() {
		return original;
	}

	public void setOriginal(boolean original) {
		this.original = original;
	}

	public int getID() {
		return ID;
	}

}
