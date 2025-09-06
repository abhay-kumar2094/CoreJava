package Conditional_Statement;
import java.util.Scanner;

public class Login_Page {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		
		while(true) {
			System.out.println("Enter Password:-");
			String pwd=scn.nextLine();
			if(pwd.isEmpty()) {
				System.out.println("Password Is Mandatory!!!");
				continue;
			}
			else {
				long pass=pwd.length();
				if(pass<8 || pass>16) {
					System.out.println("Password length should be between 8 to 16 !!!");
					continue;
				}
				else {
					System.out.println("Login Sucessfully.....");
					break;
				}
			}//else
		}//while

	}

}
