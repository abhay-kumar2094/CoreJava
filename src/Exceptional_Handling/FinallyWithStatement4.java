package Exceptional_Handling;

public class FinallyWithStatement4 {

	public static void main(String[] args) {
		m1();
		System.out.println("After m1 clling");

		}
		static int m1() {
		
		try {
		System.out.println("In try");
		System.out.println(10/0);
		}
		catch(ArithmeticException ae) {
		System.out.println("In catch");
		}
		finally {
		System.out.println("In finally");
		return 10;
		}
		}
}
