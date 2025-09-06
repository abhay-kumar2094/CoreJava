package StringHandling;

import java.util.Arrays;

public class Test6 {

	public static void main(String[] args) {
		
		String s1="abcd efgh ijkl mnop";
		String[] str1=s1.split(" ");
		String[] str=s1.split("");
		String s2=" ".trim();
		s2=String.join(",", str[0],str[1],str[2],str[3]);
		System.out.println(s2);
		System.out.println(Arrays.toString(str1));

	}

}
