package Collection;

public class A implements Comparable<A> {
	
	private int x;
	private int y;

	public A(int x,int y) {
		this.x=x;
		this.y=y;
	}
	public void setX(int x) {
		this.x=x;
	}
	public void setY(int y) {
		this.y=y;
	}
	public int getX() {
		return x;
	}
	public int getY() {
		return y;
	}
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof A a) {
			return this.x==a.x &&
					this.y==a.y;
		}
			return false;
		}
	@Override
	public int hashCode() {
		return 10;
	}
	
	@Override
	public String toString() {
		return "A("+x+","+y+")";
	}
	@Override
	public int compareTo(A a) {
		
		return this.x - a.x ;
	}
	
	
}
