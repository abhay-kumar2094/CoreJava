package Collection;

public class Example_Test {

	public static void main(String[] args) {
		Example e1=new Example(5,6);
		Example e2=new Example(5,6);
		System.out.println(e1==e2);
		System.out.println(e1.equals(e2));
		System.out.println();
		//System.out.println(e1.toString());
		
		Sample s1=new Sample(5,6);
		Sample s2=new Sample(5,6);
//		System.out.println(s.toString());
//		System.out.println(s.getX());
//		System.out.println();
		
		System.out.println(s1==s2);  //false
		System.out.println(s1.equals(s2));    //false
		System.out.println();
		
		//Student st1=new Student(5,6);
		//Student st2=new Student(7,8);
		//Student st3=new Student(5,6);
		System.out.println();
		//System.out.println(st1.equals(st2));  //false
		//System.out.println(st1.equals(st2));  //true
		System.out.println();
		
		Student st1=new Student(101,"HK","CJ",2500);
		Student st2=new Student(101,"HK","CJ",2500);
		Student st3=new Student(101,"HK","CJ",2500);
		System.out.println(st1==st2);
		System.out.println(st1.equals(st3));
		System.out.println(st2.equals(st3));
		
		
	}

}
