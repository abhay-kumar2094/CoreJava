package Test1;
import java.util.*;

public class Array_Operation {
	
	public static void Insert(int[] input,int index,int num) {
		int size=0;
		int[] next=new int[input.length*2];
		for(int i=0;i<input.length;i++) {
			next[i]=input[i];
			size++;
		}
		for(int j=size;j>=index;j--) {
			next[j+1]=next[j];
		}
		next[index]=num;
		System.out.println(Arrays.toString(input));
		System.out.println(Arrays.toString(next));
	}
	public static void main(String[] args) {
		int[] input= {1,11,45,78,23,0,99,67};
		int index=4;
		int num=89;
		Insert(input,index,num);

	}

}
