package pet;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import pet.Pet;

public class PetModel {
	//protected final SimpleObjectProperty<Pet> petProperty = new SimpleObjectProperty<>();
	protected final ObservableList<Pet> pets = FXCollections.observableArrayList();
	
	public void savePet(Pet.Species species, Pet.Gender gender, String name) {
		pets.add(new Pet(species, gender, name));
	}
	
	public void deletePet(int index) {
		pets.remove(index);
	}
	
	public ObservableList<Pet> getPets() {
		return pets;
	}
	
	public Pet getPet(int index) {
		return pets.get(index);
	}
	
	/*public SimpleObjectProperty<Pet> petProperty() {
		return petProperty;
	}*/
	
	public int getSize() {
		return pets.size();
	}
}
