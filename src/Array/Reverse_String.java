package Array;
import java.util.Scanner;
public class Reverse_String {
	
	public static void reverse(String name) {
		String reverse=" ";
		for(int i=name.length()-1;i>=0;i--) {
		reverse=reverse+name.charAt(i);
		}
		System.out.println(reverse);
	}
	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter String::");
		String original=scn.nextLine();
		reverse(original);
		

	}

}
