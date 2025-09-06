package Collection;
//import java.util.Comparator;
public class Emp implements Comparable<Emp>{
	
	int eid;
	String name;
	double sal;
	String add;
	
	Emp(int a,String b,double c,String d) {
		this.eid=a;
		this.name=b;
		this.sal=c;
		this.add=d;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSal() {
		return sal;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}

	public String getAdd() {
		return add;
	}

	public void setAdd(String add) {
		this.add = add;
	}
	@Override
	public int compareTo(Emp obj) {
		if(obj instanceof Emp) 
			return this.eid-obj.eid;
		else
		return 0;
	}
	@Override
	public String toString() {
		return "Emp(eid="+eid+ ",name="+name+",salary="+sal+",address="+add+")";
	}
	
}
