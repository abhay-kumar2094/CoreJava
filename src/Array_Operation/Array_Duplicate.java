package Array_Operation;

import java.util.Arrays;
import java.util.*;
public class Array_Duplicate {
	public static void duplicate(int[] arr1,int[] arr2) {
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
		//remove duplicate
		for(int i=0;i<arr1.length;i++) {
			for(int j=i+1;j<arr1.length;j++) {
				if(arr1[i]==arr1[j]) {
					//System.out.println(j);
					remove(arr1,j);
				}
			}
		}
		Set<Integer> set=new HashSet();
		for(int i=0;i<arr1.length;i++) {
			set.add(arr1[i]);
		}
		System.out.println(set);
	}
	public static void remove(int[] input,int index) {
		for(int i=index;i<input.length-1;i++) {
			input[i]=input[i+1];
			index++;
		}
		input[index]=0;
	}
	public static void main(String[] args) {
		int[] input1= {10,34,56,7,3,21,56,23,0,3};
		int[] input2= {23,33,67,99,21,78,23};
		duplicate(input1,input2);

	}

}
