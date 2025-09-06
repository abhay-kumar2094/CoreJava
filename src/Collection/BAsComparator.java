package Collection;

import java.util.Comparator;

public class BAsComparator implements Comparator<B> {

	@Override
	public int compare(B b1, B b2) {
				return b2.getY() - b1.getY();
	}

	

}
