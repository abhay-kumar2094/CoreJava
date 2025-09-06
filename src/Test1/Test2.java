package Test1;
import java.util.Scanner;

public class Test2 {
	
	public static void duplicate() {
		String reverse=" ";
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter String:-");
		String original=scn.nextLine();
		String[] arr=original.split(" ");
		System.out.println("Original String:- "+original);
		for(int i=arr.length-1;i>=0;i--) {
			reverse+=arr[i].concat(" ");
		}
		System.out.println(reverse);
	}
	public static void main(String[] args) {
		
		duplicate();
	}

}
