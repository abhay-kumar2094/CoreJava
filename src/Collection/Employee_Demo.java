package Collection;

import java.util.ArrayList;

public class Employee_Demo {

	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		Employee e1=new Employee(101,"Abhay",10000,"Devlopment");
		Employee e2=new Employee(101,"HariKrishna",100000,"Devlopment");
		
		al.add(new Employee(101,"Abhay",10000,"Devlopment"));
		al.add(new Employee(102,"HariKrishna",100000,"Core Java Faculty"));
		al.add(new Employee(103,"Natraj",15000,"Advance Java Faculty"));
		System.out.println(al.toString());
		System.out.println(al.contains(new Employee(102,"HariKrishna",100000,"Core Java Faculty")));
		System.out.println(e1.equals(e2));//false
		System.out.println(al.contains(new Employee(101,"HariKrishna",100000,".Net")));//false
		System.out.println();
		al.remove(new Employee(103,"Natraj",15000,"Advance Java Faculty"));
		System.out.println(al);
	}

}
