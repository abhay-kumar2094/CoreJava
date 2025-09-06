package Interface;

public class Reactangle implements Shape{
	double l,b;
Reactangle(int a,int b) {
		this.l=a;
		this.b=b;
	}
	public void findArea() {
		System.out.println("Reactangle::="+(l*b));
	}
}
