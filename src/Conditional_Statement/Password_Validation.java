package Conditional_Statement;
import java.util.Scanner;

public class Password_Validation {

	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		boolean uppercase=false;
		boolean specialchar=false;
		boolean digit			=false;
		
		while(true) {
			System.out.println("Enter Password:-");
			String pwd=scn.nextLine();
			int len=pwd.length();
			
			if(len<8 || len>16) {
				System.out.println("Password Should Be Between 8 to 16 characters!!!");
				continue;
			}
			else {
				for(int i=0;i<len;i++) {
					char ch=pwd.charAt(i);
					if(Character.isLetter(ch)) {
						if(Character.isUpperCase(ch)) {
							uppercase=true;
							if(pwd.contains("@") || pwd.contains("#") || pwd.contains("$") || pwd.contains("!")) {
								specialchar=true;
								if(pwd.contains("0") || pwd.contains("1") || pwd.contains("2") || pwd.contains("3") || pwd.contains("4")
										|| pwd.contains("5") || pwd.contains("6") || pwd.contains("7") || pwd.contains("8") || pwd.contains("9")) {
									digit=true;
								}
							}
							}//if
					}//outer if
					else {
					
					}
				}//for
				if(uppercase && specialchar && digit) {
					System.out.println("Registration sucessfully...");
					break;
				}
				else {
					System.out.println("Password Should contains:-");
					System.out.println("1.Atleast one uppercase");
					System.out.println("2.Atleast one numeric digit");
					System.out.println("3.Atleast contains one special char");
				}
			}//else
		}//while
	}//main

}//class
