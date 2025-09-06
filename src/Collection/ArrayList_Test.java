package Collection;
import java.util.*;
public class ArrayList_Test {

	public static void main(String[] args) {
		
		ArrayList al=new ArrayList();
		//adding object
		al.add(5);
		al.add(5l);
		al.add(7.0);
		al.add(8.0f);
		al.add(true);
		al.add(false);
		al.add('a');
		al.add(true);
		//remove method
		
		System.out.println(al);
		al.remove(5);
		System.out.println(al);
		System.out.println();
		al.remove(5l);
		System.out.println(al);
		System.out.println();
		al.remove(new Character('a'));
		System.out.println(al);
		al.remove(new Integer(5));
		System.out.println(al);
		al.remove(8.0);
		System.out.println(al);
		al.remove(7.0);
		System.out.println(al);
		al.remove(true);
		System.out.println(al);
	}

}
