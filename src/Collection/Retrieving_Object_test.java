package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;

public class Retrieving_Object_test {

	public static void main(String[] args) {
		
		ArrayList<String> al=new ArrayList();
		
		al.add("a");
		al.add("b");
		al.add("c");
		al.add("d");
		al.add("e");
		for(int i=0;i<al.size();i++)	{
			Object obj=al.get(i);
			System.out.println(obj);
		}
		System.out.println("============================");
		Enumeration e=Collections.enumeration(al);
		while(e.hasMoreElements()) {
			Object obj=e.nextElement();
			System.out.println(obj);
		}

}
}
