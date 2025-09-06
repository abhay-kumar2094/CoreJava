package Collection;
import java.util.*;

public class HashSet_Demo {

	public static void main(String[] args) {
		
		HashSet<Object> hs=new HashSet<>();
		
		//System.out.println("capacity :"+hs.capacity());
		System.out.println("size :"+hs.size());
		System.out.println(hs.toString());
		System.out.println();
		
		hs.add("a");
		hs.add("a");
		hs.add("b");
		hs.add("b");
		hs.add(5);
		hs.add(6.7);
		hs.add(null);
		System.out.println("size :"+hs.size());
		System.out.println(hs.toString());
		System.out.println();
		
		hs.add(null);
		hs.add(true);
		hs.add(97);
		hs.add(98);
		hs.add(new A(5,6));
		hs.add(new A(5,6));
		hs.add(new A(6,7));
		System.out.println("size :"+hs.size());
		System.out.println(hs.toString());
		System.out.println();
		
		System.out.println(hs.contains(null));
		System.out.println(hs.contains(true));
		System.out.println(hs.contains("e"));
		
		System.out.println("size :"+hs.size());
		System.out.println(hs.toString());
		System.out.println();
		
		System.out.println(hs.remove(new A(5,6)));
		//System.out.println(hs.remove("a"));
		System.out.println(hs.remove(null));
		System.out.println(hs.remove(new A(5,6)));
		System.out.println(hs.remove(new A(5,6)));
		System.out.println(new A(5,6)==(new A(5,6)));
		System.out.println(new A(5,6).equals(new A(5,6)));
		System.out.println(hs);
		System.out.println();
		hs.add(new C(5));
		hs.add(new C(5));
		hs.add(new C(6));
		//System.out.println(new C(5).hashCode());
		//System.out.println(new C(6).hashCode());
		System.out.println(hs);
	}

}
