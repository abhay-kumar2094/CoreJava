package Collection;

public class Student {
	
//	private int x;
//	private int y;
//	
//	public Student(int x,int y) {
//		this.x=x;
//		this.y=y;
//	}
//	
//	public void setX(int x) {
//		this.x=x;
//	}
//	public void setY(int y) {
//		this.y=y;
//	}
//	public int getX() {
//		return x;
//	}
//	public int getY() {
//		return y;
//	}
//	
//	@Override
//	public boolean equals(Object obj) {
//		if(obj instanceof Student s) {
//			return this.x==s.x;
//		}
//		return false;
//	}
	
	private int sno;
	private String name;
	private String course;
	private double fee;
	
	public Student(int sno,String name,String course,double fee) {
		this.sno=sno;
		this.name=name;
		this.course=course;
		this.fee=fee;
	}
	
	public void setSNO(int sno) {
		this.sno=sno;
	}
	public void setNAME(String name) {
		this.name=name;
	}

	public int getSno() {
		return sno;
	}

	public void setSno(int sno) {
		this.sno = sno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public double getFee() {
		return fee;
	}

	public void setFee(double fee) {
		this.fee = fee;
	}
	 
	@Override
	public boolean equals(Object obj) {
		if(obj instanceof Student s) 
			return this.sno ==s.sno &&
				this.course.equalsIgnoreCase(s.course);
			
		return false;	
		}
//	  @Override
//	  public boolean equals(Object obj) {
//		  if(this==obj) {
//			  return true;
//		  }
//		  else if(obj instanceof Student) {
//			  Student st1=(Student)obj;
//			  return(this.sno==st1.sno && 
//					  this.name.equals(st1.name) &&
//					  this.course.equals(st1.course)); //&&
//					  //this.fee==st1.fee);
//		  }
//		  else {
//			  return false;
//		  }
//	  }
	  @Override 
	  public int hashCode() { 
		  return name.hashCode();  //throw Mismatch Exception because of cast 
		  //return sno;
		  //return 5;
		  //return 100;
		  //return Integer.parseInt(fee);
		  //return 7;
		  //return(sno+name.length()+course.length());
		  }
		@Override
		public String toString() {
			return "Student("+sno+", "+name+", "+course+", "+fee+")";
		}
	}
	

