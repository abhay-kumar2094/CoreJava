package Multithreading;

public class Test_MyThread1 {

	public static void main(String[] args) {
		
		MyThread1 mt1=new MyThread1();
		mt1.start();
		
		for(int i=10;i>=0;i--) {
			System.out.println("value of i from main is "+i);
		}

	}

}
