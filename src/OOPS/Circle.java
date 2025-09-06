package OOPS;

public class Circle implements Shape {
	
	public static final float PI=3.14f;
	private double radius;
	
	
	public Circle(double redius){
		this.radius=radius;
		}
	
	public void area() {
		System.out.println("circle area:"+(PI*radius*radius));
	}
	public void perimeter() {
		System.out.println("circle perimeter:"+(2*PI*radius));
	}
	public void print() {
		area();
		perimeter();
	}
}
