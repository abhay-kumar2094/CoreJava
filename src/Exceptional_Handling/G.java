package Exceptional_Handling;

public class G extends A{
	
	void m1() throws InterruptedException {
		try {
			F.m2();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
}
