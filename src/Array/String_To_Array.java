package Array;

import java.util.Arrays;
import java.util.Scanner;

public class String_To_Array {
	
	public static void duplicate() {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter String:-");
		String input=scn.nextLine();
		System.out.println("Original String:-"+input);
		char[] ch=input.toCharArray();
		for(int i=0;i<ch.length;i++) {
			for(int j=i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					remove(ch,j);
				}
			}
		}
		System.out.println("After Remove Duplicate Values:-"+String.valueOf(ch));
	}
	public static void remove(char[] ch,int index) {
		for(int i=index;i<ch.length-1;i++) {
			ch[index]=ch[index+1];
			index++;
		}
		ch[index]=' ';
	}
	public static void main(String[] args) {
		
		duplicate();
	}

}
