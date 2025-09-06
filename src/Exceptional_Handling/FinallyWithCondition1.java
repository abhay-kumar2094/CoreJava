package Exceptional_Handling;

public class FinallyWithCondition1 {
	
public static void main(String[] arsg) {
		
		m1();
	}
	static void m1() {
		
		try{
		System.out.println("In Outer Try");
		
		try {
		System.out.println("In Inner Try");
		}//inner try
		catch(NullPointerException e) {
			System.out.println("In Inner catch");
			}
		finally {
		System.out.println("In Inner Finally");
		//return 10;
		}
		System.out.println("After Inner try/catch/finally");
		}//outer try
		catch(NullPointerException e) {
			System.out.println("In Outer catch");
			}
		finally {
		System.out.println("In Outer finall");
		}
		System.out.println("After Outer try/catch/finally");
		}
}
