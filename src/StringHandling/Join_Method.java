package StringHandling;

public class Join_Method {
	
	public static void main(String[] args) {
		//public String join(String delim.CharSequence...cs)
		
		String s1="Hari";
		String s2=s1.concat("Krishna");
		System.out.println(s1);
		System.out.println(s2);
		String s3="-".concat("H").concat("a").concat("r").concat("i");
		System.out.println(s3);
		String s4="a"+"b"+"c"+"d".concat("-");
		System.out.println(s4.toString());
		System.out.println();
		String s5="Hari";
		String s6="Krishna";
		String s7=s5+s6+" ".concat("corejava")+" "+"hyderabad".concat(" ")+"ameerpet";
		System.out.println(s7.toString());
		System.out.println();
		
		
		String s8=String.join("-","a","b","c","d");
		String s9=String.join("","a","b","c","d");
		String s10=String.join("-");
		String s11=String.join("a","b","c","d");
		String s12=String.join("-","a");
		String s13=String.join("-","a","b");
		String s14=String.join("-", new StringBuffer("b"),new StringBuffer("c"));
		System.out.println("s8:: "+s8);
		System.out.println("s9:: "+s9);
		System.out.println("s10:: "+s10);
		System.out.println("s11:: "+s11);
		System.out.println("s12:: "+s12);
		System.out.println("s13:: "+s13);
		System.out.println("s14:: "+s14);
		System.out.println();
		
		String s15="p";
		String s16=s15+"q";
		String s17=new StringBuilder().append(s15).append("q").toString();
		
		String s18=s15.concat("q");
		
		//concatenting more strings
		String s19="a"+"b"+"c"+"d";
		String s20="a".concat("b").concat("c").concat("d");
		String s21=String.join("", "a","b","c","d");
		String s22=String.join("-", "a","b","c","d");
		System.out.println();
		
		System.out.println("s15:: "+s15);
		System.out.println("s16:: "+s16);
		System.out.println("s18:: "+s17);
		System.out.println("s18:: "+s18);
		System.out.println();
		
		System.out.println("s19:: "+s19);
		System.out.println("s20:: "+s20);
		System.out.println("s21:: "+s21);
		System.out.println("s22:: "+s22);
		
		
		  String f1="A"; 
		  String f2="B"; 
		  String f3=String.join(":", f1,f2);
		  System.out.println(f3); 
		  String f4="D"; 
		  String result=String.join(":", f3,f4);
		  System.out.println("Result = "+result);
		 
		String result1="A".concat(":").concat("B").concat(":").concat("D");
		System.out.println(result1);
		
		String result2="A"+":"+"B"+":"+"D";
		System.out.println(result2);
		//==============================================//
		String s23=String.join(":", "a","b","c","d");
		System.out.println(s23);
		/*String s24="How Are You?";
		String[] s25=s24.split(" ");
		String s26="";
		for(int i=s25.length-1;i>=0;i--) {
			s26+=s25[i].concat(" ");
		}
		System.out.println(s26);*/
	}

}
