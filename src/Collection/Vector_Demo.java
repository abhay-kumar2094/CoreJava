package Collection;
import java.util.*;
public class Vector_Demo {

	public static void main(String[] args) {
		
		Vector<Object> v=new Vector<>();
		System.out.println("Default capacity: "+v.capacity());
		System.out.println("Default size: "+v.size());
		System.out.println(v);
		System.out.println();
		v.add("a");
		v.add("b");
		v.add(5);
		v.add(6.7);
		v.add(null);
		v.add("a");
		v.add(null);
		System.out.println("capacity: "+v.capacity());
		System.out.println("size: "+v.size());
		System.out.println(v);
		v.add(new A(5,6));
		v.add(new A(6,7));
		v.add(new A(5,6));
		System.out.println();
		System.out.println("capacity: "+v.capacity());
		System.out.println("size: "+v.size());
		System.out.println(v);
		System.out.println();
		v.add(5);
		v.add(true);
		System.out.println("capacity: "+v.capacity());
		System.out.println("size: "+v.size());
		System.out.println(v);
		System.out.println();
		//contains method
		System.out.println(v.contains("a"));
		System.out.println(v.contains(6.7));
		//remove method
		System.out.println(v.remove("a"));
		System.out.println(v);
		//removeAll method
		//System.out.println(v.removeAll(v));
		System.out.println(v);
		System.out.println(v.remove(4));
		System.out.println(v);
		System.out.println();
		//insert method
		v.insertElementAt("a", 4);
		System.out.println(v);
		//replace method
		
		
		
		
		

	}

}
