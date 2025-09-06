package Exceptional_Handling;

public class InnerTry_Demo1 {
	
	public static void main(String[] args) {
		
		//System.out.println(10/0);
		try {
			System.out.println("In outer try");
				//System.out.println(10/0);
				try {
					System.out.println("In inner try");
					System.out.println(10/0);
					}
					catch(ArithmeticException ae) {
						System.out.println("In inner catch");
						//System.out.println(10/0);
						}
						/*catch(NumberFormatException nfe) {
							System.out.println("In inner catch");
						}*/
					System.out.println("After inner try/catch");
					}
					/*catch(ArithmeticException nas) {
						System.out.println("In outer catch");
						}*/
						catch(NumberFormatException e) {
							System.out.println("In outer catch");
						}
						System.out.println("After outer try/catch");
						}
}
