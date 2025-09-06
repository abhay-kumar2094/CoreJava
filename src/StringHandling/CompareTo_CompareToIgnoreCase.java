package StringHandling;

public class CompareTo_CompareToIgnoreCase {

	public static void main(String[] args) {
		
		//public int CompareTo
		//public int CompareToIgnoreCase
		
		String s1="abc";
		String s2="abc";
		String s3="aBc";
		System.out.println(s1.compareTo(s2));
		System.out.println(s1==s2);
		System.out.println();
		
		System.out.println(s1.equals(s2));
		System.out.println(s1.compareTo(s3));
		System.out.println(s1.compareToIgnoreCase(s2));
		System.out.println(s1.compareToIgnoreCase(s3));
		System.out.println();
		
		String s4="abcdef";
		System.out.println(s1.compareTo(s4));
		System.out.println(s2.compareTo(s4));
		System.out.println(s3.compareTo(s4));
		System.out.println(s3.compareToIgnoreCase(s4));
		System.out.println(s4.compareToIgnoreCase(s3));
		System.out.println();
		System.out.println(s4.compareTo(s1));
		System.out.println(s4.compareTo(s2));
		System.out.println(s4.compareToIgnoreCase(s3));
		System.out.println();
		
		String s5=new String("abc");
		System.out.println(s1.compareTo(s5));
		System.out.println(s3.compareToIgnoreCase(s5));
		

	}

}
