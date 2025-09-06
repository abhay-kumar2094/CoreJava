package Test;

import java.util.ArrayList;

public class Color_ArrayList {
	
	public static void add() {
		ArrayList<String> al=new ArrayList<String>();
		al.add("White");
		al.add("Black");
		al.add("Yellow");
		al.add("Blue");
		al.add("Voilet");
		al.add("Silver");
		al.add("Red");
		//System.out.println(al);
		//System.out.println(al.toString());
		al.forEach(n -> System.out.println(n));
		
		}
	}

