package Collection;
import java.util.*;
public class LinkedList_Demo {

	public static void main(String[] args) {
		
		LinkedList<Object> ll=new LinkedList<>();
		//System.out.println("capacity :"+ll.capacity());
		System.out.println("size :"+ll.size());
		System.out.println("elem :"+ll);
		System.out.println();
		
		ll.add("a");
		ll.add("b");
		System.out.println(ll.toString());
		ll.add(5);
		ll.add(6.7);
		ll.add(true);
		ll.add(null);
		ll.add(5);
		System.out.println(ll.toString());
		ll.add(new A(5,6));
		ll.add(new A(6,7));
		ll.add(new A(5,6));
		System.out.println(ll.toString());
		System.out.println();
		System.out.println(ll.get((Integer)5));
		System.out.println(ll.getFirst());
		System.out.println(ll.getLast());
		System.out.println(ll);
		System.out.println();
		System.out.println(ll.contains("a"));
		System.out.println(ll.contains(5));
		System.out.println();
		System.out.println(ll.remove("a"));
		ll.remove(null);
		System.out.println(ll);
		System.out.println();
		//custom remove method
		//@Override
//		public boolean remove(Object obj) {
//			if(obj==null) {
//				for(Node<Object> x=first;x!=null;x=x.next) {
//					if(x.item==null) {
//						unlink(x);
//						return true;
//					}
//				}
//			}else {
//				for(Node<Object> x=first;x!=null;x=x.next) {
//					if(obj.equals(x.item)) {
//						unlink(x);
//						return true;
//					}
//				}
//			}
//			return false;
//		}
	
		
		List<Object> l=new LinkedList<>();
		l.add("a");
		l.add(1,"b");
		l.add(5);
		l.add(6.7);
		l.add(null);
		l.add(true);
		System.out.println(l);
		System.out.println(l.get(5));
		System.out.println();
		l.remove(true);
		System.out.println(l);
		System.out.println();
		
		Queue<Object> queue=new LinkedList<>();
		queue.add("a");
		queue.add("b");
		queue.add(5);
		queue.add(6.7);
		queue.add(true);
		queue.add(null);
		System.out.println(queue);
		System.out.println(queue.contains("a"));
		System.out.println(queue.contains(null));
		System.out.println();
		//deque oprations
		Deque<Object> dq=new LinkedList<>();
		dq.add("a");
		dq.add("b");
		dq.add(true);
		dq.add(5);
		dq.add(6.7);
		dq.add(null);
		dq.add(5);
		System.out.println(dq.toString());
		System.out.println();
		System.out.println(dq.contains(null));
		System.out.println(dq.toString());
		System.out.println(dq.remove("a"));
		System.out.println(dq.toString());
		System.out.println();
		System.out.println(dq.getFirst());
		System.out.println(dq.getLast());
		System.out.println();
		//ArrayList<Object>al=new LinkedList<>();
	}

}
