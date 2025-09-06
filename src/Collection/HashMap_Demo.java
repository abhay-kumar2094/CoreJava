package Collection;
import java.util.HashMap;
public class HashMap_Demo {

	public static void main(String[] args) {
		
		HashMap<Object ,Object> hs=new HashMap<>();
		System.out.println(hs.isEmpty());
		System.out.println("size :"+hs.size());
		System.out.println("elems :"+hs.toString());
		System.out.println();
		//adding elements
		
		hs.put("a", 1);
		hs.put("b", 2);
		hs.put(null, 3);
		hs.put(true, 4);
		System.out.println("size :"+hs.size());
		System.out.println("elems :"+hs.toString());
		System.out.println();
		
		hs.put("a", 5);
		hs.put(true, 6);
		hs.put(new A(5,6), 7);
		hs.put(new A(5,6), 8);
		hs.put(new A(6,7), 9);
		hs.put((Integer)(5), 10);
		hs.put((String)("a"), 11);
		System.out.println("size :"+hs.size());
		System.out.println("elems :"+hs.toString());
		System.out.println();
		
		//searching one key
		System.out.println(hs.containsKey("a"));
		System.out.println(hs.containsKey(new A(5,6)));
		System.out.println(hs.containsKey(true));
		System.out.println(hs.containsKey(null));
		System.out.println("size :"+hs.size());
		System.out.println("elems :"+hs.toString());
		System.out.println();
		
		//searching one value
		System.out.println(hs.containsValue(1));
		System.out.println(hs.containsValue(11));
		System.out.println(hs.containsValue(17));
		System.out.println("size :"+hs.size());
		System.out.println("elems :"+hs.toString());
		System.out.println();
		
		//removing method which remove one object
		System.out.println(hs.remove("a"));
		System.out.println(hs.remove(true,1));
		System.out.println(hs.remove(true,6));
		System.out.println("size :"+hs.size());
		System.out.println("elems :"+hs.toString());
		System.out.println();
		//retrieving one value
		System.out.println(hs.get("b"));
		System.out.println(hs.get(true));
		System.out.println(hs.get(new A(5,6)));
		System.out.println(hs.getOrDefault("b", 1));
		System.out.println("size :"+hs.size());
		System.out.println("elems :"+hs.toString());
		System.out.println();
		
		//equals method
		System.out.println(new A(5,6).equals(new A(5,6)));
		
		//hash code method
		System.out.println(new A(5,6).hashCode());
		System.out.println("size :"+hs.size());
		System.out.println("elems :"+hs.toString());
		System.out.println();
		
		//clear method
		/*
		 * hs.clear(); System.out.println("size :"+hs.size());
		 * System.out.println("elems :"+hs.toString()); 
		 * System.out.println();
		 */
		
		//retrieving all keys
		System.out.println(hs.keySet());
		
		//retrieving all values
		System.out.println(hs.values());
		
		//retrieving all entries
		System.out.println(hs.entrySet());
		
		//replace method
		System.out.println(hs.replace("b", "B"));
		
		System.out.println(hs.replace("b", 78));
		System.out.println(hs);
		System.out.println(hs.replace("b", 78 ,79));
		System.out.println(hs);
		
		//System.out.println(hs);
		
	}

}
