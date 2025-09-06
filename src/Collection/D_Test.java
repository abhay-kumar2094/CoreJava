package Collection;

import java.util.*;

public class D_Test {
	
				public static void compute(int a,int b,int facts) {
					int result=1;
					int fact=1;
//					int first=a;
//					int second=b;
//					System.out.println(first);
//					System.out.println(second);
//					System.out.println();
//					second=second-first;
//					first=first+second;
//					second=first-second;
//					System.out.println(first);
//					System.out.println(second);
					for(int i=1;i<=b;i++) {
						result*=a;
					}
					System.out.println("value "+a+" power "+b+" is "+result);
					for(int i=facts;i>=1;i--) {
						fact*=i;
					}
					System.out.println(fact);
				}
				public static void main(String[] args) {
//				Set<D> set=new HashSet<D>();
//	
//				set.add(new D(10,20));
//				set.add(new D(30,40));
//				set.add(new D(50,60));
//				set.add(new D(70,80));
//				set.add(new D(90,20));
//				set.add(new D(100,20));
//				System.out.println(set.toString());
					
//					Scanner scn=new Scanner(System.in);
//					System.out.println("Enter First Integer:-");
//					int first=scn.nextInt();
//					System.out.println("Enter Second Integer:-");
//					int second=scn.nextInt();
//					compute(first,second);
					
					Scanner scn=new Scanner(System.in);
					System.out.println("Enter First Base:-");
					int base=scn.nextInt();
					System.out.println("Enter Second Power:-");
					int power=scn.nextInt();
					System.out.println("Enter Fact:-");
					int fact=scn.nextInt();
					compute(base,power,fact);
					}
				
				
}
