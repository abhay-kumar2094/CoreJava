package Exceptional_Handling;

public class FinallyWithCondition3 {
	
public static void main(String[] arsg) {
		
		m1();
	}
	static void m1() {
		
		try{
		System.out.println("In Outer Try");
		
		try {
		System.out.println("In Inner Try");
		System.out.println(10/0);
		}
		catch(NullPointerException e) {
			System.out.println("In Inner catch");
			}
		finally {
		System.out.println("In Inner Finally");
		return;
		}
		//System.out.println("After Inner try/catch/finally");
		}
		catch(NullPointerException e) {
			System.out.println("In Outer catch");
			}
		finally {
		System.out.println("In Outer finall");
		}
		System.out.println("After Outer try/catch/finally");

		}
}
