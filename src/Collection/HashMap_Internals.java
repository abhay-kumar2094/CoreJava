package Collection;
import java.util.HashMap;
public class HashMap_Internals {

	public static void main(String[] args) {
		
		HashMap<A,Object> hm=new HashMap<>();
		hm.put(new A(5,6), 1);System.out.println(hm);
		hm.put(new A(5,6), 2);System.out.println(hm);
		hm.put(new A(7,8), 3);System.out.println(hm);
		hm.put(new A(5,9), 4);System.out.println(hm);
		hm.put(new A(7,10), 4);System.out.println(hm);
		//hm.remove(1);System.out.println(hm);

	}

}
