package Conditional_Statement;
import java.util.Scanner;
public class Input_From_Key {

	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter Base value::");
		int base=scn.nextInt();
		System.out.println("Enter power value::");
		int power=scn.nextInt();
		int result=0;
		
		if(base>0 & power>0) {
			result=base*power;
			System.out.println(result);
		}
		

	}

}
