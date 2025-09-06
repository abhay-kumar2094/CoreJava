package Multithreading;

class MyRunnable implements Runnable {
public void run() {
	System.out.println("run executed");
}
	public static void main(String[] args) {
		MyRunnable mr=new MyRunnable();
		//mr.start();
		Thread th=new Thread(mr);
		th.start();
		System.out.println();
		Thread th1=new Thread(mr);
		th1.start();
		System.out.println();
		Thread th2=new Thread(mr);
		th2.start();
		System.out.println();
		System.out.println("main executed");
	}

}
