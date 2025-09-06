package Collection;

import java.util.TreeSet;

public class TreeSet_Demo {

	public static void main(String[] args) {
		
		TreeSet<Object> ts=new TreeSet<>();
		
		//System.out.println("Capacity :"+ts.capacity());
		System.out.println("Size :"+ts.size());
		System.out.println("eles :"+ts.toString());
		System.out.println();
		
		//add method
		ts.add("a");    //treeset allow us to strore elements in accendind or decending order
		ts.add("b");	//it is allow us to store comparable homogeneous duplicate/unique elements depend on condition
		ts.add("a");	//
		ts.add("c");
		System.out.println(ts);
		//ts.add((Integer)5);
		System.out.println(ts);
		//ts.add(null);
		//ts.add(true);
		System.out.println(ts);
		System.out.println();
		
		TreeSet<A> ts1=new TreeSet<>();
		ts1.add(new A(5,9));     //compare a2.x compare(x)  if it is +ve then object will store in left side
		ts1.add(new A(7,2));	//compare a2.x compare a1.x if compare gives +ve then object will store in right side
		ts1.add(new A(6,4));	//compare a3.x compare a2.x if compare gives +ve then object will store in right side
		ts1.add(new A(5,9));
		ts1.add(new A(7,2));
		System.out.println(ts1);
		System.out.println();
		
		TreeSet<Integer> ts2=new TreeSet<>();
		ts2.add(5);
		ts2.add(6);
		ts2.add(7);
		ts2.add(0);    //treeset allow us to store object in sorted order 
		System.out.println(ts2);
		System.out.println();
		
		TreeSet<String> ts3=new TreeSet<>();
		ts3.add("HK");
		ts3.add("BB");
		System.out.println(ts3);
		System.out.println();
		
		TreeSet<B> ts4=new TreeSet<>();
		ts4.add(new B(5,9));
		ts4.add(new B(7,2));
		ts4.add(new B(6,4));
		
		ts4.add(new B(6,4));
		ts4.add(new B(6,4));
		System.out.println("ts4:-"+ts4.toString());
		System.out.println();
		System.out.println();
		System.out.println();
		
		TreeSet<B> ts5 = new TreeSet<>(new BAsComparator());
		ts5.add(new B(5, 9));	//
		ts5.add(new B(7, 2));	//cmpr.compare(b2, b1) 	-> -ve -> LS
		ts5.add(new B(6, 4));   //cmpr.compare(b3, b1)	-> -ve -> LS
								//cmpr.compare(b3, b2)	-> -ve -> RS
		
		ts5.add(new B(6, 4));
		ts5.add(new B(6, 4));
		System.out.println("ts5:-"+ts5);
		System.out.println();
		
		TreeSet<B> ts6=new TreeSet<B>(new comparator<B>() {
			public int compare(B b1, B b2) {
				return b2.getY() - b1.getY();
			}
		});
		
		TreeSet<Emp> ts7=new TreeSet();
			ts7.add(new Emp(100,"Abhay",1000,"Ran"));
			ts7.add(new Emp(101,"Hari",10000,"Hyd"));
			ts7.add(new Emp(102,"Raj",20000,"Hyd"));
			ts7.add(new Emp(100,"Rocky",3000,"Hyd"));
			System.out.println(ts7);
			System.out.println();
			
			TreeSet<NSI> NSIEmp=new TreeSet();
			NSIEmp.add(new NSI(100,"Ram"));
			NSIEmp.add(new NSI(101,"Sunil"));
			NSIEmp.add(new NSI(102,"Jagdish"));
			NSIEmp.add(new NSI(103,"Abhay"));
			NSIEmp.add(new NSI(105,"Jagdish"));
			NSIEmp.add(new NSI(103,"Abhay"));
			
			System.out.println(NSIEmp);
			
			TreeSet<RAN> RANEmp=new TreeSet<>(new SalaryComparator());
			RANEmp.add(new RAN(100,"Amit",50000));
			RANEmp.add(new RAN(101,"Arvid",500000));
			RANEmp.add(new RAN(102,"Abhishek",150000));
			RANEmp.add(new RAN(103,"Shilendra",80000));
			RANEmp.add(new RAN(102,"Abhishek",150000));
			RANEmp.add(new RAN(103,"Shilendra",80000));
			System.out.println(RANEmp);
	}
}
