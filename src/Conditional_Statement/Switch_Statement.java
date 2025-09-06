package Conditional_Statement;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Switch_Statement {
	
	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		String month=" ";
			try {
				System.out.println("Month:: ");
				int num=scn.nextInt();
			
			switch(num) {
			case 1:
			{
				month="January";
				break;
			}
			case 2:
			{
				month="February";
				break;
			}
			case 3:
			{
				month="March";
				break;
			}
			case 4:
			{
				month="Aprail";
				break;
			}
			case 5:
			{
				month="May";
				break;
			}
			case 6:
			{
				month="June";
				break;
			}
			case 7:
			{
				month="July";
				break;
			}
			case 8:
			{
				month="August";
				break;
			}
			case 9:
			{
				month="Septamber";
				break;
			}
			case 10:
			{
				month="October";
				break;
			}
			case 11:
			{
				month="November";
				break;
			}
			case 12:
			{
				month="December";
				break;
			}
			default:
				System.out.println("Invalid Number!!!");
				break;
			}//switch
			System.out.println("Month::- "+month);
		}//try
			catch(ArithmeticException e) {
				System.out.println("Enter Valid Number");
			}
			catch(InputMismatchException f) {
				System.out.println("Enter Only Number:: ");
			}
}//main
}//class
