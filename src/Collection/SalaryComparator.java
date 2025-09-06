package Collection;

import java.util.Comparator;

public class SalaryComparator implements Comparator<RAN>{

	@Override
	public int compare(RAN o1, RAN o2) {
		int salDiff=Double.compare(o1.getEmp_sal(),o2.getEmp_sal());
		if(salDiff!=0) 
			return salDiff;
		return Integer.compareUnsigned(o1.getEmp_id(), o2.getEmp_id());
	}

}
