package StringHandling;

public class StartWith_EndWith {

	public static void main(String[] args) {
				
				//public boolean startsWith(String s)
				//public boolean endsWith(String s)
				
				String s1="abc bbc cbc";
				System.out.println(s1.length());
				System.out.println(s1.startsWith("cbc"));
				System.out.println(s1.startsWith("a"));
				System.out.println(s1.startsWith("abc"));
				System.out.println(s1.startsWith("adc"));
				System.out.println(s1.startsWith("abc bbc"));
				System.out.println(s1.startsWith("abcbbc"));
				System.out.println(s1.startsWith("Abc"));
				//System.out.println(s1.startsWith("Abc").toLowerCase());
				System.out.println();
				System.out.println(s1.endsWith("cbc"));
				System.out.println(s1.endsWith("c"));
				System.out.println(s1.endsWith("bbc"));
				System.out.println(s1.endsWith("cb"));
				//System.out.println(s1.endsWith("CBC").toLowerCase());
				//System.out.println(s1.toLowerCase("CBC").endsWith("CBC"));
				System.out.println(s1.endsWith("abc bbc cbc"));
				System.out.println(s1.endsWith("bbc cbc"));
				System.out.println(s1.contains("bbc"));
				System.out.println(s1.contains("bbccbc"));
				//System.out.println(s1.contains("Bbc").toLowerCase());
				System.out.println(s1.toString());
				System.out.println(s1);
				
			}

		


	}


