package StringHandling;

public class All_Methods {

	public static void main(String[] args) {
		
		String s1="Java By Hari Krishna";
		String s2="Java By Kiran Sir";
		//length method
		System.out.println("length method");
		System.out.println(s1.length());
		System.out.println(s2.length());
		System.out.println("isEmpty method");
		//isEmpty method
		System.out.println(s1.isEmpty());
		System.out.println(s2.isEmpty());
		
		System.out.println("HashCode Method");
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		System.out.println("CompareTo Method");
		System.out.println(s1.compareTo(s2));
		System.out.println(s2.compareTo(s1));
		
		String s3="abhay";
		String s4="Abhay";
		String s5="ABHAY KUMAR";
		System.out.println("CompareTo Method");
		System.out.println(s3.compareTo(s4));
		System.out.println(s3.compareTo(s5));
		
		System.out.println("CompareToIgnoreCase Method");
		System.out.println(s3.compareToIgnoreCase(s4));
		System.out.println(s3.compareToIgnoreCase(s5));
		
		
	}

}
