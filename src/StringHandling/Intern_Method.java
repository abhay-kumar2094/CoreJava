package StringHandling;

public class Intern_Method {
	
public static void main(String[] args) {
		
		//public String intern()
		
		String s1="Hari";
		String s2=s1.intern();
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		System.out.println();
		
		String s3=new String("NIT");
		String s4=s3.intern();
		System.out.println(s3==s4);
		System.out.println(s3.equals(s4));
		System.out.println();
		String s5="NIT";
		System.out.println(s4==s5);
		System.out.println();
		
		String s6=s1.trim();
		String s7=s6.intern();
		System.out.println(s6==s7);
		System.out.println();
		
		String s8="HariNIT";
		String s9=s6.concat(s5);
		String s10=s9.intern();
		System.out.println(s8==s9);
		System.out.println(s8==s10);
		System.out.println(s10);
		
		String s11="Abhayanand";
		String s12="Kumar"+s11.intern();
		
		
		

	}
}
