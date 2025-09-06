package Polymorphism;

public class Cons_Over {
	
	Cons_Over() {
		System.out.println("A zero-parm");
	}
	Cons_Over(int a) {
		System.out.println("A int-parm");
	}
	Cons_Over(String s) {
		System.out.println("A string-parm");
	}
	public static void main(String[] args) {
		
		Cons_Over a=new Cons_Over();
		Cons_Over a1=new Cons_Over(10);
		Cons_Over a2=new Cons_Over("Abhay");
	}

}
