package Array;
import java.util.Arrays;
import java.util.Scanner;
public class Array_Operation {
	
		static int size;
		static int[] array;
		//adding method
		public static void add() {
		Scanner scn=new Scanner(System.in);
		System.out.println("Enter Size Of Array:-");
		size=scn.nextInt();
		array=new int[size];
		for(int i=0;i<array.length;i++) {
		System.out.println("Insert element in array at index no "+i);
		array[i]=scn.nextInt();
	}
		System.out.println("Array:- "+Arrays.toString(array));
	}
	//sorting array
		public static void sorting() {
			int temp;
			for(int i=0;i<array.length;i++) {
				for(int j=i+1;j<array.length;j++) {
					if(array[i]<array[j]) {
						temp=array[i];
						array[i]=array[j];
						array[j]=temp;
					}
				}
			}
			System.out.println("Sorted Array:-"+Arrays.toString(array));
		}
		//finding index
		public static int indexOf() {
			Scanner scn=new Scanner(System.in);
			System.out.println("Enter element:-");
			int input=scn.nextInt();
			for(int i=0;i<array.length;i++) {
				if(input==array[i]) {
					return i;
				}
			}
			return -1;
		}
		//remove method
		public static void remove() {
			int index=indexOf();
			for(int i=index;i<array.length-1;i++) {
				array[index]=array[index+1];
				index++;
			}
			array[index]=0;
			size--;
			System.out.println("Array:- "+Arrays.toString(array));
		}
		//increase capacity
		public static void grow() {
			int cap=2*array.length;
			int[] arr=new int[cap];
			for(int i=0;i<array.length;i++) {
				arr[i]=array[i];
			}
			array=arr;
		}
		
}
