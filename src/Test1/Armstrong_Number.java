package Test1;

import java.util.Scanner;

public class Armstrong_Number {
	
	public static void Armstrong(int val) {
		int r,sum=0,temp;
		temp=val;
		while(temp>0) {
			r=temp%10;
			sum+=r*r*r;
			temp=temp/10;
		}
		if(sum==val) {
			System.out.println(val+ " is armstrong number");
		}else {
			System.out.println(val+" is not armstrong number");
		}
	}
	public static void main(String[] args) {
	Scanner scn=new Scanner(System.in);
	System.out.println("Enter input");
	int input=scn.nextInt();
	Armstrong(input);
	}

}
