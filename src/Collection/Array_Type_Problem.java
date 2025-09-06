package Collection;

public class Array_Type_Problem {

	//public static void main(String[] args) {
		
		//there are four problem with array concept:-
		//#1-Type problem
		//#2-size problem
		//#3-Storing order problem
		//#4-operation method
		
//=========================================================================================================
		//#1:----------Type Problem
		//int[] a=new int[5];
		//a[0]=10;
		//a[1]=5.6;		//type problem double type value can not convert into int type  comparable problem
		//a[2]='a';
		//a[3]="HK";    	//type problem string can not convert into int type
		//a[4]=true;		//type problem boolean can not convert into int type
		
		Student[] s=new Student[5];
		//s[0]=new Student();
		//s[1]=new Person();    //CE:  compiler throw error because person is not defined as student type
		//s[2]=new Student();    
		//s[3]=new HariKrishna();  //CE:  compiler throw error because HariKrishan is not defined as student type
		
		/*Employee[] e=new Employee[3];
		e[0]=new Employee();
		//e[1]=new Student();			//compiler throw error because student is not defined as employee type
		//e[2]=new Person();			//compiler throw error because student is not defined as employee type
	
		//To over come this array problem sun microsystem given collection type concept
		
		//Syntax
		Object[] obj=new Object[5];	//Object is an class of java nothing but java.lang.Object type which can
									//store multiple object of homogeneous,heterogeneous,unique,duplicate
									//of object as an single unit without size limitation,type problem.
		//obj[0]=new Student();
		obj[1]=new Employee();
		obj[2]=10;					//integer value convert into int type object through autoboxing then store in obj
		obj[3]=true;
		obj[4]=5.6;
		
		for(int i=0;i<obj.length;i++) {
			System.out.println(obj[i]);
		}
//		  Collection object operation
//-----------	---------------Custom logic for Array object------------------------
//		1-adding object
//		2-counting object
//		3-Searching object
//		4-Retrieving object
//		5-removing object
//		6-replace object
//		7-inserting object
	}*/
	

}
