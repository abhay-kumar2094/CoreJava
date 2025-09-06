package Test1;

import java.util.ArrayList;
import java.util.Arrays;
//import java.util.HashSet;
import java.util.*;
public class Array_String {
	
	public static void comm(String[] input) {
		int index=0;
		for(int i=0;i<input.length;i++) {
			for(int j=i+1;j<input.length;j++) {
				if(input[i].equals(input[j])) {
					index=j;
					remove(input,j);
				}
			}
			
		}
		System.out.println(Arrays.toString(input));
		Set<String> al=new HashSet<String>(Arrays.asList(input));
		System.out.println(al);
	}
		public static void remove(String[] input,int index) {
			for(int i=index;i<input.length-1;i++) {
				input[i]=input[i+1];
				index++;
			}
			input[index]="";
					}
	public static void main(String[] args) {
		String[] num= {"11","10","34","56","33","0","11","23","45","67","9","0","34","33","45"};
		comm(num);

	}

}
