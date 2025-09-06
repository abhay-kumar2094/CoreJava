package Conditional_Statement;
import java.util.Scanner;

public class Name {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		
		while(true) {
			System.out.println("Enter Sub-string:-");
			String s1=scn.nextLine();
			String name=s1.toLowerCase();
			if(name.contains("hari")) {
				System.out.println("hari is available");
				break;
			}
			else {
				System.out.println("hari is not available");
				continue;
			}
		}

	}

}
