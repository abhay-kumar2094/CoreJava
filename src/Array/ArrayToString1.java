package Array;
import java.util.Arrays;
import java.util.Scanner;
public class ArrayToString1 {
	
	public static void duplicate() {
		int index=0;
		int[] input=new int[10];
		Scanner scn=new Scanner(System.in);
		for(int i=0;i<input.length;i++) {
			System.out.println("Enter Input Value At Index No:-"+input[i]);
			input[i]=scn.nextInt();
		}
		System.out.println("Input Values:-"+Arrays.toString(input));
		for(int a=0;a<input.length;a++) {
			for(int b=a+1;b<input.length;b++) {
				if(input[a]==input[b]) {
					remove(input,b);
				}
			}
		}
		System.out.println("Output Values:-"+Arrays.toString(input));
	}
	public static void remove(int[] input,int index) {

		for(int i=index;i<input.length-1;i++) {
			input[index]=input[index+1];
			index++;
		}
		input[index]=0;
		
	}
	public static void main(String[] args) {
		duplicate();
	}

}
