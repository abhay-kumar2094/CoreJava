package StringHandling;

public class Equals_IgnoreCase {
	
	public static void main(String[] args) {
		//public boolean euqals(Object o)
		//public boolean EqualsIgnoreCase(String s)
		String s1="a";
		String s2="a";
		
		String s3=new String("a");
		String s4=new String("a");
		
		StringBuffer s5=new StringBuffer("a");
		StringBuffer s6=new StringBuffer("a");
		System.out.println(s1==s2); //true
		System.out.println(s3==s4); //false
		System.out.println(s5==s6); //false
		System.out.println();
		System.out.println(s1.equals(s2)); //true
		System.out.println(s3.equals(s4)); //true
		System.out.println(s5.equals(s6)); //true
		System.out.println();
		String s7="a";
		String s8="A";
		System.out.println(s7==s8); //false
		System.out.println(s7.equals(s8)); //false
		System.out.println(s7.equalsIgnoreCase(s8)); //true
		System.out.println();
		
		Example2 e1=new Example2(5);
		Example2 e2=new Example2(5);
		Example2 e3=new Example2(6);
		Example2 e4=e3;
		System.out.println(e1==e2); //false
		System.out.println(e2==e3); //false
		System.out.println(e3==e4); //true
		System.out.println();
		System.out.println(e1.equals(e2)); //false
		System.out.println(e2.equals(e3)); //false
		System.out.println(e3.equals(e4)); //true
		System.out.println();
		Sample sm1=new Sample();
		//System.out.println(e1==sm1);
		System.out.println(e1.equals(sm1)); //false
		System.out.println(sm1==null); //false
		System.out.println(sm1.equals(null)); //false
		System.out.println(e1==null); //false
		System.out.println(e1.equals(null)); //false
}
}
