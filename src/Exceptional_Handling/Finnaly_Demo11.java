package Exceptional_Handling;

public class Finnaly_Demo11 {
	
	public static void main(String[] args) {

		for(int i=0;i<=10;i++) {
		System.out.println("\nIn loop:" +i);

		try{ 
		System.out.println("In try");

			if(i==5) {
			//insert statement
			}
			}
			finally {
			System.out.println("In finally");
			}
			System.out.println("After ty/finally");
			}
			System.out.println("\nAfter loop");
			}
}
