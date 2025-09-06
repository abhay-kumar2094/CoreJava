package Collection;

public class HashCode_Test {

	public static void main(String[] args) {
		
		//Hash code method
		A a1=new A(5,6);
		A a2=new A(5,6);
		A a3=a1;
		A a4=new A(6,7);
		a3=a4;
		System.out.println(a1.hashCode());
		System.out.println(a2.hashCode());
		System.out.println(a3.hashCode());
		System.out.println(a4.hashCode());
		System.out.println();
		System.out.println(a1 == a2);
		System.out.println(a1.equals(a2));
		System.out.println(a1 == a3);
		System.out.println(a1.equals(a3));
		System.out.println();
		System.out.println(a4 == a1);
		System.out.println(a4 == a2);
		System.out.println(a4 == a3);
		System.out.println(a4.equals(a3));
		System.out.println();
		
		//Student s1=new Student();
		B b1=new B(5,6);
		System.out.println(b1.hashCode());
		System.out.println(a1.equals(b1));
		//System.out.println(a1 == b1);
		System.out.println();
		
		Sample s1=new Sample(5,6);
		Sample s2=new Sample(5,6);
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s1.equals(s2)); 
		
		System.out.println();
		Student st1=new Student(100,"HK","CJ",2500);
		Student st2=new Student(100,"HK","CJ",2500);
		Student st3=new Student(101,"BK","AJ",3500);
		System.out.println(st1.hashCode());
		System.out.println(st2.hashCode());
		//System.out.println(st1 == st2);
		System.out.println(st1.equals(st2));
		System.out.println(st3.hashCode());
		System.out.println();
		
		System.out.println(System.identityHashCode(st1));
		System.out.println(System.identityHashCode(st2));
		System.out.println(System.identityHashCode(st3));
	}

}
