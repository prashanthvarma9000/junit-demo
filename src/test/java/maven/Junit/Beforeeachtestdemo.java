package maven.Junit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("tesing beforeeachtestdemo class")
public class Beforeeachtestdemo {

	private Calculator calculator;

	@BeforeEach
	void setup() {
		calculator = new Calculator();
		System.out.println("setup method calling");
	}

	@DisplayName("tesing add method")
	@Test
	public void addtest() {
		int actualresult = calculator.add(5, 5);
		assertEquals(10, actualresult);
		System.out.println("add method calling");

	}

	@DisplayName("tesing substraction method")
	@Test
	public void substracttest() {
		int actualresult = calculator.substract(2, 2);
		assertEquals(0, actualresult);
		System.out.println("substract method calling");

	}

	@DisplayName("tesing multiplication method")
	@Test
	public void multiplicationtest() {
		int actualresult = calculator.multiplication(2, 2);
		assertEquals(4, actualresult);
		System.out.println("multiplication method calling");
	}

	@DisplayName("tesing division method")
	@Test
	public void divisiontest() {
		int actualresult = calculator.divide(2, 2);
		assertEquals(1, actualresult);
		System.out.println("division method calling");

	}

}
