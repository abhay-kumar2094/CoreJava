package Test;
import java.util.ArrayList;
import java.util.Arrays;

public class CommonElements {
	
	public static void common() {	
		String[] s1= {"Java", "By", "Kiran","Pune"};
		String[] s2={"The", "Kiran" ,"Academy","Pune"};
		 ArrayList al=new ArrayList();
		 
		for(int i=0;i<s1.length;i++) {
			for(int j=0;j<s2.length;j++) {
				if(s1[i]==s2[j]) {
					al.add(s1[i]);
					break;
				}	
			}
		}
		System.out.println(""+Arrays.toString(s1));
		System.out.println(""+Arrays.toString(s2));
		System.out.println("Common Element :-"+al);
	}
	
}
