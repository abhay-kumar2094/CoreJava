package Test1;

import java.util.Scanner;

public class Reverse_String {
	
	public static void rev(String val) {
		String rev=" ".trim();
		for(int i=val.length()-1;i>=0;i--) {
			rev+=val.charAt(i);
		}
		System.out.println("Original String:- "+val);
		System.out.println("Reverse String:- "+rev);
	}
	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter String:-");
		String input=scn.nextLine();
		rev(input);
		
	}

}
