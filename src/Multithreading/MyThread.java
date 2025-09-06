package Multithreading;

public class MyThread extends Thread {
	public void run() {
		System.out.println("run executed");
	}
	public static void main(String[] args) {
		MyThread mt=new MyThread();
		mt.start();
		System.out.println();
		MyThread th1=new MyThread();
		th1.start();
		System.out.println();
		System.out.println("main executed");
	}
}
