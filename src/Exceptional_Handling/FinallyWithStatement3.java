package Exceptional_Handling;

public class FinallyWithStatement3 {

	public static void main(String[] args) {
		System.out.println(m1() );

		}
		static int m1() {
		
		try {
		System.out.println("In try");
		System.out.println(10/0);
		return 10;
		}
		catch(ArithmeticException ae) {
		System.out.println("In catch");
		return 20;
		}
		finally {
		System.out.println("In finally");
		}
		//return 30;
		//return statement place in finally block then if place any statement After try/catch/finally block
		//then it will not be executed by JVM
			}
}
