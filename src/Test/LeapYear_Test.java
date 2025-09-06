package Test;
import java.util.Scanner;
public class LeapYear_Test {

	public static void main(String[] args) {
	Scanner scn=new Scanner(System.in);
	System.out.println("Enter Year:-");
	int input=scn.nextInt();
		LeapYear.leapYear(input);

	}

}
