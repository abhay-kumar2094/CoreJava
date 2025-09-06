package Collection;

public class NITCollection_Test {

	public static void main(String[] args) {
		
		//System.out.println(args[1]);       throw exception :---ArrayIndexOutOfExceptionBoundsException
		NITCollection col=new NITCollection();
		System.out.println(col.capacity());
		System.out.println(col.size());
		System.out.println(col);
		col.add("a");   
		System.out.println(col);
		col.add("b");
		System.out.println(col);
		col.add(5);
		System.out.println(col);
		col.add(6.7);
		System.out.println(col);
		col.add(null);
		System.out.println(col);
		col.add(null);
		System.out.println(col);
		col.add("a");
		System.out.println(col);
		col.add(8);
		System.out.println(col.toString());
		col.add(9);
		col.add("I");
		System.out.println();
		col.add("J");
		System.out.println(col.toString());
		col.add(new A(5,6));
		System.out.println(col.toString());
		col.add(new A(7,8));
		col.add(new A(5,6));
		col.add(6.7);
		System.out.println();
		
		System.out.println(col.size());
		System.out.println(col.capacity());
		System.out.println();
		System.out.println(col.get(3));
		System.out.println(col.get(1));
		//System.out.println(col.get(-1));     exception will be displayed on the console
		System.out.println(col.get(6));
		System.out.println();
		col.replace(6, "A");
		System.out.println(col.get(6));
		col.replace(6, null);
		System.out.println();
		System.out.println(col.get(6));
		System.out.println(col.get(3));
		System.out.println(col.get(4));
		System.out.println();
		col.remove(3);
		System.out.println(col.get(3));
		//col.remove(11);
		//System.out.println(col.get(11));     RE   AIOOBE
		System.out.println();
		System.out.println(col.get(2));
		System.out.println();
		col.insert(2, "c");
		System.out.println(col.get(2));
		System.out.println(col.toString());
		System.out.println();
		
		System.out.println(col.equals("a"));
		System.out.println();
		System.out.println(col.contains("a"));
		System.out.println("is z found:" +col.contains("z"));
		System.out.println(col.capacity());
		System.out.println(col.size());
		System.out.println("is A(5,6) found:" +col.contains(new A(5,6)));
		System.out.println("is null found:" +col.contains(null));
		System.out.println("is 6.7 found:" +col.contains(6.7));
		System.out.println("is 5 found:" +col.contains(5));
		System.out.println();
		System.out.println("\"6.7\" index no:-"+col.indexOf(6.7));
		System.out.println("\"A (5,6)\" Index no:-"+col.indexOf(new A(5,6)));
		System.out.println("\"z\" Index on:-"+col.indexOf("z"));
		System.out.println();
		System.out.println("\"6.7\" index no:-"+col.lastIndexOf(6.7));
		System.out.println();
		System.out.println(col);
		System.out.println(col.remove(null));
		System.out.println(col);
		System.out.println(col.remove(new A(5,6)));
		System.out.println(col);
		col.remove(11);
		System.out.println(col);
		col.remove(2);
		System.out.println(col);
		col.remove(null);
		System.out.println(col);
	}

}
