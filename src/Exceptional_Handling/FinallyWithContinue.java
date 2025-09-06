package Exceptional_Handling;

public class FinallyWithContinue {
	
	public static void main(String[] args) {

		for(int i=1;i<=10;i++) {
			System.out.println("\n In Loop:" +i);
			try {
			System.out.println("In Try");
			
			if(i==5) {
			//insert statement
				continue;
			}
			}
			finally {
			System.out.println("In Finnaly");
			}
			System.out.println("After try/finnaly");
			}
			System.out.println("\nAfter for loop");
			}
}
