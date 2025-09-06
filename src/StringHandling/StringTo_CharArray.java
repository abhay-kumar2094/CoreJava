package StringHandling;
import java.util.Arrays;
public class StringTo_CharArray {
		
		public static void main(String[] args) {
			String s1="Hari";
			char[] ch=s1.toCharArray();
			byte[] b=s1.getBytes();
			char[] ch1= {'H','a','r','i'};
			String s2=ch.toString();
			
			//System.out.println("s1: "+s1);
			System.out.println("ch:"+Arrays.toString(ch));
			System.out.println("b: "+Arrays.toString(b));
	
			for(int i=0;i<=ch1.length-1;i++) {
				System.out.print(ch1[i]);
			}

 }
}
