package Array;
import java.util.Scanner;
public class Reverse_Array_String {
	
	public static void reverse() {
		int index=0;
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter String:-");
		String original=scn.nextLine();
		System.out.println("Original String:-"+original);
		char[] ch=original.toCharArray();
		for(int i=ch.length-1;i>0;i--) {
			ch[index++]=ch[i];
			
		}
		System.out.println("Reverse String:-"+String.valueOf(ch));
	}
		public static void main(String[] args) {
			
		reverse();

	}

}
