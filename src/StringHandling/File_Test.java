package StringHandling;

final class File {
	
	int a=10;
	int b=20;

	void m1() {
	System.out.println("m1 method");
	}

	int m2() {
	int sum=a+b;
	return sum;
	}
	}
class File_Test {

public static void main(String[] args) {

	File f=new File();
	f.m1();
	System.out.println(f.m2());

	}
	}

