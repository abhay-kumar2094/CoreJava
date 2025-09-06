package Array;

public class Counting_Char {

	public static void main(String[] args) {
		
		/*String name="Abhayanand Kumar  prajapati";
		int count=0;
		for(int i=0;i<name.length();i++) {
			if(name.charAt(i)!='a') {
				continue;
			}
			count++;
		}
		System.out.println("Char:: "+name+","+count+" times" );*/
		
		String name="Abhayanand Kumar";
		int count=0;
		char ch='a';
		for(int i=0;i<name.length();i++) {
			if(name.charAt(i)==ch) {
				count++;
			}
			
		}
		System.out.println("Char "+ch+" count in "+name+","+count+"times");
	}

}
