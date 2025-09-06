package Conditional_Statement;
import java.util.Scanner;
public class While_Loop {
	
	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter value:");
		 int x=scn.nextInt();
		while(true) {
			if(x>0 || x<5) {
			 for(int i=0;i<x;i++) {
				 System.out.println("value of is:"+i);
			 }
			 break;
			 //continue;
		 }
		}	
	}
}
