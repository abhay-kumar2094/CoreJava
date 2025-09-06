package Conditional_Statement;
import java.util.Scanner;
public class Prime_Number {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		int num , i , count=0;
		System.out.println("Enter num::");
		num=scn.nextInt();
		for(i=2;i<num;i++) {
			if(num%2 ==0) {
				count++;
				break;
			}
			
	}
		if(count==0)
			System.out.println("The given " +num+ " is prime number");
		else
			System.out.println("The given "+num+" is not prime number");
}
}
