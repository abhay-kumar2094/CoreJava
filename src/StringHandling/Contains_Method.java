package StringHandling;
import java.util.Scanner;
import java.util.Arrays;
public class Contains_Method {

	public static void main(String[] args) {
		
		//public boolean contains(String substring);
		Scanner scn=new Scanner(System.in);
		
		while(true) {
			System.out.println("Enter String::");
			String s1=scn.nextLine();
			String s2=s1.toLowerCase();
			boolean available=s2.contains("hari");
			if(available) {
				int start=s2.indexOf("hari");
				int end=start+4;
				String hari=s2.substring(start, end);
				System.out.println("hari is available");
			}
			else {
				System.out.println("hari is not available");
			}
			String s3="javaharikrishna";
			System.out.println(s3.length());
			System.out.println(s3.toString());
			
			char[] ch=s3.toCharArray();
			System.out.println(Arrays.toString(ch));
			System.out.println(s3.contains("hari"));
		}
		

	}

}
