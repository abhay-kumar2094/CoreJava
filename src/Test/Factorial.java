package Test;
import java.util.Scanner;

public class Factorial {
		
	public static void factorial(int input) {
		int fact=1;
		for(int i=1;i<=input;i++) {
			fact=fact*i;
		}
		System.out.println("Factorial Of "+input+" is "+fact);
	}
	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter val:-");
		int val=scn.nextInt();
		factorial(val);

	}

}
