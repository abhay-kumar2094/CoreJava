package Collection;

import java.util.Comparator;
public class String_Comparator implements Comparator<Sa> {
//public class String_Comparator implements Comparator {

//	@Override
//	public int compare(Object o1, Object o2) {
//	String s1=(String)o1;
//	String s2=(String)o2;
//		return s2.compareTo(s1);
//	}


		@Override
	public int compare(Sa s1,Sa s2) {
	
		return s1.getY()-s2.getY();
	}

}
