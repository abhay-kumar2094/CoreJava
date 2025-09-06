package Exceptional_Handling;

public class Finally_Demo1 {
	
	public static void main(String[] args) {

		try {
		System.out.println("In try");
		//return;
		}
		catch(ArithmeticException ae) {
		System.out.println("In catch");
		}
		finally {
		System.out.println("In finally");
		}
		System.out.println("After try/catch/finally");
		}
}
