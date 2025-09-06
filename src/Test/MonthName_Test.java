package Test;
import java.util.Scanner;

public class MonthName_Test {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter Month Number:-");
		int num=scn.nextInt();
		MonthName.monthName(num);

	}

}
