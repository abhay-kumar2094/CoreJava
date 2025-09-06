package Test1;

public class Employee {
	
	int Emp_Id;
	String Emp_Name;
	String Emp_Dept;
	int Emp_Exp;
	public int getEmp_Id() {
		return Emp_Id;
	}
	public void setEmp_Id(int emp_Id) {
		Emp_Id = emp_Id;
	}
	public String getEmp_Name() {
		return Emp_Name;
	}
	public void setEmp_Name(String emp_Name) {
		Emp_Name = emp_Name;
	}
	public String getEmp_Dept() {
		return Emp_Dept;
	}
	public void setEmp_Dept(String emp_Dept) {
		Emp_Dept = emp_Dept;
	}
	public int getEmp_Exp() {
		return Emp_Exp;
	}
	public void setEmp_Exp(int emp_Exp) {
		Emp_Exp = emp_Exp;
	}
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee(int emp_Id, String emp_Name, String emp_Dept, int emp_Exp) {
		super();
		Emp_Id = emp_Id;
		Emp_Name = emp_Name;
		Emp_Dept = emp_Dept;
		Emp_Exp = emp_Exp;
	}
	public Employee(int emp_Id, String emp_Name) {
		super();
		Emp_Id = emp_Id;
		Emp_Name = emp_Name;
	}
	
	public Employee(int emp_Id, String emp_Name, int emp_Exp) {
		super();
		Emp_Id = emp_Id;
		Emp_Name = emp_Name;
		Emp_Exp = emp_Exp;
	}
	@Override
	public String toString() {
		return "Employee [Emp_Id=" + Emp_Id + ", Emp_Name=" + Emp_Name + ", Emp_Dept=" + Emp_Dept + ", Emp_Exp="
				+ Emp_Exp + "]";
	}
	
	
}
