package Test1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.TreeSet;

public class Emp_ArrayList {
	
	public static void main(String[] args) {
	
		ArrayList<Employee> all_emp=new ArrayList<Employee>();
		all_emp.add(new Employee(100,"Ram","Cloud && Infra",9));
		all_emp.add(new Employee(101,"Abhay","Cloud && Infra",2));
		all_emp.add(new Employee(102,"Abhishek","ENM",2));
		all_emp.add(new Employee(103,"Jagdish","IMS",12));
		all_emp.add(new Employee(104,"Sunil","Storage",12));
		all_emp.add(new Employee(105,"Nishant","Internate Protocol",6));
		all_emp.add(new Employee(106,"Devendra","Internate Protocol",2));
		
		System.out.println(all_emp);
		HashMap<Integer,String> emp_filter=new HashMap<Integer,String>();
		for(Employee emp : all_emp) {
			if(emp.Emp_Name=="Abhay") {
				System.out.println(emp);
				int id=emp.getEmp_Id();
				String name=emp.getEmp_Name();
				emp_filter.put(id, name);
			}
		}
		System.out.println("Id && Name:- "+emp_filter);
		System.out.println();
		//Name && Id
		HashMap<String,String> all_emp_name_dept=new HashMap<String,String>();
		for(Employee IP : all_emp) {
			if(IP.Emp_Dept=="Internate Protocol") {
			System.out.println(IP);
			String name=IP.getEmp_Name();
			String dept=IP.getEmp_Dept();
			all_emp_name_dept.put(name, dept);
			
			}
		}
		System.out.println(all_emp_name_dept);
		System.out.println();
		//Id and Name
		HashMap<Integer,String> id_name=new HashMap<Integer,String>();
		for(Employee emp : all_emp) {
			int id=emp.getEmp_Id();
			String name=emp.getEmp_Name();
			System.out.println(id+"          "+name);
			id_name.put(id, name);
			}
		System.out.println(id_name);
	
	System.out.println();
	//Employee Department in sorting manner
	TreeSet<String> dept=new TreeSet<String>();
	for(Employee emp : all_emp) {
		String dep=emp.getEmp_Dept();
		dept.add(dep);
	}
	System.out.println(dept);
	System.out.println();
	
	HashMap<String,Employee> id_name_exp=new HashMap<String,Employee>();
	Set<String> key=id_name_exp.keySet();
	Employee emp=new Employee();
	ArrayList<Employee> emp_details=new ArrayList<Employee>();
	id_name_exp.put("Cloud && Infra", new Employee(1,"Ram",9));
	id_name_exp.put("ENM", new Employee(2,"Abhishek",2));
	id_name_exp.put("IMS", new Employee(3,"Jagdish",13));
	id_name_exp.put("Storage", new Employee(4,"Sunil",13));
	id_name_exp.put("IP", new Employee(5,"Nishant",6));
	id_name_exp.put("Windows", new Employee(6,"Abhay",2));
	id_name_exp.put("RAN", new Employee(7,"Shailendra",3));
	
	System.out.println(id_name_exp);
	System.out.println();
	
	for(String keys : key) {
		System.out.println(keys);
		emp=id_name_exp.get(keys);
		System.out.println(emp);
		for(Employee emps : emp_details) {
		emp_details.add(emp);
		//emp_details=emp;
	}
}
	}
}

