package Conditional_Statement;
import java.util.Scanner;
public class Test1 {
	
	public static void main(String[] args) {
		float[] marks=new float[8];
		float sum=0;
		float avg;
		int i;
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter Marks::");
		for(i=0;i<8;i++) 
			marks[i]=scn.nextFloat();
			
			for( i=0;i<8;i++)
				sum=sum+marks[i];
			avg=sum/8;
			System.out.println(avg);
			
			if(avg>=94)
				System.out.println("You got A grade");
			else if(avg>=85 && avg<94)
				System.out.println("You got A- grade"); 
			else if(avg>=75 && avg<85)
				System.out.println("You got B grade");
			else if(avg>=60 && avg<75)
				System.out.println("You got C grdae");
			else if(avg>=50 && avg<60)
				System.out.println("You got D grade");
			else 
				System.out.println("You are fail");
		}
		
	}


