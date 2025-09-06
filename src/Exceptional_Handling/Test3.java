package Exceptional_Handling;

public class Test3 {

public static void main(String[] args) {
		
		
		int a=Integer.parseInt(args[0]);
		try
		{
		int[] ia =new int[a];
		System.out.println(ia.length);
		}catch (NegativeArraySizeException e) {
		int b=a+20;

		System.out.println(a);
		System.out.println(b);
		}catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Please enter one integer value");
		}catch (NumberFormatException e) {
			System.out.println("Enter only integer value");
		}catch (Exception e) {
			System.out.println("Please enter integer value");
		}	
		}
}
