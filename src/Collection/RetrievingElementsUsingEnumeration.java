package Collection;
import java.util.*;
public class RetrievingElementsUsingEnumeration {

	public static void main(String[] args) {
		
		Vector<Object> v=new Vector<>();
		
		v.add("a");
		v.add("b");
		v.add("c");
		System.out.println(v);
		Enumeration e=v.elements();
		while(e.hasMoreElements()) {
			Object obj=e.nextElement();
			System.out.println(obj);
		}
	}

}
