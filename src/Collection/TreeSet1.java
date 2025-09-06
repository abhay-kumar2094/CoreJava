package Collection;

import java.util.TreeSet;

public class TreeSet1 {

	public static void main(String[] args) {
		
		TreeSet<Sa> ts=new TreeSet<Sa>();
		ts.add(new Sa(4));
		ts.add(new Sa(3));
		ts.add(new Sa(5));
		ts.add(new Sa(2));
		ts.add(new Sa(2));
		
		System.out.println(ts);
		
		TreeSet<Sa> ts1=new TreeSet<Sa>();
		ts1.add(new Sa(4));
		ts1.add(new Sa(3));
		ts1.add(new Sa(5));
		ts1.add(new Sa(2));
		ts1.add(new Sa(2));
		
		System.out.println(ts1);
		System.out.println();
		
//		TreeSet<Sa> ts3=new TreeSet<Sa>(new String_Comparator());
//		ts3.add(new Sa(5,6));
//		ts3.add(new Sa(7,2));
//		ts3.add(new Sa(9,4));
//		
//		System.out.println(ts3);
//		System.out.println();
//		
	/*	TreeSet<String> ts4=new TreeSet<String>(new String_Comparator());
		ts4.add(new String("a"));
		ts4.add(new String("b"));
		ts4.add(new String("c"));
		ts4.add("d");
		
		System.out.println(ts4); */
		
		TreeSet<Sa> ts5=new TreeSet<Sa>(new String_Comparator());
		ts5.add(new Sa(1,2));
		ts5.add(new Sa(7,4));
		ts5.add(new Sa(9,6));
		ts5.add(new Sa(3,8));
		ts5.add(new Sa(5,10));
		
		System.out.println(ts5);
		
	}

}
