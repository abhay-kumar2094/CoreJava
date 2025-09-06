package Interface;

public class Square implements Shape{
	
	double l;
	Square(int l) {
		this.l=l;
	}
	public void findArea() {
		System.out.println("Square Area::="+(l*l));
	}
}
