package Test;

public class QubeRoot {
	
	public static void qubeRoot(int a) {
		int qube=0;
		for(int i=1;i<=a;i++) {
			qube=(i*i*i);
			System.out.println("Qube Root value of "+i+" is "+qube);
			}
	}
}
