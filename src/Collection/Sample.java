package Collection;

public class Sample {
	
	private int x;
	private int y;
	
	public Sample(int x,int y) {
		this.x=x;
		this.y=y;
	}
	public void setX(int x) {
		this.x=x;
	}
	public void setY(int y) {
		this.y=y;
	}
	
	public int getX() {
		return x;
	}
	public int getY() {
		return y;
	}

	
	  @Override 
	  public int hashCode() { 
		  //return y;
		  //return x;
		  //return x + y;
		  return 15;
		  
	  }
	 
	@Override
	public boolean equals(Object obj) {  //java 14 features  pattern matching for instanceof
//		if(obj instanceof Sample) {
//			Sample s=(Sample)obj;
//			return this.x==s.x;
//		}
//		return false;
		
		if(obj instanceof Sample s) {
			return this.x==s.x &&
					this.y==s.y;
			
		}
		return false;
	}
	@Override
	
	public String toString() {
		return "Sample("+x+","+y+")";
	}
 }
