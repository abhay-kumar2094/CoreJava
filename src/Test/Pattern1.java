package Test;

public class Pattern1 {
	
	public static void printPattern(int input) {
		
		for(int i=0;i<=input;i++) {
			for(int j=0;j<=input-i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
