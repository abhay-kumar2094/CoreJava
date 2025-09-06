package Test1;

public class String_Array {
	
	public static void add() {
		String s1="Java By Hari Krishna";
		StringBuilder sb=new StringBuilder();
		String[] s2=s1.split(" ");
		for(int i=s2.length-1;i>=0;i--) {
			sb.append(s2[i]+" "+":");
		}
		int index=sb.lastIndexOf(":");
		sb.deleteCharAt(index);
		System.out.println(sb);
	}
	public static void main(String[] args) {
	
			add();
	}

}
