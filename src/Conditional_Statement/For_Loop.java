package Conditional_Statement;

public class For_Loop {
	
	public int valueReader(int value) {
			for(int i=0;i<=value;i++) {
			System.out.println("value of i is "+i);
		}
		return value;
	}
	
	public static void main(String[] args) {
		For_Loop a=new For_Loop();
		a.valueReader(5);
		//System.out.println("main");
	}
}
