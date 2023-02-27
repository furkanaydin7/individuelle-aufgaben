package calculator;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;

public class CalculatorController {
	private final CalculatorModel model;
	private final CalculatorView view;
	
	protected CalculatorController(CalculatorModel model, CalculatorView view) {
		this.model = model;
		this.view = view;
		
		view.btn0.setOnAction(this::handle);
		view.btn1.setOnAction(this::handle);
		view.btn2.setOnAction(this::handle);
		view.btn3.setOnAction(this::handle);
		view.btn4.setOnAction(this::handle);
		view.btn5.setOnAction(this::handle);
		view.btn6.setOnAction(this::handle);
		view.btn7.setOnAction(this::handle);
		view.btn8.setOnAction(this::handle);
		view.btn9.setOnAction(this::handle);
		
		view.btnEquals.setOnAction(this::handle);
		view.btnClear.setOnAction(this::handle);
		view.btnPlus.setOnAction(this::handle);
	}
	
	public void handle(ActionEvent e) {
		Button btn = (Button) e.getSource();
		
		if (btn == view.btnEquals) {
			String result = model.calculate(view.txtCalc.getText());
			view.txtCalc.setText(result);
		}
		else if (btn == view.btnClear) {
			view.txtCalc.setText("");
		}
		else {
			view.txtCalc.setText(view.txtCalc.getText() + btn.getText());
		}
	}

}
