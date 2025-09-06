package Test1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Array_Remove {
	
	public static void remove(int[] input) {
		int index=3;
		for(int i=index;i<input.length-1;i++) {
			input[i]=input[i+1];
			index++;
		}
		input[index]=0;
		System.out.println("Array:-"+Arrays.toString(input));
		ArrayList<Integer> set=new ArrayList<Integer>();
		for(int i=0;i<input.length;i++) {
			set.add(input[i]);
		}
		System.out.println(set);
		}
	public static void main(String[] args) {
		int[] input= {11,23,59,65,73,9,0,99};
		remove(input);
	}

}
