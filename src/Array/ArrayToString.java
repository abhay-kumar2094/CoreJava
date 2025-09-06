package Array;

import java.util.Arrays;
import java.util.stream.*;

public class ArrayToString {

	public static void main(String[] args) {
		
		String[] stringArray= {"My", "Name","Is","Abhay","Kumar"};
		String s1=convertingArrayToStringUsingToString(stringArray);
		System.out.println("Array To String::"+s1);
		System.out.println();
		String s2=convertingArrayToStringUsingToAppendMethod(stringArray);
		System.out.println("ArrayToStringUsingAppendMethod::"+s2);
	}
	public static String convertingArrayToStringUsingToString(String[] stringArray) {
		return Arrays.toString(stringArray);
	}
	public static String convertingArrayToStringUsingToAppendMethod(String[] stringArray) {
		StringBuilder sb=new StringBuilder();
		
		for(int i=0;i<stringArray.length;i++) {
			sb.append(stringArray[i]);
			sb.append(" ");
		}
		return sb.toString();
	}
}
