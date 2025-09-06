package StringHandling;
import java.util.Scanner;
public class Test2 {

	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter Strings::");
		String s1=scn.nextLine();
		String s2=s1.toLowerCase();
		
		if(s2.indexOf("hari")!=-1)
		System.out.println("hari is available");
		else
			System.out.println("hari is not availbe");
	}

}
