package Collection;

public class Example {
	
	int x;
	int y;
	
	public Example(int x, int y) {
		this.x=x;
		this.y=y;
	}
	
	private void setX(int x) {
		this.x=x;
	}
	
	private void setY(int y) {
		this.x=x;
	}
	
	public int getX() {
		return x;
	}
	
	public int getY() {
		return y;
	}
	@Override
	public String toString() {
		return "Example("+x+","+y+")";
	}
	
}
