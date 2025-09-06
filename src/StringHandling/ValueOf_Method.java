package StringHandling;
import java.util.Scanner;
public class ValueOf_Method {
	
	/*public static void reverse(String original) {
		char ch;
		char[] rev=original.toCharArray();
		for(int i=rev.length-1;i>=0;i--) {
			ch=rev[i];
			String s1=(String.valueOf(ch));
			System.out.println(s1);
		}
	}*/
	public static void main(String[] args) {
		/*Scanner scn=new Scanner(System.in);
		System.out.println("Enter String::");
		String original=scn.nextLine();
		reverse(original);
		String s1="JavaHariKrishna";
		char[] ch=s1.toCharArray();
		System.out.println(ch);*/
				//converting any data type,including primitive type value,into string type
				//public String valueOf(Xxx value)
				//System.out.println(String.valueOf(null));
				System.out.println(String.valueOf(10));
				System.out.println(String.valueOf(10.67));
				System.out.println(String.valueOf('a'));
				System.out.println(String.valueOf(true));
				System.out.println();
				System.out.println(String.valueOf("abc"));
				System.out.println(String.valueOf(new char[] {'a','b'}));
				System.out.println(String.valueOf((String)null));
				System.out.println(String.valueOf((A1)null));
				System.out.println(String.valueOf(new A1()));
				System.out.println(String.valueOf(new B1()));
			}

		}

		class A1 {
			
		}

		class B1 {
			int x;
			B1() {}
			B1(int x) {
				this.x=x;
			}
			String m1() {
				return 
			//	""+x;
			//	Integer.toString(x);
				String.valueOf(x);
			}
		

		
		
	}


