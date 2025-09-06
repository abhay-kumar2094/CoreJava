package Collection;
import java.util.*;
public class RetrievingObjectsFromArrayListUsingEnumeration {

	public static void main(String[] args) {
		
		ArrayList<Object> al=new ArrayList<>();
		al.add("a");
		al.add("b");
		al.add("c");
		
		/*Enumeration e=Collections.enumeration(al);
		while(e.hasMoreElements()) {
			Object obj=e.nextElement();
			System.out.println(obj);
		}
		System.out.println(al);*/
		for(int i=0;i<al.size();i++) {
			Object obj=al.get(i);
			System.out.println(obj);
		}
	}

}
