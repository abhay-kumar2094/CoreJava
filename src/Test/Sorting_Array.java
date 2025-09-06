package Test;

import java.util.Arrays;

public class Sorting_Array {
	
	public static void sorting() {
		int[] a= {2,5,7,45,78,34,56,11};
		int temp=0;
		System.out.println("Original Array:-"+Arrays.toString(a));
		System.out.println();
		//sorting accending order
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println("Sorting Array:-"+Arrays.toString(a));
		System.out.println("Secong Largest Elements:-"+a[a.length-2]);
		System.out.println("Secong Smallest Elements:-"+a[1]);
	}
}
