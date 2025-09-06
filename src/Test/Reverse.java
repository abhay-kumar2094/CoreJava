package Test;

import java.util.Arrays;
import java.util.Scanner;

public class Reverse {
	
	/*public static void reverse(String input) {
		System.out.println("Original Input:-"+input);
		String rev=" ";
		for(int i=input.length()-1;i>=0;i--) {
			rev+=input.charAt(i);
			rev=rev.trim();
		}
			System.out.println("Reverse Input:-"+rev);

	}*/
	public static void reverse(String input) {
		System.out.println("Original Array:-"+input);
		String rev=" ".trim();
		char[] ch=input.toCharArray();
		for(int i=ch.length-1;i>=0;i--) {
			rev+=rev.valueOf(ch[i]);
		}
		System.out.println("Reverse Array:-"+rev);
	}
	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter Input:-");
		String s=scn.nextLine();
		reverse(s);

	}

}
