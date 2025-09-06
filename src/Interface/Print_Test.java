package Interface;

public class Print_Test {

	public static void main(String[] args) {
		
		Shape s;
		s=new Reactangle(10,20);
		s.findArea();
		System.out.println();
		
		s=new Circle(6.7);
		s.findArea();
		System.out.println();
		
		s=new Square(30);
		s.findArea();
		
	}

	}
