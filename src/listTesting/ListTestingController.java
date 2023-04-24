package listTesting;

import java.text.DecimalFormat;

import javafx.event.ActionEvent;
import listTesting.ListTestingModel.COLLECTION_TYPES;
import listTesting.ListTestingModel.OPERATION_CHOICES;

public class ListTestingController {
	private ListTestingModel model;
	private ListTestingView view;

	private final DecimalFormat timeFormatter = new DecimalFormat("0.000");
	
	public ListTestingController(ListTestingModel model, ListTestingView view) {
		this.model = model;
		this.view = view;
		
		view.btnGo.setOnAction(this::setUpTest);
	}
	
	private void setUpTest(ActionEvent e) {
		// Get selections from View
		Integer amountOfData = view.cmbNumElements.getValue();
		COLLECTION_TYPES collectionType = view.cmbCollectionType.getValue();
		OPERATION_CHOICES operationChoice = view.cmbOperation.getValue();

		float runTime = model.runTest(amountOfData, collectionType, operationChoice);
		
		view.lblResult.setText("Time: " + timeFormatter.format(runTime) + " seconds");
		
		// Trigger garbage collection
		System.gc();
	}

}
