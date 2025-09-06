package Collection;

public class D {
	int x;
	int y;
	
	public D(int a,int b) {
		this.x=a;
		this.y=b;
	}
	@Override
	public int hashCode() {
		return 5;
	}
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof D d) {
			return this.x==d.x 
					&& this.y==d.y;
		}
		return false;
	}
@Override
public String toString() {
	return "D [x=" + x + ", y=" + y + "]";
}
}
