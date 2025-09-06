package StringHandling;

public class Replace_Method {
	
	public static void main(String[] args) {
		//for replace the old char to new new char/new substring
		//
		//public String replace(char oc, char nc)
		//public String replace(charSequence ocs, charSequence ncs)
		//public String replaceAll(String regex, String nString)
		//public String replaceFirst(String regex, String nString)
		
		String s1="abc abc";
		System.out.println(s1);
		
		s1.replace('a', 'b');
		System.out.println(s1);
		System.out.println();
		
		String s2=s1.replace('a', 'b');
		System.out.println(s1);
		System.out.println(s2);
		System.out.println();
		
		String s3=s1.replace("a", "b");
		System.out.println(s1);
		System.out.println(s3);
		System.out.println();
		
		s1=s1.replace('a', 'd');
		System.out.println(s1);
		System.out.println();
		
		String s4=s1.replace("a", "e");
		System.out.println(s1);
		System.out.println(s4);
		System.out.println(s1==s4);
		System.out.println();
		
		String s5=s1.replace("D", "e");
		System.out.println(s1);
		System.out.println(s5);
		System.out.println(s1==s5);
		System.out.println();
		
		String s6="abc.text";
		String s7=s6.replace(".", "#");
		System.out.println(s6);
		System.out.println(s7);
		System.out.println();
		
		String s8=s6.replaceAll(".", "#");
		System.out.println(s8);
		System.out.println();
		
		String s9=s6.replaceFirst(".","#");
		System.out.println(s9);
		System.out.println();
		
		String s10=s6.replaceAll("\\.","#");
		System.out.println(s10);
		System.out.println();
		
		String s11=s6.replaceFirst("\\.", "#");
		System.out.println(s11);
		System.out.println();
		
		String s12="abc$bbc?cbc";
		String s13=s12.replace("\\$", " ");
		String s14=s13.replaceAll("\\?", "@");
		System.out.println(s12);
		System.out.println(s13);
		System.out.println(s14);
		System.out.println();
		
		String s15="abc";
		String s16=s15.replace('a', 'b');
		String s17=s15.replace('a', 'b');
		String s18=s15.replace('a', 'b');
		System.out.println(s16==s17);
		System.out.println(s17==s18);
		System.out.println(s16.equals(s17));
		System.out.println(s17.equals(s18));
		System.out.println();
		
		//conversion process with using replace method
		String s19="HariKrishna Core Java Ameerpet Hyderabad";
		String s20=s19.replaceFirst("H","h");
		String s21=s19.replaceAll("a", "A");
		String s22=s19.replace("o", "@");
		String s23=s22.replace("A", "a");
		System.out.println(s20);
		System.out.println(s21);
		System.out.println(s22);
		System.out.println(s23);
		System.out.println(s20==s21);
		System.out.println();
		
		//perform trim operation on String object
		//public String trim();
		String s24=s19.trim();
		String s25="  abc bbc   ";
		String s26=s25.trim();
		String s27=s26.replace(" ","");
		System.out.println(s24.length());
		System.out.println(s24);
		System.out.println(s25.length());
		System.out.println(s25);
		System.out.println(s26.length());
		System.out.println(s26);
		System.out.println(s27.length());
		System.out.println(s27);
		System.out.println();
		
		
		
	}
}
