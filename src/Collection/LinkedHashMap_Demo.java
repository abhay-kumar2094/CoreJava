package Collection;
import java.util.*;
public class LinkedHashMap_Demo {
	
	public static void main(String[] args) {
		
		LinkedHashMap lhm=new LinkedHashMap();
			
		lhm.put(1, "BB");	System.out.println(lhm);
		lhm.put(4, "PB");	System.out.println(lhm);
		lhm.put(3, "MB");	System.out.println(lhm);
		lhm.put(1, "CB");	System.out.println(lhm);
		lhm.put(2, "PB");	System.out.println(lhm);
		lhm.put(5, "MB");	System.out.println(lhm);
		System.out.println();
		System.out.println(lhm);
	}
}
