package Test;

import java.util.Scanner;

public class Prime_Number {
	
	/*
	 * public static void isPrime(int input) { int count=0; for(int
	 * i=1;i<=input;i++) { if(input%i==0) { count++; } } if(count==2) {
	 * System.out.println(input+" is prime number"); }else {
	 * System.out.println(input+" is not prime number"); } }
	 */
	
	  public static void isPrime(int num1,int num2) { 
		  int count; 
		  for(int i=num1;i<=num2;i++) { 
			  count=0; 
			  for(int j=1;j<=i;j++) { 
				  if(i%j==0) {
					  count++;
	  }
				  }
			  if(count==2) {
		  System.out.print(i+" "); 
		  }
			  }
		  }
	 
	public static void main(String[] args) {
		
		  Scanner scn=new Scanner(System.in); System.out.println("Enter val1:-"); int
		  input1=scn.nextInt(); System.out.println("Enter Val2:-"); int
		  input2=scn.nextInt(); isPrime(input1,input2);
		 
			/*
			 * Scanner scn=new Scanner(System.in); System.out.println("Enter Input:-"); int
			 * input=scn.nextInt(); isPrime(input);
			 */
		
	}

}
