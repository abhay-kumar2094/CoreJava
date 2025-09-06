package Array;
import java.util.Scanner;
public class Array3 {
	
	public static void add(int...a) {
		if(a.length==0) {
			System.out.println("No any input value passed");
	}
		else {
		int sum=0;
		for(int i=0;i<a.length;i++) {
			sum=sum+a[i];
		}
		System.out.println("Sum::"+sum);
	}
	}
	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		System.out.println("How Many Inputs Values You Want::");
		int inputValue=scn.nextInt();
		
		int[]noOfValues=new int[inputValue];
		for(int i=0;i<noOfValues.length;i++) {
			System.out.println("Enter Num"+(i+1)+":");
			noOfValues[i]=scn.nextInt();
		}
		add(noOfValues);
	}

}
