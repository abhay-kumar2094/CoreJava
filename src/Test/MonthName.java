package Test;
import java.util.Scanner;
public class MonthName {
	
	public static void monthName(int input ) {
			Scanner scn=new Scanner(System.in);
		int days=0;
		String month=" ";
		switch(input) {
		case 1:
				month="JANUERY";
				days=31;
				break;
		case 2:
			System.out.println("Enter Year:-");
			int year=scn.nextInt();
			if(year%4==0 || (year%400==0) && (year%100!=0)) {
			month="FEBURARY";
			days=29;
			}else {
				month="FEBURARY";
				days=29;
			}
			break;
		case 3:
			month="MARCH";
			days=31;
			break;
			
		case 4:
			month="APRIL";
			days=30;
			break;
			
		case 5:
			month="MAY";
			days=31;
			break;
			
		case 6:
			month="JUNE";
			days=30;
			break;
			
		case 7:
			month="JULY";
			days=31;
			break;
			
		case 8:
			month="AUGUST";
			days=31;
			break;
			
		case 9:
			month="SEPTAMBER";
			days=30;
			break;
			
		case 10:
		month="OCTOBER";
		days=31;
		break;
		
		case 11:
			month="NOVEMBER";
			days=30;
			break;
			
		case 12:
			month="DECEMBER";
			days=31;
			break;
			
			default:
				System.out.println(input+"invalid month number!!!");
				break;
		}
		System.out.println(month+" and this month having "+days+" days.");
	}
}
