package Test1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Array_Test {
	
	public static void comm(int[] input1,int[] input2) {
		int size=0;
		int[] result=new int[input1.length+input2.length];
		for(int i=0;i<input1.length;i++) {
			for(int j=i+1;j<input1.length;j++) {
				if(input1[i]==input1[j]) {
					remove(input1,j);
				}
			}
		}
		for(int i=0;i<input2.length;i++) {
			for(int j=i+1;j<input2.length;j++) {
				if(input2[i]==input2[j]) {
				remove(input2,j);
			}
		}
	}
		System.out.println("Array1:- "+Arrays.toString(input1));
		System.out.println("Array1:- "+Arrays.toString(input2));
		for(int i=0;i<input1.length;i++) {
			result[i]=input1[i];
			size++;
		}
		for(int j=0;j<input2.length;j++) {
			result[size++]=input2[j];
		}
		System.out.println("Array1:- "+Arrays.toString(result));
	}
		public static void remove(int[] input,int index) {
			for(int i=index;i<input.length-1;i++) {
				input[i]=input[i+1];
				index++;
			}
			input[index]=0;
		}
	public static void main(String[] args) {
	int[] input1= {11,0,45,67,33,4,9,23,67,1,45,33};
	int[] input2= {0,6,7,99,12,45,99,12};
	comm(input1,input2);
	}

}
