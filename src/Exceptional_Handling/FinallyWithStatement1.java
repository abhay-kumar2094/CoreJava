package Exceptional_Handling;
//Finally block with transfer statement return/break/continue.

//Finally  with return statement
	
	//*-If we place return statement in finally block always finally block will be return value to the 
	 //calling method.*/
	
//We have three cases with return statement.
	
	/*-The return value from try block or from catch block is overridden by finally block return value.

	  -The exception raised in try block is Suppressed and replace by the value returning from finally block.

	  -After place return statement in finally block we can not place any statement after try/catch/finally
	   block at the end of method compilere will throw "unreachable" error,this statement never executed by 
	   JVM.*/
//==============================================================================================================
	
	/*class FinallyWithStatement {

		public static void main(String[] args) {
		System.out.println(m1() );

		}
		static int m1() {
		
		try {
		System.out.println("In try");
		return 10;
		}
		catch(ArithmeticException ae) {
		System.out.println("In catch");
		return 20;
		}
		finally {
		System.out.println("In finally");
		return 30;
		}
		}
		}*/
//================================================================================================================
public class FinallyWithStatement1 {
	
	public static void main(String[] args) {
		System.out.println(m1() );

		}
		static int m1() {
		
		try {
		System.out.println("In try");
		return 10;
		}
		catch(ArithmeticException ae) {
		System.out.println("In catch");
		return 20;
		}
		finally {
		System.out.println("In finally");
		return 30;
		}
		}
}
