package StringHandling;

public class SubString_Method {

	public static void main(String[] args) {
		
		//public String substring(int start);
				//public String substring(int start,int end);
				
				String s1="Java Programming Language";
				
				System.out.println(s1.length());
				System.out.println(s1.substring(5));
				System.out.println(s1.substring(5,16));
				System.out.println(s1.substring(17));
				//System.out.println(s1.substring(-5,12)); //String index out of bound exception
				System.out.println();
				String s2="javabyharikrishna";
				System.out.println(s2.substring(6,10));
				System.out.println(s2.indexOf("harikrishna"));
				System.out.println();
				
				int start=s1.indexOf("Programming");
				int end=start+7;
				System.out.println(s1.substring(start,end));
				System.out.println(s1.substring(5,12));

	}

}
