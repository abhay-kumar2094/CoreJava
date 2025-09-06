package Polymorphism;

public class Example {
	
	Example() {
		this(10);
		System.out.println("Example Non param-cons");
	}
	Example(int a) {
		this("abc");
		System.out.println("Example int param-cons");
	}
	Example(String s) {
		System.out.println("Example string param-cons");
	}
}
