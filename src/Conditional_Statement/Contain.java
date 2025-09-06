package Conditional_Statement;
import java.util.Scanner;

public class Contain {
	
	static void available(String s2,String s3) {
		if(s2.contains(s3)) {
			System.out.println("Hari is available");
		}
		else {
			System.out.println("Hari is not available");
		}
	}
	public static void main(String[] args) {
		//String s1="javaharikrishna";
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter String first::-");
		System.out.println("Enter String second::-");
		String s=scn.nextLine();
		String s1=scn.nextLine();
		available(s,s1);
		/*if(s1.contains(s)) {
			System.out.println("hari is available");
		}
		else {
			System.out.println("hari is not available");
		}*/

	}

}
