package calculator;

public class CalculatorModel {
	protected String calculate(String in) {
		String result;
		
		String[] values = in.split("\\+");
		
		int sum = 0;
		for (String value : values) {
			int num = Integer.parseInt(value);
			sum += num;
		}
		result = Integer.toString(sum);
		
		return result;
	}

}
