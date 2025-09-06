package Exceptional_Handling;
import java.util.InputMismatchException;
import java.util.Scanner;
public class A2 {
	
	public static void main(String[] args) {

		Scanner scn=new Scanner(System.in);
		
		try	{
	
		System.out.println("Enter first num:");
		int x=scn.nextInt();

		System.out.println("Enter second num:");
		int y=scn.nextInt();

		int c=x+y;
		System.out.println(c);
		}
		catch(ArithmeticException AE) {
			System.out.println("Enter first number only integer ");
		}
		catch(NumberFormatException NFE) {
			System.out.println("Please enter only integer number");
		}catch(ArrayIndexOutOfBoundsException AIOOBE) {
			System.out.println("Result:"+(4+5));
		}
		catch(InputMismatchException ime) {
			System.out.println("Enter Only Integer Value");
		}
	}
}
