package Polymorphism;

public class B15 extends A15{
	static void m3() {
		A15.m3();
		System.out.println("B15 m3");
	}
	void m1() {
		System.out.println("B15 m1");
	}
	
	public static void main(String[] args) {
		A15.main(args);
		B15 b=new B15();
		b.m1();
		b.m2();
		b.m3();
		
		A15 a=new B15();
		//a.m1();
		a.m2();
	}

}
