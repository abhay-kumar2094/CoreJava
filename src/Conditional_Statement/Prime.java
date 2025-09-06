package Conditional_Statement;
import java.util.Scanner;

public class Prime {
	
	public static void isPrime(int a) {
		if(a==0 || a==1) {
			System.out.println("It is not prime number:-"+a);
		}
		else if(a%2==0) {
			System.out.println("It is not prime:-"+a);
		}
		else {
			int count=0;
			for(int i=1;i<=a;i++) {
				if(a%i==0) {
					count++;
				}
			}
			if(count==2) {
			System.out.println("It is prime number:-"+a);
		}
			else {
				System.out.println("It is not prime number:-"+a);
			}
		}
	}
	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter Num:-");
		int num=scn.nextInt();
		isPrime(num);

	}

}
