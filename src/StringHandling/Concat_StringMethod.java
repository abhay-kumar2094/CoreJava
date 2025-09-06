package StringHandling;

public class Concat_StringMethod {
	
public static void main(String[] args) {
		
		//public String concat(String s);
		
		String s1="Hari";
		String s2=s1;
		//System.out.println(s2);
		System.out.println(s1);
		System.out.println(s1.concat("Krishna"));
		System.out.println(s2.concat("Krishna"));
		System.out.println(s1);
		
		String s3="a";
		s3.concat("b");
		System.out.println(s3);
		System.out.println();
		
		String s4=s3.concat("c");
		System.out.println("s3: "+s3);
		System.out.println("s4: "+s4);
		System.out.println(s3==s4);
		System.out.println();
		
		s3=s3.concat("d");
		System.out.println(s3);
		System.out.println(s3.concat("e"));
		System.out.println(s3);
		System.out.println();
		
		System.out.println(s3=s3.concat("f"));
		System.out.println(s3);
		System.out.println();
		
		String s5=s3.concat("");
		System.out.println("s3: "+s3);
		System.out.println("s5: "+s5);
		System.out.println(s3==s5);
		//System.out.println(s5.equals(s3));
		//System.out.println(s5.contains(s5));
		System.out.println();
		
		String s6="";
		String s7=s6.concat(s3);
		System.out.println("s6: "+s6);
		System.out.println("s7: "+s7);
		System.out.println(s6==s7);
		System.out.println();
		
		String s8="p";
		String s9=s8+"q";
		String s10=s8+"";
		String s11=""+s8;
		
		System.out.println("s8: "+s8);
		System.out.println("s9: "+s9);
		System.out.println("s10: "+s10);
		System.out.println(s8==s9);
		System.out.println(s10==s8);
		System.out.println(s10.equals(s8));
		System.out.println(s10.contains(s8));
		System.out.println("s11: "+s11);
		System.out.println(s11==s8);
		System.out.println(s10==s11);
		System.out.println();
		
		String s12="a";
		String s13="b";
		String s14="c";
		
		String s15="abc";
		String s16="a"+"b"+"c";
		String s17="a".concat("b").concat("c");
		System.out.println(s15==s16);
		System.out.println(s15==s17);
		System.out.println(s16==s17);
		System.out.println();
		
		s1="a";
		String s18=s1.concat("b");
		String s19=s1.concat("b");
		System.out.println(s18==s19);
		System.out.println("s19: "+s19.toString());
		System.out.println();
		
		String s20=s1.concat("");
		String s21=s1.concat("");
		System.out.println(s20==s21);
		System.out.println(s1==s20);
		System.out.println(s1==s21);
		System.out.println(s1.equals(s20));
		
	}
}
