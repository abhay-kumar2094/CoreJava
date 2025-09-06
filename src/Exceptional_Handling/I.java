package Exceptional_Handling;

public class I {	
	void m1() throws ArithmeticException{
		throw new ArithmeticException();
	}
	void m2() throws InterruptedException {
		throw new ArithmeticException();
	}
	void m3() {
		throw new ArithmeticException();
		//System.out.println("Hi");   unreachable after throw statement
	}
	void m4() {
		if(true) {
			throw new ArithmeticException();
		}
		System.out.println("Hi");
	}
}
