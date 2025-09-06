package Test;

public class Member_Test {

	public static void main(String[] args) {
		
		Employee e=new Employee();
		System.out.println("==================Employee Details==================");
		e.name="Abhay";
		e.age=27;
		e.phoneNumber="7050470214";
		e.Address="Noida";
		e.specialization="Java";
		System.out.println("Name:-"+e.name);
		System.out.println("Age:-"+e.age);
		System.out.println("phoneNumber:-"+e.phoneNumber);
		System.out.println("Address:-"+e.Address);
		e.printSalary(45000);
		System.out.println("Specialization:-"+e.specialization);
		System.out.println();
		
		System.out.println("==================Manager Details==================");
		Manager m=new Manager();
		m.name="Hari";
		m.age=42;
		m.phoneNumber="7050313354";
		m.Address="Hyderabad";
		m.deparment="Devlopment";
		System.out.println("Name:-"+m.name);
		System.out.println("Age:-"+m.age);
		System.out.println("phoneNumber:-"+m.phoneNumber);
		System.out.println("Address:-"+m.Address);
		e.printSalary(145000);
		System.out.println("Department:-"+m.deparment);
	}

}
