package Exceptional_Handling;

public class FinallyWithStatement6 {
	
	public static void main(String[] args) {
		System.out.println(m1());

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
		return 30;
		}
		//System.out.println("After try/catch/finally");
		}
}
