package StringHandling;
import java.util.Arrays;
public class String_To_CharacterArray {
	
	public static void main(String[] args) {
		
		String s1="Hari";
		char[] ch=s1.toCharArray();
		byte[] b=s1.getBytes();
		char[] ch1= {'H','a','r','i'};
		String s2=ch1.toString();
		
		//System.out.println("s1: "+s1);
		System.out.println("ch:"+Arrays.toString(ch));
		System.out.println("b: "+Arrays.toString(b));
		System.out.println(s2);
		
		for(int i=0;i<=ch1.length-1;i++) {
		System.out.println(ch1[i]);
		}

}
}
