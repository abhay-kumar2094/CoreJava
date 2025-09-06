package Test1;

import java.util.Arrays;

public class Reverse_Array {
	
	public static void reverse(int[] input) {
		int temp=0;
		for(int i=0;i<input.length/2;i++) {
			for(int j=input.length-1-i;j<=input.length-1-i;) {
			temp=input[i];
			input[i]=input[j];
			input[j]=temp;
			break;
		}
		}
		System.out.println(Arrays.toString(input));
	}
	public static void main(String[] args) {
	int[] input= {11,23,9,0,65,27,99};
	reverse(input);
	}

}
