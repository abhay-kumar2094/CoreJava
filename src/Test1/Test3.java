package Test1;

public class Test3 {
	
	public static void array(int[] input) {
	
		for(int i=0;i<input.length;i++) {
			int count=0;
			for(int j=1;j<=input[i];j++) {
				if(input[i]%j==0) {
					count++;
				}
			}
			if(count==2) {
				System.out.println("Prime Number:- "+input[i]);
			}
		}
	}
	public static void main(String[] args) {
		int[] in={11, 23, 9, 56, 87, 33, 99, 77};
		array(in);
	}
}
