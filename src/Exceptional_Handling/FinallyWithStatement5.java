package Exceptional_Handling;

public class FinallyWithStatement5 {
	
	public static void main(String[] args) {
		m1();
		System.out.println("After m1 clling");

		}
		static int m1() {
		
		try {
		System.out.println("In try");
		System.out.println(10/0);
		}
		catch(NullPointerException ae) {
		System.out.println("In catch");
		}
		finally {
		System.out.println("In finally");
		int[] ia=new int[-5];
		//return 10;
		}
		return 30;
		}
}
