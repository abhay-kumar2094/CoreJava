package Conditional_Statement;
import java.util.Scanner;

public class Count_Vowel_Consonent {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		
		System.out.println("Enter Characters:-");
		String s1=scn.nextLine();
		String s2=s1.toLowerCase();
		
		int Vcount=0;
		int Ccount=0;
			for(int i=0;i<s2.length();i++) {
				char ch=s2.charAt(i);
				if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
					Vcount++;
				}
				else {
					Ccount++;
				}
			}
			System.out.println("Vowel::-"+Vcount);
			System.out.println("Consonent::-"+Ccount);
		}
		
		
		

	}


