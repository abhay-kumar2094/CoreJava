package Test;
import java.util.Scanner;

public class Table_Test {

	public static void main(String[] args) throws InterruptedException {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter Input Table:-");
		int input=scn.nextInt();
		Table.table(input);

	}

}
