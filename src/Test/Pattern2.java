package Test;

public class Pattern2 {
	
	public static void printPatter(int input) {
		for(int i=0;i<=input;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("   ");
			}
			for(int j=1+i,character1=65;j<=input;j++) {
				System.out.print((char)character1+" ");
				character1++;
			}
			System.out.println();
		}
}	
}

