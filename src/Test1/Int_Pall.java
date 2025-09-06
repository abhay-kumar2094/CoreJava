package Test1;

import java.util.Scanner;

public class Int_Pall {
	
	public static void pal(int val) {
		int r,sum=0,temp;
		temp=val;
		while(val>0) {
			r=val%10;
			sum=(sum*10)+r;
			val=val/10;
		}
		if(temp==sum) {
			System.out.println(temp+ " is pallamdrom");
		}
		else {
			System.out.println(temp+" is not pallamdrom");
		}
	}
	public static void main(String[] args) {
	Scanner scn=new Scanner(System.in);
		System.out.println("Enter Integer:-");
		int input=scn.nextInt();
		pal(input);
	}

}
