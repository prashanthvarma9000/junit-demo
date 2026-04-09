package maven.Junit;

public class Calculator {
	
	public int add(int a,int b) {
		return a+b;
	}
	public int substract(int a,int b) {
		return a-b;
	}
	public int multiplication(int a,int b) {
		return a*b;
	}
	public int divide(int a,int b) {
		if(a==0||b==0) {
			throw new ArithmeticException();
		}
		return a/b;
	}
	

}
