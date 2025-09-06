package Collection;

public class C {
	
	int a;
	public C(int x) {
		this.a=x;
	}
	@Override
	public String toString() {
		return "C("+a+")";
	}
	@Override
	public int hashCode() {
		return 5;
	}
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof C c) {
			return this.a==c.a;
		}
		return false;
	}
}
