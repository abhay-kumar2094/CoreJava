package Abstract;
import Abstract.Bank;

class Person extends Bank{
	
	private String name;
	private String ifscCode;
	private long accountNo;
	private double balance;
	private double cutAmt;
	private double addAmt;
	
	public void setcutAmt(double amt) {
		this.cutAmt=amt;
	}
	public void setaddAmt(double amt) {
		this.addAmt=amt;
	}
	Person(String a,String b,long c,double d) {
		this.name=a;
		this.ifscCode=b;
		this.accountNo=c;
		this.balance=d;
	}
		public double getBalance() {
		return balance;
	}
		public void withdraw() {
			System.out.println("Withdraw Amt:- "+cutAmt);
		balance=balance-cutAmt;
		System.out.println("Current Balance after withdraw is "+balance);
	}
		public void deposite() {
			System.out.println("Deposite Amt:- "+addAmt);
			balance=balance+addAmt;
			System.out.println("Current Balance amt after deposite is "+balance);
		}
		public double Balance() {
			return balance;
		}
		void information() {
			System.out.println("Name:-"+name);
			System.out.println("IFSC Code:-"+ifscCode);
			System.out.println("Account No:-"+accountNo);
			System.out.println("Balance :- "+balance);
			
		}
}
