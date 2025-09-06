package StringHandling;

public class CharAt_Method {

	public static void main(String[] args) {
		
		//public boolean contentEquals(StringBuffer cs)
				//public boolean contains(char seq)
				String s1=new String("a");
				String s2=new String("a");
				String s3="java by harikrishna";
				StringBuffer sb1=new StringBuffer("a");
				StringBuffer sb2=new StringBuffer("a");
				
				System.out.println(s1==s2);
				System.out.println(s1.equals(s2));
				System.out.println(s1.contentEquals(sb2));
				System.out.println(s1.equals(sb2));
				System.out.println(s1.contains(s2));
				System.out.println(s2.contains(sb1));
				//System.out.println(sb1.contentEquals(sb2));
				System.out.println(s3.contains("JAVA"));	//java is case sensitive
				//System.out.peintln(s1==sb1);
				//System.out.println(sb1.contentEquals(sb2));
				System.out.println(sb1.equals(sb2));
				System.out.println(s3.contains("krishna"));
				System.out.println();
				
				//public char charAt(int index)
				String s4="object oriented programming language";
				
				System.out.println(s4.charAt(1));
				System.out.println(s4.charAt(9));
				//System.out.println(s4.charAt(-1));		//String index out of bound exception
				//System.out.println(s4.charAt(50));		//String index out of bound exception
				//System.out.println(s4.charAt('p'));
				System.out.println(s4.charAt(0));
				System.out.println();

	}

}
