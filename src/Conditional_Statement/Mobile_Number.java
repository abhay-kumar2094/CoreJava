package Conditional_Statement;
import java.util.Scanner;

public class Mobile_Number {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		
		while(true) {
			System.out.println("Enter Mobile Number:-");
			String mobile=scn.nextLine();
			
			if(mobile.isEmpty()) {
				System.out.println("Mobile Number is Manadatory!!!");
				continue;
			}
			else {
				try {
				long number=Long.parseLong(mobile);
				if(mobile.length()!=10 ) {
					System.out.println("Mobile Number Should be 10 digits");
					continue;
				}
				else {
					System.out.println("OTP send sucessfully.....");
					break;
				}
			}//try
				catch(NumberFormatException e) {
					System.out.println("Enter Only Digits!!!!");
				}
		}

	}//while

}//main
}//class
