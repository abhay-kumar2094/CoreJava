package Test1;

import java.lang.reflect.Array;

public class Triplets {
	
	public static void triplets(int[] arr) {
		for(int i=0;i<arr.length-2;i++) {
			for(int j=i+1;j<=arr.length-1;j++) {
				for(int k=j+1;k<arr.length;k++) {
					if(arr[i]+arr[j]==arr[k]) {
						System.out.println("{"+arr[i]+","+arr[j]+"}"+" are the triplets of "+arr[k]);
					}
				}
			}
		}
	}
	public static void main(String[] args) {
		int[] arr= {12,3,0,9,45,67,99,4,7,11};
		triplets(arr);
	}
}
