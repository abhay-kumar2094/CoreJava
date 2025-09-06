package StringHandling;

public class IndexOf_Method {

	public static void main(String[] args) {
		
		//public int indexOf(char ch)
				//public int indexOf(String s)
				//public int lastIndexOf(char)
				//public int lastIndexOf(String s)
				
				//public int indexOf(char ch,int fromindex)
				//public int indexOf(String s,int fromindex)
				//public int lastIndexOf(char,int fromindex)
				//public int lastIndexOf(String s,int fromindex)
				System.out.println();
				String s1="java programming language";
				
				/*System.out.println(s1.length());
				System.out.println(s1.indexOf("p"));
				System.out.println(s1.indexOf('a'));
				System.out.println(s1.lastIndexOf("a"));
				System.out.println(s1.lastIndexOf('l'));
				System.out.println(s1.indexOf("java"));
				System.out.println(s1.indexOf("jlan"));
				System.out.println(s1.indexOf("guage"));
				System.out.println(s1.lastIndexOf("lan"));
				System.out.println(s1.lastIndexOf('u'));
				System.out.println();*/
				
				System.out.println(s1.indexOf('o',5));
				System.out.println(s1.indexOf("a",17));
				System.out.println(s1.lastIndexOf("g",18));
				System.out.println(s1.lastIndexOf("m",22));
				System.out.println(s1.lastIndexOf("java",5));
				System.out.println(s1.lastIndexOf("pro",20));
				System.out.println(s1.lastIndexOf("java",-5));
				System.out.println(s1.lastIndexOf("hari	",15));
				System.out.println(s1.toString());
				System.out.println();
				
				String s2="javaHariKrishna";
				System.out.println(s2.length());
				System.out.println(s2.indexOf("hari",1));	
				System.out.println(s2.indexOf("Krishna",4));
				System.out.println(s2.lastIndexOf("hna",12));
				System.out.println(s2.equals("java"));
				System.out.println(s2.toString());
				System.out.println(s2.lastIndexOf("H"));
				System.out.println(s2.lastIndexOf("a",13));
				System.out.println(s2.lastIndexOf("r"));
				System.out.println(s2.indexOf("r"));
				System.out.println();
				System.out.println(s2.contains("javaHari"));
				System.out.println(s2.contains("Hari"));
				System.out.println(s2.contains("HK"));
				System.out.println(s2.contains("Krishna"));

	}

}
