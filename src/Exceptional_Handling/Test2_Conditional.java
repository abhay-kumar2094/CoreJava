package Exceptional_Handling;

public class Test2_Conditional {
	
	public static void main(String[] args) {
		System.out.println(m1(5));
		}

		static int m1(int i) {
		while(i==5) {
		try {
			try {
				return 10;
				}
			finally {
				i= 20;
				}
				//i=30;	not execute by JVM after finally block and throw unreachable statement 
				//return i;	not execute by JVM after finally block and throw unreachable statement
				}
				finally {
				if(i==30) {
				break;
				//continue;
				}
				}
				}
				return 40;
				}
}
