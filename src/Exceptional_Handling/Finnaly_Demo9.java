package Exceptional_Handling;

public class Finnaly_Demo9 {
	
	public static void main(String[] args) {
		
		System.out.println(m1());
		}
		static int m1() {

		try {
			System.out.println("In try");
			return 10;
			//After return statement control 
			}
			finally {
			System.out.println("In finally");
			return 20;
			}
			//System.out.println("After try/finally");
			//return 20;
			}
}
