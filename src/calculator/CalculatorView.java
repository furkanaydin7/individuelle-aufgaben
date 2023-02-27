package calculator;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.stage.Stage;

public class CalculatorView {
	private final CalculatorModel model;
	private Stage stage;
	
	protected TextField txtCalc;
	protected Button btn0;
	protected Button btn1;
	protected Button btn2;
	protected Button btn3;
	protected Button btn4;
	protected Button btn5;
	protected Button btn6;
	protected Button btn7;
	protected Button btn8;
	protected Button btn9;
	
	protected Button btnEquals;
	protected Button btnClear;
	protected Button btnPlus;
	protected Button btnMinus;
	
	protected CalculatorView(Stage stage, CalculatorModel model) {
		this.stage = stage;
		this.model = model;
		stage.setTitle("Calculator");
		
		BorderPane root = new BorderPane();
		
		txtCalc = new TextField();
		
		btn0 = new Button("0");
		btn1 = new Button("1");
		btn2 = new Button("2");
		btn3 = new Button("3");
		btn4 = new Button("4");
		btn5 = new Button("5");
		btn6 = new Button("6");
		btn7 = new Button("7");
		btn8 = new Button("8");
		btn9 = new Button("9");
		
		btnEquals = new Button("=");
		btnClear = new Button("C");
		btnPlus = new Button("+");
		btnMinus = new Button("-");
		
		root.setTop(txtCalc);
		
		GridPane pane = new GridPane();
		
		pane.add(btn7, 0, 1);
		pane.add(btn8, 1, 1);
		pane.add(btn9, 2, 1);
		pane.add(btnPlus, 3, 1);
		
		pane.add(btn4, 0, 2);
		pane.add(btn5, 1, 2);
		pane.add(btn6, 2, 2);
		pane.add(btnClear, 3, 2);
		
		pane.add(btn1, 0, 3);
		pane.add(btn2, 1, 3);
		pane.add(btn3, 2, 3);
		pane.add(btnEquals, 3, 3);
		
		pane.add(btn0, 0, 4);
		
		root.setCenter(pane);
		
		Scene scene = new Scene(root);
		stage.setScene(scene);
		stage.setTitle("Calculator");
		
	}
	
	public void start() {
		stage.show();
	}

}
