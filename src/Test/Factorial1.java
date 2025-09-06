package Test;

public class Factorial1 {
	
	public static void factorial(int a) {
		
		int fact=1;
		for(int i=1;i<=a;i++) {
			fact=fact*i;
		}
		System.out.println("Factorial of input="+a+" is "+fact);
	}
}
