package Collection;

public class NITCollection1_Test {

	public static void main(String[] args) {
		//storing object in array format
		NITCollection col=new NITCollection();
		col.add(100);
		col.add("HariKrishna");
		col.add("coreJava");
		col.add(2500);
		System.out.println(col);
		System.out.println();
		//storing object in key value format
		NITCollection1 col1=new NITCollection1();
		System.out.println("capacity:"+col1.capacity());
		System.out.println("size:"+col1.size());
		System.out.println(col1);
		System.out.println();
		col1.put("sno",100);
		col1.put("sname", "HariKrishna");
		col1.put("faculty", "CoreJava");
		col1.put("fee", 2500);
		System.out.println(col1);
		System.out.println();
		//col1.replace("sno", 200);
		

	}

}
