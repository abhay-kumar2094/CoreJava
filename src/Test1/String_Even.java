package Test1;

import java.util.Arrays;
import java.util.Scanner;

public class String_Even {
	
	public static void even_length(String input) {
		String[] str=input.split(" ");
		int length=str.length;
		for(int i=0;i<length;i++) {
			if(str[i].length()%2==0) {
				System.out.println(str[i]);
			}
		}
		
	}
	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter Input:-");
		String input=scn.nextLine();
		even_length(input);

	}

}
