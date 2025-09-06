package Collection;

public class BankAccount {
	
	long accountNumber;
	String name;
	String type;
	String branch;
	
	BankAccount(long a,String b,String c,String d) {
		this.accountNumber=a;
		this.name=b;
		this.type=c;
		this.branch=d;
	}
	
	public boolean contains(Object obj) {
		
		if(obj instanceof BankAccount) {
			BankAccount a=(BankAccount) obj;
			return (this.accountNumber==a.accountNumber) && (this.branch.equals(a.branch));
		}
		return false;
	}
	@Override
	public String toString() {
		return "BankAccount(accountNumber="+accountNumber+",name="+name+",type="+type+",branch="+branch+" ";
	}
}
