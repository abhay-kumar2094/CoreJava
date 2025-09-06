package Abstract;

abstract class Abstract {
	private int x=0;
	int y=0;
	static int z=0;
	void m1() {
	}
	Abstract(int y) {
		this.x=y;
	}
	abstract void m2();
	private String name() {
		return "y";
	}
	
}
