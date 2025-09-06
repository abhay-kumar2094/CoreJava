package Test1;

import java.util.Arrays;

public class Test5 {
	
	public static void m1(String input,int num1,int num2) {
		String[] s=input.split("");
		for(int i=0;i<s.length;i++) {
			if(i==num1 || i==num2) {
				s[i]=" ";
				
			}
		}
		System.out.println(Arrays.toString(s));
	}
	public static void insert(String s,int i1,int i2) {
		
	}
	public static void main(String[] args) {
		String s="AbhayanandKumar";
		int n1=5,n2=10;
		m1(s,n1,n2);

	}

}
