package Array_Operation;

import java.util.Arrays;

public class Array_Even {
	
	public static void even(int[] input) {
		int size=1;
		int[] sort=new int[input.length];
		for(int j=0;j<=input.length-1;j++) {
			if(j%2!=0) {
				sort[size]=input[j];
				size+=2;
			}
		}
		System.out.println(Arrays.toString(sort));
	}
	public static void main(String[] args) {
	
		int[] input= {10,34,56,7,23,11,99,34,45};
		even(input);
	}

}
