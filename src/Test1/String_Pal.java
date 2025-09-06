package Test1;

import java.util.Scanner;

public class String_Pal {
	
	public static void pal(String original) {
		String rev=" ".trim();
		for(int i=original.length()-1;i>=0;i--) {
			rev+=original.charAt(i);
		}
		if(original.equals(rev)) {
			System.out.println(rev+" is pallamdrom");
		}else {
			System.out.println(rev+" is not pallamdrom");
		}
	}
	public static void main(String[] args) {
	Scanner scn=new Scanner(System.in);
	System.out.println("Enter String:-");
	String input=scn.nextLine();
	pal(input);

	}

}
