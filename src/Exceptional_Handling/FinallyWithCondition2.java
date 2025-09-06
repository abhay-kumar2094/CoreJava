package Exceptional_Handling;

public class FinallyWithCondition2 {
	
public static void main(String[] arsg) {
		
		System.out.println(m1());
	}
	static int m1() {
		
		try{
		System.out.println("In Outer Try");
		
		try {
		System.out.println("In Inner Try");
		System.out.println(10/0);
		}//inner try
		catch(NullPointerException e) {
			System.out.println("In Inner catch");
			}
		finally {
		System.out.println("In Inner Finally");
		//return 20;
		}
		//System.out.println("After Inner try/catch/finally");
		}//outer try
		/*catch(NullPointerException e) {
			System.out.println("In Outer catch");
			}*/
			catch(ArithmeticException e) {
			System.out.println("In Outer catch");
			}
		finally {
		System.out.println("In Outer finall");
		//return 30;
		}
		System.out.println("After Outer try/catch/finally");
		return 30;
		}
}
