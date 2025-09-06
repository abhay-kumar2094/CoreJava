package Test;

public class LeapYear {
	
	public static void leapYear(int a) {
		if(a%4==0 || a%400==0) {
			System.out.println(a+" is leap year.");
		}else {
			System.out.println(a+" is not leap year!!!");
		}
	}
}
