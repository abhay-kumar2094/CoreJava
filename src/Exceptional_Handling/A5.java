package Exceptional_Handling;

public class A5 {
	
	void m1() {
		System.out.println("1");
		try {
		System.out.println("2");
		System.out.println(10/0);
		System.out.println("3");
		}
		catch(ArithmeticException ae) {
		System.out.println("4");
		try
		{
		System.out.println(10/0);
		}catch(ArithmeticException ae1) {
		//System.out.println(10/0);
		System.out.println("5");
		}
		System.out.println("6");
		}
		System.out.println("7");
		}
		public static void main(String[] args) {

		A5 a=new A5();
		a.m1();
		}
}
