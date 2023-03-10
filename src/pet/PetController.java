package pet;

import javafx.beans.Observable;
import javafx.event.ActionEvent;
import pet.Pet;
import pet.Pet.Gender;
import pet.Pet.Species;

public class PetController {
	private PetView view;
	private PetModel model;
	int currentPet = -1;

	public PetController(PetModel model, PetView view) {
		this.model = model;
		this.view = view;
		
		view.btnSave.setOnAction(this::save);
		view.btnDelete.setOnAction(this::delete);
		view.btnLeft.setOnAction(this::btnLeft);
		view.btnRight.setOnAction(this::btnRight);
		
		view.btnDelete.disableProperty().bind(view.lblDataID.textProperty().isEmpty());
		view.btnSave.disableProperty().bind(view.txtName.textProperty().isEmpty());
		
		view.txtName.textProperty().addListener(this::validateName);
	}
	
	private void validateName(Observable observable, String oldValue, String newValue) {
		boolean valid = false;
		
		if (newValue.length() >= 3) {
			valid = true;
		}
		
        view.txtName.getStyleClass().remove("valid");
        view.txtName.getStyleClass().remove("invalid");
        if (valid) {
            view.txtName.getStyleClass().add("valid");
        }
        else {
            view.txtName.getStyleClass().add("invalid");
        }
	}
	
	private void save(ActionEvent e) {
		Species species = view.cmbSpecies.getValue();
		Gender gender = view.cmbGender.getValue();
		String name = view.txtName.getText();
		if (species != null && gender != null && name != null && name.length() > 0) {
			model.savePet(species, gender, name);
			updateView(model.getPet(model.getSize() - 1));
		}
	}
	
	private void delete(ActionEvent e) {
		model.deletePet(currentPet);
		updateView(model.getPet(model.getSize() - 1));
	}
	
	private void updateView(Pet pet) {
		if (pet != null) {
			view.lblDataID.setText(Integer.toString(pet.getID()));
			view.lblDataName.setText(pet.getName());
			view.lblDataSpecies.setText(pet.getSpecies().toString());
			view.lblDataGender.setText(pet.getGender().toString());
		} else {
			view.lblDataID.setText("");
			view.lblDataName.setText("");
			view.lblDataSpecies.setText("");
			view.lblDataGender.setText("");
		}
	}
	
	public void btnLeft(ActionEvent e) {
		if (currentPet > 0) {
			currentPet--;
			Pet pet = model.getPet(currentPet);
			updateView(pet);
		}
	}
	
	public void btnRight(ActionEvent e) {
		if (currentPet < model.getSize() - 1) {
			currentPet++;
			Pet pet = model.getPet(currentPet);
			updateView(pet);
		}
	}
}
