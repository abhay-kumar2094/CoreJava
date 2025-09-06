package StringHandling;
import java.util.Scanner;
public class Test3 {
	
	public static String reverseword(String s) {
		String[] word=s.split(" ");
		String result=" ";
		for(int i=word.length-1;i>=0;i--) {
			result=result+word[i]+" ";
		}
		System.out.println(result);
		return result.trim();
	}
	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter Strings::");
		String original=scn.nextLine();
		reverseword(original);
		//System.out.println(original);
		
	}

}
