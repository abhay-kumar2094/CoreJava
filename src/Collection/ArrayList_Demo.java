package Collection;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
public class ArrayList_Demo {

	public static void main(String[] args) {
		
		ArrayList<Object> al=new ArrayList<>();
		//System.out.println("Capacity: "+al.Capacity());   //capacity method can not call directly
		System.out.println("Size :"+al.size());
		System.out.println("eles :"+al);
		System.out.println();
		
		al.add("a");
		al.add("b");
		System.out.println();
		System.out.println(al.toString());
		al.add(null);
		al.add(5);  //internally call Double.valuesof(5) because integer value directly not store in coll
		System.out.println(al);
		al.add(6.7); //internally call Double.valuesof(5) because integer value directly not store in coll
		al.add(null);
		al.add(6.7);  //internally call Double.valuesof(5) because integer value directly not store in coll
		al.add(5);  //internally call Integer.valuesof(5) because integer value directly not store in coll
		System.out.println("Size :"+al.size());
		System.out.println("eles :"+al);
		System.out.println();
		
		al.add(new A(5,6));
		al.add(new A(6,7));
		System.out.println("Size :"+al.size());
		System.out.println("eles :"+al);
		System.out.println();
		al.add(true);
		
		System.out.println("Size :"+al.size());
		System.out.println("eles :"+al);
		System.out.println();
		
		System.out.println(al.contains("a"));
		System.out.println(al.contains(true));
		System.out.println();
		System.out.println(al.indexOf(new A(5,6)));
		System.out.println(al.contains(5));
		System.out.println(al.remove(null));
		System.out.println(al);
		System.out.println(al.remove(al.lastIndexOf(null)));
		al.remove(new A(5,6));
		System.out.println(al);
		
		
		List al1=new Vector();
		List al2=new LinkedList();
		Object al3=new LinkedList();
	}

}
