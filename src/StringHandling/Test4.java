package StringHandling;
import java.util.Scanner;

public class Test4 {
	
	public static void main(String[] args) {
		String s1="javabyharikrishna";
		Scanner scn=new Scanner(System.in);
		String s=scn.nextLine();
		
		if(s1.contains(s)) {
			System.out.println("hari is available");
		}
		else {
		System.out.println("Hari is not available");
		}

}
}
