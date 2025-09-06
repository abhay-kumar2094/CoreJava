package Array_Operation;

import java.util.Arrays;

public class Array_Marge {
	
	public static void marge(int[] arr1,int[] arr2) {
		int size=0;
		int[] add=new int[arr1.length+arr2.length];
		
		for(int i=0;i<arr1.length;i++) {
			add[i]=arr1[i];
			size++;
		}
		for(int j=0;j<arr2.length;j++) {
			add[size++]=arr2[j];
		}
		arr1=add;
		System.out.println(Arrays.toString(arr1));
	}
	public static void main(String[] args) {
		
		int[] input1= {10,34,56,7,3,21,56,23,0,3};
		int[] input2= {23,33,67,99,21,78,23};
		marge(input1,input2);

	}

}
