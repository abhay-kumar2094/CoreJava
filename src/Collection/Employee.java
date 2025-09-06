package Collection;

public class Employee {
	
	int sno;
	String name;
	double sal;
	String dept;
	
	Employee(int a,String b,double c,String d) {
		this.sno=a;
		this.name=b;
		this.sal=c;
		this.dept=d;
	}
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Employee) {
			Employee e=(Employee) obj;
			return (this.sno==e.sno) && (this.dept.equals(e.dept));
		}
		return false;
	}
	@Override
	public String toString() {
		return "Employee (sno="+sno+",name="+name+",sal="+sal+",dept="+dept+")";
	}
}
