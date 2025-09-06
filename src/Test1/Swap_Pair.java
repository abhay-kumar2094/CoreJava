package Test1;

import java.util.Arrays;

public class Swap_Pair {
	
	public static void swap(String input) {
		int temp;
		char[] ch=input.toCharArray();
		for(int i=0;i<ch.length-1;i+=2) {
				temp=ch[i];
				ch[i]=ch[i+1];
				ch[i+1]=(char)temp;
		}
		System.out.println(input);
		System.out.println(String.valueOf(ch));
	}
	public static void main(String[] args) {
		String input="Abhayanandkumar";
		swap(input);
	}

}
