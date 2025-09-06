package Abstract;

public class SBI_Bank {

	public static void main(String[] args) {
		
		Person p=new Person("Abhay","BKID0004963", 49631011 ,500);
		p.information();
		System.out.println();
		p.setcutAmt(318);
		p.withdraw();
		System.out.println();
		p.setaddAmt(456);
		p.deposite();
		
		
		
		
	}

}
