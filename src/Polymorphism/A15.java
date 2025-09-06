package Polymorphism;

public class A15 {
	static void m3() {
		System.out.println("A15 static m3");
	}
	private void m1() {
		System.out.println("A15 m1");
	}
	
	void m2() {
		System.out.println("A15 m2");
		m1();
	}
	
	public static void main(String[] args) {
		System.out.println("A15 main");
	}
}
