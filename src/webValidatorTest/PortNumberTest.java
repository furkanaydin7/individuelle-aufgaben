package webValidatorTest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PortNumberTest {
	private WebAddressValidator webAddressValidator = new WebAddressValidator();

	@Test
	void testValidPortNumber() {
		assertEquals(true, webAddressValidator.validatePortNumber("1"));
		assertEquals(true, webAddressValidator.validatePortNumber("65535"));
		assertEquals(true, webAddressValidator.validatePortNumber("1500"));
	}
	
	@Test
	void testInvalidPortNumber() {
		assertEquals(false, webAddressValidator.validatePortNumber("0"));
		assertEquals(false, webAddressValidator.validatePortNumber("-5"));
		assertEquals(false, webAddressValidator.validatePortNumber("65536"));
		assertEquals(false, webAddressValidator.validatePortNumber("100."));
		assertEquals(false, webAddressValidator.validatePortNumber("ag"));
		assertEquals(false, webAddressValidator.validatePortNumber("ag.ch"));
		assertEquals(false, webAddressValidator.validatePortNumber("100000"));
	}

}
