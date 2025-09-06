package Test;

public class Table {
	
	public static void table(int input) throws InterruptedException {
		int table=0;
		System.out.println("Table of "+input+" is:-");
		for(int i=1;i<=10;i++) {
			table=input*i;
			Thread.sleep(1000);
			System.out.println(table);
		}
	}
}
