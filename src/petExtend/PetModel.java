package petExtend;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;

import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import petExtend.Pet.Gender;
import petExtend.Pet;
import petExtend.Pet.Species;

public class PetModel {
	//protected final SimpleObjectProperty<Pet> petProperty = new SimpleObjectProperty<>();
	//protected ObservableList<Pet> pets = FXCollections.observableArrayList();
	protected ArrayList<Pet> pets = new ArrayList<Pet>();
	private static String PETS_FILE = "pets.txt";
	private static String SEPARATOR = ";";
	
	public void savePet(Pet.Species species, Pet.Gender gender, String name) {
		pets.add(new Pet(species, gender, name));
	}
	
	public void deletePet(int index) {
		pets.remove(index);
	}
	
	public ArrayList<Pet> getPets() {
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
	
	public void loadPets() {
		File petsFile = new File(PETS_FILE);
		try (Reader inReader = new FileReader(petsFile)) {
			BufferedReader fileIn = new BufferedReader(inReader);
			pets = new ArrayList<Pet>();
			
			String data = fileIn.readLine();
			while (data != null) {
				Pet pet = readPet(data);
				pets.add(pet);
				data = fileIn.readLine();
			}
		} catch (IOException e) {
			System.out.println("File does not exist");
		}
	}
	
	private Pet readPet(String line) {
		String[] attributes = line.split(SEPARATOR);
		Species species = Species.valueOf(attributes[1]);
		Gender gender = Gender.valueOf(attributes[2]);
		String name = attributes[3];
		Pet pet = new Pet(species, gender, name);
		return pet;
	}
	
	public void savePets() {
		File petsFile = new File(PETS_FILE);
		try (Writer out = new FileWriter(petsFile)) {
			for (Pet pet : pets) {
				String line = writePet(pet);
				out.write(line);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private String writePet(Pet pet) {
		String line = pet.getID() + SEPARATOR + pet.getSpecies() + SEPARATOR + pet.getGender() + SEPARATOR + pet.getName() + "\n";
		return line;
	}
}
