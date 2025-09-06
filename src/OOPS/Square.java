package OOPS;

public class Square implements Shape {
	private double l;
	private double b;
	
	public Square(double l , double b) {
		this.l=l;
		this.b=b;
	}
	
	public void area() {
		System.out.println("Square area:"+(l*b));
	}
	public void perimeter() {
		System.out.println("Square Rectangle:"+(4l));
	}
	public void print() {
		area();
		perimeter();
	}

}
