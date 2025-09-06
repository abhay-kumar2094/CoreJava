package Test1;

public class Test4 {
	
	public static void rev(String input) {
		String rev=" ".trim();
		String[] s=input.split(" ");
		for(int i=s.length-1;i>=0;i--) {
			rev+=s[i]+" ";
		}
		System.out.println(rev);
	}
	public static void main(String[] args) {
		String input="How Are You?";
		rev(input);

	}

}
