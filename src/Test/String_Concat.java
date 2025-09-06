package Test;

public class String_Concat {
	
	public static void margeWithoutConcat() {
		String s1="PHP Exercises and";
		String s2="Python Exercises";
		String result=s1+s2;
	System.out.println("Result using + operator:-"+result);
	
	System.out.println();
	
	StringBuilder sb=new StringBuilder();
	sb.append(s1);
	sb.append(" ");
	sb.append(s2);
	result=sb.toString();
	System.out.println("Result using stringbuilder append method:-"+result);
}
}
