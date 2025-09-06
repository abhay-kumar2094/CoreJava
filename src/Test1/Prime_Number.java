package Test1;

public class Prime_Number {
	
	public static void prime(int val1,int val2) {
		int count;
		for(int i=val1;i<=val2;i++) {
			count=0;
			for(int j=1;j<=i;j++) {
			if(i%j==0) {
				count++;
			}
			}
			if(count==2) {
				System.out.print(i+" ");
			}
		 }
	}
	public static void main(String[] args) {
	prime(10,20);

	}

}
