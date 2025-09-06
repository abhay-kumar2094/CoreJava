package Test;

public class Fabanacci_Series {
	
		public static void fabanacciSeries(int input) {
			int first=0;
			int second =1;
			int next;
			System.out.println("Fabanacci Series:-");
			for(int i=0;i<=input;i++) {
				//System.out.println("First Num:-"+first);
				//System.out.println();
				//System.out.println("Second Num:"+second);
				//System.out.println();
				next=first+second;
				first=second;
				second=next;
				System.out.print(next+" ");
			}
		}
	public static void main(String[] args) {
		fabanacciSeries(10);

	}

}
