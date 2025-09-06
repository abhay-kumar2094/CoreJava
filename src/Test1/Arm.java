package Test1;

import java.util.Scanner;

public class Arm {
	public static void arm(int val) {
		int temp,sum=0,power=0,reminder,original;
		original=val;
		temp=val;
		while(val!=0) {
			val=val/10;
			power++;
		}
		System.out.println(power);
		while(temp!=0) {
			reminder=temp%10;
			sum+=Math.pow(reminder, power);
			temp=temp/10;
		}
		System.out.println(sum);
		if(sum==original) {
			System.out.println(original+" is arm");
		}else {
			System.out.println(original+" is not arm");
		}
	}
	public static void main(String[] args) {
	Scanner scn=new Scanner(System.in);
	System.out.println("Pass Input:-");
	int input=scn.nextInt();
	arm(input);

	}

}
