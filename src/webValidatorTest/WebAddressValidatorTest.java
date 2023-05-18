package webValidatorTest;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class WebAddressValidatorTest {
	private WebAddressValidator webAddressValidator = new WebAddressValidator();

	@Test
	void testValidWebAdressNumeric() {
		assertEquals(true, webAddressValidator.validateWebAddress("127.0.0.1"));
		assertEquals(true, webAddressValidator.validateWebAddress("0.0.0.0"));
		assertEquals(true, webAddressValidator.validateWebAddress("1.12.123.234"));
		assertEquals(true, webAddressValidator.validateWebAddress("255.255.255.255"));
	}
	
	@Test
	void testValidWebAdressSymbolic() {
		assertEquals(true, webAddressValidator.validateWebAddress("ag.ch"));
		assertEquals(true, webAddressValidator.validateWebAddress("google.com"));
		assertEquals(true, webAddressValidator.validateWebAddress("chat.openai.com"));
		assertEquals(true, webAddressValidator.validateWebAddress("AG.ag.ag.ch"));
	}
	
	@Test
	void testInvalidWebAdressNumeric() {
		assertEquals(false, webAddressValidator.validateWebAddress("0.0"));
		assertEquals(false, webAddressValidator.validateWebAddress("125.126.127"));
		assertEquals(false, webAddressValidator.validateWebAddress("-10.20.30.40"));
		assertEquals(false, webAddressValidator.validateWebAddress("256.0.0.0"));
		assertEquals(false, webAddressValidator.validateWebAddress("1.1.1.1.1"));
	}
	
	@Test
	void testInvalidWebAdressSymbolic() {
		assertEquals(false, webAddressValidator.validateWebAddress("a.ch"));
		assertEquals(false, webAddressValidator.validateWebAddress("255.255"));
		assertEquals(false, webAddressValidator.validateWebAddress("ag.c"));
		assertEquals(false, webAddressValidator.validateWebAddress("ch."));
		assertEquals(false, webAddressValidator.validateWebAddress(".ag.ch"));
	}

}
