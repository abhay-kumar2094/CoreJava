package Array;
import java.util.Arrays;
//import java.util.Scanner;
public class Even_Array {
	
	public static void evenArray() {
		int[] a= {2,4,5,7,8,3};
		int[] b=new int[5];
		int sum=0;
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				b[i]=a[i];
				sum=sum+b[i];
			}
			
			}
		System.out.println("Original Array:-"+Arrays.toString(a));
		System.out.println();
		System.out.println("Even Number Array:-"+Arrays.toString(b));
		System.out.println("Sum Of Even Number Is:-"+sum);
	}
}
