package maven.Junit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FactorialTest {

	@Test
	public void factorialtest() {
		Factorial factorial = new Factorial();
		int actualresult = factorial.factorial(5);
		assertEquals(120, actualresult);
	}

}
