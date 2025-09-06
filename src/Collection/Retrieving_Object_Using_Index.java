package Collection;
import java.util.*;
public class Retrieving_Object_Using_Index {

	public static void main(String[] args) {
		
		ArrayList<Object> al=new ArrayList<>();
		al.add("a");
		al.add("b");
		al.add("c");
		System.out.println(al);
		
		for(int i=0;i<al.size();i++) {
			Object obj=al.get(i);
			System.out.println(obj);
		}
	}
}
