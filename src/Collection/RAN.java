package Collection;

import java.util.Comparator;

public class RAN implements Comparator {
	
	int emp_id;
	String emp_name;
	double emp_sal;
	
	public int getEmp_id() {
		return emp_id;
	}
	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}
	public String getEmp_name() {
		return emp_name;
	}
	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}
	
	public double getEmp_sal() {
		return emp_sal;
	}
	public void setEmp_sal(double emp_sal) {
		this.emp_sal = emp_sal;
	}
	public RAN(int emp_id, String emp_name, double sal) {
		super();
		this.emp_id = emp_id;
		this.emp_name = emp_name;
		this.emp_sal=sal;
	}
	 @Override
	 public int hashCode() {
		 return 30;
	 }
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof RAN a) {
			return this.emp_id==a.emp_id && this.emp_name==a.emp_name;
		}
		return false;
	}
	@Override
	public String toString() {
		return "RAN [emp_id=" + emp_id + ", emp_name=" + emp_name + ", emp_sal=" + emp_sal + "]";
	}
	@Override
	public int compare(Object o1, Object o2) {
		RAN r1=(RAN)o1;
		RAN r2=(RAN)o2;
//		int r1_sal=(int)r1.getEmp_sal();
//		int r2_sal=(int)r2.getEmp_sal();
//		if(r1_sal!=r2_sal) {
//			return r1_sal-r2_sal;
//		}
		return (int)r2.getEmp_sal()-(int)r1.getEmp_sal();
	}
	
}
