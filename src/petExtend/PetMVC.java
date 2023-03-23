package petExtend;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;

import javafx.application.Application;
import javafx.stage.Stage;
import petExtend.Pet.Gender;
import petExtend.Pet;
import petExtend.Pet.Species;

/**
 * Version 0 is just the basic program structure,
 * with placeholders in the view
 */
public class PetMVC extends Application {
	private static final String PETS_FILE = "pets.txt";
	private static final String SEPARATOR = ";";
	protected ArrayList<Pet> pets = new ArrayList<Pet>();
	private PetView view;
	private PetModel model;
	private PetController controller;
	
	public static void main(String[] args) {
		launch();
	}
	
	public void init() {
		
	}
	
	public void stop() {
		File petsFile = new File(PETS_FILE);
		try (Writer out = new FileWriter(petsFile)) {
			for (Pet pet : model.pets) {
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

	@Override
	public void start(Stage stage) throws Exception {
		model = new PetModel();
		view = new PetView(stage, model);
		controller = new PetController(model, view);
		view.start();
	}
}
