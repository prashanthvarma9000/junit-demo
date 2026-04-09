package maven.Junit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
@DisplayName("tesing calculator class")
public class CalculatorTest {
	@DisplayName("tesing add method")
	@Test
	public void addtest( ) {
		Calculator calculator  = new Calculator();
		int actualresult = calculator.add(5, 5);
		assertEquals(10, actualresult);
	}
	@DisplayName("tesing substraction method")
	@Test
	public void substracttest() {
		Calculator calculator  = new Calculator();
		int actualresult = calculator.substract(2, 2);
		assertEquals(0, actualresult);
		
	}
	@DisplayName("tesing multiplication method")
	@Test
	public void multiplicationtest() {
		Calculator calculator  = new Calculator();
		int actualresult = calculator.multiplication(2, 2);
		assertEquals(4, actualresult);
		}
	@DisplayName("tesing division method")
	@Test
	public void divisiontest() {
		Calculator calculator  = new Calculator();
		int actualresult = calculator.divide(2, 2);
		assertEquals(1, actualresult);
		
	}
}
