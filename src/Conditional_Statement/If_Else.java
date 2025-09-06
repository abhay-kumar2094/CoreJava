package Conditional_Statement;
import java.util.InputMismatchException;
import java.util.Scanner;
public class If_Else {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		try {
			System.out.println("Enter age:-");
			int age=scn.nextInt();
		if(age<18 || age>60) {
			System.out.println("You are not eligble for vote!!! ");
		}else if(age>=18 && age<=60) {
			System.out.println("You are eligble for voting");
		}else {
			System.out.println("Invalid Input!!!");
		}

	}
		catch(InputMismatchException e) {
			System.out.println("Enter Only Integer value");
		}
		
}
}
