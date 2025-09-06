package StringHandling;

public class String_Handling_Test {

	public static void main(String[] args) {
		String s1="javabyHarikrishna";
		String s2="nareshIT";
		//length method
		System.out.println(s1.length());
		//toString method
		System.out.println(s1.toString());
		
		//substring method
		System.out.println(s1.substring(5));
		System.out.println(s1.substring(5,11));
		
		//contains method
		System.out.println(s1.contains("krishna"));
		System.out.println(s1.contains("javakrishna"));
		System.out.println();
		
		//equals methos
		System.out.println(s1.equals("javabyharikrishna"));
		System.out.println(s1.equals(s2));
		System.out.println();
		//isEmpty method
		System.out.println("isEmpty method");
		System.out.println(s1.isEmpty());
		System.out.println();
		//toUpperCase
		String s4="JAVA BY KIRAN SIR";
		System.out.println("toUpperCaseMethod");
		System.out.println(s1.toUpperCase());
		System.out.println(s1.substring(5,11).toUpperCase());
		System.out.println(s1.substring(0, 4).equals("java"));
		System.out.println(s4.toLowerCase());
		System.out.println();
		
		//StartsWith and EndsWith Method
		System.out.println("StartsWith and EndsWith Method");
		System.out.println(s1.startsWith("j"));
		System.out.println(s1.substring(0,4).startsWith("java"));
		System.out.println(s1.substring(0,4).length());
		System.out.println(s1.substring(0,4).isEmpty());
		System.out.println();
		
		//charAt method
		System.out.println("charAt method");
		System.out.println(s1.charAt(0));
		System.out.println(s1.charAt(5));
		System.out.println();
		
		//indexOf method
		System.out.println("indexOf method");
		System.out.println(s1.indexOf('j'));
		System.out.println(s1.indexOf("java"));
		System.out.println(s1.substring(0,5).indexOf('k'));
		System.out.println();
		
		//replace method
		System.out.println("replace method");
		System.out.println(s1.replace('a', 'm').replaceFirst("m", "a").replaceAll("m", "a"));
		System.out.println(s1.replaceFirst("y", "a"));
		System.out.println();
		//Hashcode method
		System.out.println("Hashcode method");
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println();
		
		//equalsIgnoreCase
		System.out.println(s1.equalsIgnoreCase("JAVABYHARIKRISHNA"));
		System.out.println(s1.substring(0, 4).equalsIgnoreCase("JAVA"));
		System.out.println();
		
		//concat method
		String s3=s1.concat("Ameerpet").concat(" ").concat("Hyderabad");
		System.out.println(s1.concat("Ameerpet"));
		System.out.println(s1);
		System.out.println(s3);
		System.out.println();
		
		//+ operator
		System.out.println("+ operator");
		System.out.println(s1+" "+"ameerpet"+" "+"hyderabad");
		System.out.println(s1);
		System.out.println();
		
		String s5=" Abhayanand";
		//join method
		char[] ch=s5.toCharArray();
		StringBuilder s6=new StringBuilder();
		System.out.println("join method");
		for(int i=1;i<s5.length();i++) {
			s6=s6.append(ch[i]+":");
			}
		
		System.out.println(s6);
		
	}

}
