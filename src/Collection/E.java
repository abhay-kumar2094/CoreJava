package Collection;

import java.util.*;

public class E {

	public static void main(String[] args) {
		Set<Employee> emp=new HashSet<Employee>();
		emp.add(new Employee(10,"Abhay",35000,"Cloud && Infra"));
		emp.add(new Employee(20,"Sunil",54000,"Storage"));
		emp.add(new Employee(30,"Ram",54000,"Cloud && Infra"));
		emp.add(new Employee(40,"Abhishek",32000,"ENM"));
		emp.add(new Employee(50,"Shailendra",150000,"RAN"));
		emp.add(new Employee(60,"Devendra",45000,"IP"));
		emp.add(new Employee(70,"Jagdish",95000,"IMS"));
		emp.add(new Employee(80,"Nishant",50000,"Cloud && Infra"));
		
		System.out.println(emp);
		
		TreeSet<Double> sal=new TreeSet<Double>();
		for(Employee emps:emp) {
			sal.add(emps.sal);
		}
		Iterator<Double> itr=sal.descendingIterator();
		itr.next();
		Double second=itr.next();
		System.out.println("Second highest sal:-"+second);
		
		for(Employee e2:emp) {
			if(e2.sal==second) {
				System.out.println(e2);
			}
		}
	}

}
