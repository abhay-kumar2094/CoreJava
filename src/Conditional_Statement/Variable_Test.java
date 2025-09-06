package Conditional_Statement;

public class Variable_Test {
	//static variable
	static int x=10;
	static int y=20;
	//static int z=m1();
	//non-static variable
	int a=30;
	int b=40;
	
		int c=m1();
		int d=m4();
		int m1() {
		//static variable can call from non-static method
		System.out.println(x);
		System.out.println(y);
		//non-static variable can also call from non-static method
		System.out.println(a);
		System.out.println(b);
		//non-static method can also call from other non-static method 
		m2();
		//static method can also call from other non-static method 
		m3();
		return 0;
	}
	void m2() {
		System.out.println("M2 non-static method");
	}
	static void m3() {
		System.out.println("M3 non-static method");
		System.out.println(x);
		System.out.println(y);
		
		//non-static variable can not call from static method
		//System.out.println(a);
		//System.out.println(b);
		
		//non-static method  not also call from static method
		//m2();
	}
	static int m4() {
		m3();
		//m1();
		return 50;
	}
	/*
	 * Non-Static Variable && Non-Static Method Calling and Execution
	 * non-static variable are accessible in non-static method but not accessible in static method
	 * we call non-static method and static method using non-static variable.
	 * In static method only static variable and static method are accessible but non-static variable 
	 * and non-static method are not accessible in static method.  
	 * In non-static method static method, non-static variable as well as static variable are accessible
	 */
	public static void main(String[] args) {
		Variable_Test a=new Variable_Test();
		a.m1();

	}

}
