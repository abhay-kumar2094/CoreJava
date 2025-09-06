package StringHandling;
import java.util.Scanner;
public class Test1 {

	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter First Name::");
		String s1=scn.nextLine();
		System.out.println("Enter Last Name::");
		String s2=scn.nextLine();
		System.out.println("Hi "+s1+" "+s2);
	}

}
