package webValidatorTest;

import javafx.beans.Observable;

public class WebAddressValidator {
	
	protected boolean validateWebAddress(String newValue) {
		boolean valid = false;
		String[] webAddressParts = newValue.split("\\.", -1);
		
		// for IPv4 addresses
		if (webAddressParts.length == 4) {
			valid = true;
			for (String part : webAddressParts) {
				try {
					int value = Integer.parseInt(part);
					if (value < 0 || value > 255) valid = false;
				} catch (NumberFormatException e) {
					valid = false;
				}
			}
		}
		
		// symbolic addresses
		if (!valid) {
			if (webAddressParts.length >= 2) {
				for (String s : webAddressParts) {
					// only String for symbolic addresses
					char[] chars = s.toCharArray();
					for (char c : chars) {
						if (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z') {
							valid = true;
						}
					}
				}
				for (String part : webAddressParts) {
					if (part.length() < 2) {
						valid = false;
					}
				}
			}
		}
		return valid;
	}
	
	protected boolean validatePortNumber(String newValue) {
		boolean valid = true;
		
		try {
			int value = Integer.parseInt(newValue);
			if (value < 1 || value > 65535) valid = false;
		} catch (NumberFormatException e) {
			valid = false;
		}
		return valid;
	}

}
