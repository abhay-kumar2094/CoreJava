package Polymorphism;

public class Sample extends Example {
	
	Sample() {
		System.out.println("Sample zero param cons");
	}
	Sample(String s) {
		super(10);
		System.out.println("String param cons");
	}
	public static void main(String[] args) {
		
			Sample s1=new Sample();
			Sample s2=new Sample("abc");
	}

}
