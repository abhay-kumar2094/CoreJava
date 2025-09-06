package Collection;
import java.util.*;
public class Sa implements Comparable<Sa> {
	
	private int x;
	private int y;
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	public Sa(int x) {
		this.x=x;
	}
	public Sa(int x, int y) {
		super();
		this.x = x;
		this.y = y;
	}
	public Sa() {
		super();
	}
	@Override
	public int compareTo(Sa a) {
		
		//return this.x-a.x; //acending order
		return a.x-this.x; //decending order
	}
	@Override
	public String toString() {
		return "Sa [x=" + x + ", y=" + y + "]";
	}
	
	
}
