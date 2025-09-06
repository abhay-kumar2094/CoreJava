package Array;
import java.util.Arrays;
public class Merge_Array {
	
	
	public static void mergeArray() {
		int count=0;
		int[] a= {1,2,3,4,5};
		int[] b= {6,7,8,9,0};
		int[] c=new int[a.length+b.length];
		
		System.out.println("First Array:-"+Arrays.toString(a));
		System.out.println("second Array:-"+Arrays.toString(b));
		for(int i=0;i<a.length;i++) {
			c[i]=a[i];
			count++;
		}
		for(int j=0;j<b.length;j++) {
			c[count++]=b[j];
		}
		System.out.println("Merge Arrays:-"+Arrays.toString(c));
}
}
