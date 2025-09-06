package Polymorphism;

public class Sample1 extends Example1{
		static void m1() {
			System.out.println("Sample m1");
		}
		
		void m2() {
			System.out.println("Sample m2");
		}
		void m3() {
			System.out.println("Sample m3");
		}
		void m4(String s) {
			System.out.println("Sample string parm");
		}
		
		public static void main(String[] args) {
			
			Sample1 s=new Sample1();
			s.m1();
			s.m2();
			s.m3();
			s.m4("HK");
			System.out.println();
			Example1 e=new Sample1();
			e.m1();
			e.m2();
			e.m3();
			//e.m4("HK");
			System.out.println();
			Example1 e1=new Example1();
			e1.m1();
			e1.m2();
			e1.m3();
	}

}
