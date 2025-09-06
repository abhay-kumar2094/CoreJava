package Test1;

import java.util.Scanner;

public class Rev {
	public static void rev(String input) {
		String[] val=input.split(" ");
		String rev="";
		for(int i=val.length-1;i>=0;i--) {
			rev=rev.concat(val[i]+" ");
		}
		System.out.println("Original String:-"+input);
		System.out.println("Reverse String:-"+rev);
	}
	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter String:-");
		String input=scn.nextLine();
		rev(input);

	}

}
