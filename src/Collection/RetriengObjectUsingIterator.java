package Collection;
import java.util.*;
public class RetriengObjectUsingIterator {

	public static void main(String[] args) {
		
		ArrayList<Object> al=new ArrayList<>();
			al.add("a");
			al.add("b");
			al.add("c");
			System.out.println(al);
			
			Iterator it=al.iterator();
			while(it.hasNext()) {
				Object obj=it.next();
				//it.remove();
				System.out.println(al);
			}
			System.out.println();
			System.out.println(al);
	}

}
