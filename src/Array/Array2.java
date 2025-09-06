package Array;
import java.util.Scanner;
public class Array2 {
		public static void add(int[] a) {
			if(a.length==0) {
				System.out.println("values are not passed");
			}else {
				int sum=0;
				for(int i=0;i<a.length;i++) {
					sum=sum+a[i];
					}
				System.out.println("Sum::"+sum);
			}
		}
	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter value1::");
		int v1=scn.nextInt();
		
		System.out.println("Enter value2::");
		int v2=scn.nextInt();
		
		System.out.println("Enter value3::");
		int v3=scn.nextInt();
		
		add(new int[] {v1,v2,v3});
	}
}
