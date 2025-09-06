package Collection;
import java.util.LinkedHashSet;
public class LinkedHashSet_Demo {

	public static void main(String[] args) {
		
		LinkedHashSet<Object> lls=new LinkedHashSet<>();
		
		//System.out.println("capacity :"+lls.capacity());
				System.out.println("size :"+lls.size());
				System.out.println(lls.toString());
				System.out.println();
				
				lls.add("a");
				lls.add("a");
				lls.add("b");
				lls.add(5);
				lls.add(6.7);
				lls.add(null);
				System.out.println("size :"+lls.size());
				System.out.println(lls.toString());
				System.out.println();
				
				lls.add(null);
				lls.add(true);
				lls.add(97);
				lls.add(98);
				lls.add(new A(5,6));
				lls.add(new A(5,6));
				lls.add(new A(6,7));
				System.out.println("size :"+lls.size());
				System.out.println(lls.toString());
				System.out.println();
				
				System.out.println(lls.contains(null));
				System.out.println(lls.contains(true));
				System.out.println(lls.contains("e"));
				
				System.out.println("size :"+lls.size());
				System.out.println(lls.toString());
				System.out.println();
				
				System.out.println(lls.remove(new A(5,6)));
				//System.out.println(hs.remove("a"));
				System.out.println(lls.remove(null));
				System.out.println(lls.remove(new A(5,6)));
				System.out.println(lls.remove(new A(5,6)));
				System.out.println(new A(5,6)==(new A(5,6)));
				System.out.println(new A(5,6).equals(new A(5,6)));
				System.out.println(lls);
				System.out.println();
			}

	}



