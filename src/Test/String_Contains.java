package Test;
import java.util.Scanner;

public class String_Contains {
	
	public static void contain() {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter Char Sequence:-");
		String comp=scn.next();
		String s1="PHP Exercises and Python Exercises";
		System.out.println(s1.contains(comp));
	
}
}
