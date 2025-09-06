package Exceptional_Handling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Division {
	
	public static void main(String[] args) throws ArithmeticException {
		
		Scanner scn=new Scanner(System.in);

		try{

		System.out.println("Enter First Num:");
		int a=scn.nextInt();
		if(a==0) {
				System.out.println("Pleace DONOT pass first value as ZERO");
			}
		
		System.out.println("Enter Second Num:");
		int b=scn.nextInt();

		int c=a/b;
		
		System.out.println(c);
		}catch(ArrayIndexOutOfBoundsException AIOB) {
			System.out.println("Pleace pass atleast two integer value");
		}catch(InputMismatchException NFE) {
			System.out.println("Pleace pass only integer value");
		}catch(ArithmeticException AE) {
			
			System.out.println("Pleace DONOT pass second value as ZERO");
		}
		}
}
