package Inheritance;

public class Sample extends Example{
	static int b=m2();
	
	static int m2() {
		System.out.println("B SM");
		return 20;
	}
	static {
		System.out.println("B SB");
	}
	public static void main(String[] args) {
		System.out.println("Main Method");
		System.out.println(a);
		System.out.println(b);

	}

}
