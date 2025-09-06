package Test;

import java.util.TreeMap;

public class Reverse_Key {
	
	public static void reverseKey() {
		TreeMap<Integer,String> tm=new TreeMap<Integer,String>();
		tm.put(1, "Abhay");
		tm.put(2, "Hari");
		tm.put(3, "Natraja");
		tm.put(4, "Sudhakar");
		tm.put(5, "Venkatesh");
		tm.put(6, "Naresh");
		System.out.println(tm.toString());
		System.out.println("Reverse Order of Key:-"+tm.descendingKeySet());
	}
}
