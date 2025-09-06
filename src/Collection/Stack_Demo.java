package Collection;
import java.util.*;
public class Stack_Demo {

	public static void main(String[] args) {
		
		Stack<Object> s=new Stack<>();
		
		System.out.println("capacity: "+s.capacity());
		System.out.println("size :"+s.size());
		System.out.println(s);
		System.out.println();
		
		s.push("a");
		//s.add("a");
		s.push("b");
		s.push(5);
		s.push(6.7);
		s.push(null);
		s.push(true);
		s.push(5);
		System.out.println("capacity: "+s.capacity());
		System.out.println("size :"+s.size());
		System.out.println(s);
		System.out.println();
		
		System.out.println(s.pop());
		System.out.println(s.pop());
		System.out.println(s.pop());
		System.out.println(s);
		System.out.println();
		
		System.out.println(s.peek());
		System.out.println(s.peek());
		System.out.println(s);
		System.out.println();
		
		System.out.println(s.search("a"));
		System.out.println(s.search(6.7));
		System.out.println(s);
		System.out.println();
		
		System.out.println(s.empty());
		System.out.println();
		
		Vector<Object> vec=new Stack<>();
		
		System.out.println(vec.isEmpty());
		
		
	}

}
