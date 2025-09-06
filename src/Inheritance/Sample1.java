package Inheritance;

public class Sample1 extends Example1{
	
	Sample1() {
		System.out.println("Sample1 Zero-param");
	}
	Sample1(int a) {
		super(10);
		System.out.println("Sample1 int-param");
	}
	public static void main(String[] args) {
		
		System.out.println("Sample1 main");
		Sample1 s1=new Sample1();
		Sample1 s2=new Sample1(10);

	}

}
