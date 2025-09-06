package Test1;
import java.util.Arrays;
import java.util.Scanner;
public class Test {
	
	  static int[] array; 
	  static int size;
	public static void isPrime() {
		
		  int input=0; Scanner scn=new Scanner(System.in);
		  System.out.println("Enter Array Size:-" ); 
		  size=scn.nextInt(); 
		  array=new
		  int[size]; for(int i=0;i<array.length;i++) {
		  System.out.println("Enter Input:-"); 
		  System.out.println("Input:-");
		  input=scn.nextInt(); array[i]=input; }
		  System.out.println("Original Array:- "+Arrays.toString(array));
		 
		//checking prime number
		System.out.println("Prime Number Series:------");	
		
		for(int i=0;i<array.length;i++) {
			int count=0;
			for(int j=1;j<=array[i];j++) {
				if(array[i]%j==0) {
				count++;
			}
			}
			if(count==2) {
				System.out.println(array[i]+" is prime number");
		}
			}
	}
	
	public static void main(String[] args) {
		
		isPrime();
	}

}
