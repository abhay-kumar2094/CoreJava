package StringHandling;

public class ToString {

	public static void main(String[] args) {
		
		//this method return the current object contents console on display
				//public String toString()
				String s1="hari";
				System.out.println("s1:: "+s1);
				System.out.println(s1.toString());
				System.out.println();
				
				String s2=new String("Naresh IT");
				System.out.println("s2::"+s2);
				System.out.println(s2.toString());
				
				String s3=null;
				System.out.println("s3::"+s3);
				//System.out.println(s3.toString());  //null pointer exception
				System.out.println();
				
				String s4;
				//System.out.println("s4::"+s4);
				System.out.println();
				
				System.out.println("s5::"+s5);
				System.out.println();
				
				Example e1=new Example(7);
				System.out.println("e1::"+e1);
				System.out.println();
				
				Example e2=null;
				System.out.println("e2::"+e2);
				System.out.println();
				
				Example e3;
				//System.out.println("e3::"+e3);
				
				System.out.println(e4);

	}
	static String s5;
	static Example1 e4;
}
