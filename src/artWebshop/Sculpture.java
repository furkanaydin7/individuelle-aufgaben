package artWebshop;

public class Sculpture extends Artwork {
	
	protected static Material material;

	public Sculpture(String title, double price, boolean original, Material material) {
		super(title, price, original);
		this.material = material;
	}
	
	public boolean original(Artwork a) {
		if (material == Material.Wood || material == Material.Clay) {
			original = true;
		}
		else {
			original = false;
		}
		
		return original;
	}

}
