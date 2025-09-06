package Collection;

public class NSI implements Comparable<NSI> {
	
	int emp_id;
	String emp_name;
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
	public NSI(int emp_id, String emp_name) {
		super();
		this.emp_id = emp_id;
		this.emp_name = emp_name;
	}
	@Override
	public int hashCode() {
		return 20;
	}
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof NSI a) {
			return this.emp_id==a.emp_id && this.emp_name==a.emp_name;
		}
		return false;
	}
	@Override
	public String toString() {
		return "NSI [emp_id=" + emp_id + ", emp_name=" + emp_name + "]";
	}
	@Override
	public int compareTo(NSI o) {
		if(!o.emp_name.equals(this.emp_name)) {
			return this.emp_id-o.emp_id;
		}
		return 0;
	}
}
