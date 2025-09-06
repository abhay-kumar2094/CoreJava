package Collection;
import java.util.*;
public class BankAccount_Demo {

	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		al.add(new BankAccount(128125,"HK","Saving","Ameerpet"));
		al.add(new BankAccount(125128,"BB","Saving","Ameerpet"));
		al.add(new BankAccount(123456,"NAT","Saving","Mehndipatnam"));
		System.out.println(al);
		BankAccount a=new BankAccount(128125,"HK","Saving","Ameerpet");
		System.out.println(a.contains(new BankAccount(128125,"HK","Saving","Ameerpet")));
	}

}
