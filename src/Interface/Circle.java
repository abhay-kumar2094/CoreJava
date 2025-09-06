package Interface;

public class Circle implements Shape{
	double r;
	Circle(double r) {
		this.r=r;
	}
	@Override
	public void findArea() {
		System.out.println("Circle Area::="+(3.14*(r*r)));
	}
}
