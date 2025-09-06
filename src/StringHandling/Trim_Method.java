package StringHandling;

public class Trim_Method {

	public static void main(String[] args) {
		
		//removing tailing and leading space
		//public string trim()
		
		String s1="  abc bbc ";
		System.out.println(s1.length());
		System.out.println(s1.toString());
		System.out.println();
		String s2=s1.trim();
		System.out.println(s2.length());
		System.out.println(s2.toString());
		System.out.println();
		String s3=s2.replace(" ", "");
		System.out.println(s3.length());
		System.out.println(s3.toString());
		System.out.println();
		
		String s4=s3.trim();
		String s5=s3.trim();
		System.out.println(s4==s5);
		String s6=s5.trim();
		System.out.println(s5==s6);
		System.out.println();
		
		String s7="Hari Krishana NIT Ameerpit Hyderabad";
		System.out.println(s7.length());
		System.out.println(s7.toString());
		String s8=s7.replace(" ", "");
		String s9=s7.replaceFirst(" ","");
		System.out.println(s8.length());
		System.out.println(s8.toString());
		System.out.println(s9.length());
		System.out.println(s9.toString());
		System.out.println();
		
		String s10=s7.replaceAll(" ", "");
		System.out.println(s10.length());
		System.out.println(s10.toString());
		System.out.println();

	}

}
