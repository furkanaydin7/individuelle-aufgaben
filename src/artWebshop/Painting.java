package artWebshop;

public class Painting extends Artwork {
	
	protected static PaintType type;

	public Painting(String title, double price, boolean original, PaintType type) {
		super(title, price, original);
		this.type = type;
	}

}
