package Test1;

public class Cal {

	public static void main(String[] args) {
	
		int num=153;
		int digit=0;
		while(num!=0) {
		num=num/10;
		digit++;
		}
		System.out.println(digit);
	}

}
