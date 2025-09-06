package Conditional_Statement;
import java.util.Scanner;

public class Prime1 {
	
	public static void isPrime(int a,int b) {
		int count=0;
		for(int i=a;i<=b;i++) {
			for(int j=1;j<=i;j++) {
				if(i%j==0) {
					count++;
				}
				if(count==2) {
					System.out.println("prime Number Series:-"+i);
				}
			}
			}
		
	}
	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter First Number:-");
		int num1=scn.nextInt();
		System.out.println("Enter second num:-");
		int num2=scn.nextInt();
		
		isPrime(num1,num2);
	}
}
