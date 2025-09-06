package Test;

import java.util.Scanner;

public class Palidrome {
	
	public static void palidrome(int value) {
		System.out.println("Original Number:-"+value);
		int rem=0;
		int rev=0;			//1
		while(value>0) {
			rem=value%10;	//1	3	1
			rev=(rev*10)+rem;	//1	10+3=13*10=130+1=131
			value=value/10;	//131	13		1	
		}
			System.out.println("Value is palidrome:-"+rev);
		
	}
	/*public static void palidrome(String s) {
		String rev=" ";
		for(int i=s.length()-1;i>=0;i--) {
			rev+=s.valueOf(s.charAt(i));
			rev=rev.trim();
		}
		if(rev.equals(s)) {
			System.out.println(rev+" is palimdrome");
		}else {
			System.out.println(s+" is not palidrome");
		}
		//System.out.println(rev);
	}*/
	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		//System.out.println("Enter input:-");
		int num=scn.nextInt();
		palidrome(num);
		//System.out.println("Enter String:-");
		//String s=scn.next();
		//palidrome(s);
	}

}
