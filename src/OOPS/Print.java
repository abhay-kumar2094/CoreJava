package OOPS;

public class Print {

	public static void main(String[] args) {
		Shape s;
		s=new Rectangle(10 , 20);
		((Rectangle)s).print();
		System.out.println();
		s=new Square(30 , 40);
		((Square)s).print();
		System.out.println();
		s=new Circle(5);
		((Circle)s).print();
		
	}

}
