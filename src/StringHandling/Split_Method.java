package StringHandling;
import java.util.Scanner;
import java.util.Arrays;

public class Split_Method {
	
public static void main(String[] args) {
		
		//public String[] split(String delimiter);
		String s1="Hari Krishna NIT";
		/*System.out.println(s1);
		
		String[] sa1=s1.split(" ");
		String reve="";
		System.out.println(sa1.length);
		System.out.println(Arrays.toString(sa1));
		for(int i=sa1.length-1;i>=0;i--) {
			reve+=sa1[i].concat(" ");
			}
		System.out.println(reve);
		System.out.println();
		
		String[] sa2=s1.split("a");
		System.out.println(sa2.length);
		System.out.println(Arrays.toString(sa2));
		
		String[] sa3=s1.split("b");
		System.out.println(sa3.length);
		System.out.println(Arrays.toString(sa3));
		
		String[] sa4=s1.split("A");
		System.out.println(sa4.length);
		System.out.println(Arrays.toString(sa4));
		
		String[] sa5=s1.split("H");
		System.out.println(sa5.length);
		System.out.println(Arrays.toString(sa5));
		
		String[] sa6=s1.split("a");
		System.out.println(sa6.length);
		System.out.println("sa6::"+Arrays.toString(sa6));*/
		
		s1="abc abc abc";
		System.out.println(s1);
		String[] sa7=s1.split("c");
		System.out.println(sa7.length);
		System.out.println("sa7:: "+Arrays.toString(sa7));
		
		String[] sa8=s1.split("a");
		System.out.println(sa8.length);
		System.out.println(Arrays.toString(sa8));
		
		String[] sa9=s1.split("abc");
		System.out.println(sa9.length);
		System.out.println("s9:-"+Arrays.toString(sa9));
		
		String[] sa10=s1.split("abc abc abc");
		System.out.println(sa10.length);
		System.out.println("s10:-"+Arrays.toString(sa10));
		System.out.println();
		
		String[] sa11=s1.split("1");
		System.out.println(sa11.length);
		System.out.println(Arrays.toString(sa11));
		
		s1="abc.text";
		String[] sa12=s1.split(".");
		System.out.println(sa12.length);
		System.out.println("sa12:: "+Arrays.toString(sa12));
		
		//String[] sa13=s1.split("\\");
		//System.out.println(sa13.length);    //pattern syntex exception
		//System.out.println(Arrays.toString(sa13));		//pattern syntex exception
		
		String[] sa14=s1.split("\\.");
		System.out.println(sa14.length);
		System.out.println("sa14::"+Arrays.toString(sa14));
		System.out.println(String.join("-", sa14));
		
		String[] sa15=s1.split("");
		System.out.println(sa15.length);
		System.out.println("sa15:: "+Arrays.toString(sa15));
		System.out.println(String.join("-", sa15));
		
		String[] sa16=s1.split("aa");
		System.out.println(sa16.length);
		System.out.println("sa16:: "+Arrays.toString(sa16));
		
		String s2="aa";
		String[] sa18=s2.split("a");
		System.out.println(sa18.length);
		System.out.println(Arrays.toString(sa18));
		
		String s3="aabcaabc";
		String[] sa19=s3.split("a");
		System.out.println(sa19.length);
		System.out.println("sa19:: "+Arrays.toString(sa19));
		System.out.println();
		
		/*Scanner scn=new Scanner(System.in);
		System.out.println("Enter string::");
		String s4=scn.nextLine();
		
		String[] sa20=s4.split("\\$");
		System.out.println(sa20.length);
		System.out.println(Arrays.toString(sa20));*/
		
		String s5="jdbc:oracle:localhost@:1521:xe:name:home,pwd:home";
		String[] sa21=s5.split("@");
		System.out.println(sa21.length);
		System.out.println("sa21:-"+Arrays.toString(sa21));
		System.out.println();
		
		String[] sa22=s5.split(":");
		System.out.println(sa22.length);
		System.out.println("sa22::-"+Arrays.toString(sa22));
		System.out.println();
		
		String[] sa23=s5.split(":@");
		System.out.println(sa23.length);
		System.out.println(Arrays.toString(sa23));
		System.out.println();
		
		String[] sa24=s5.split(",");
		System.out.println(sa24.length);
		System.out.println("sa24::-"+Arrays.toString(sa24));
		System.out.println();
		
		
		/*Scanner scn=new Scanner(System.in);
		System.out.println("Enter String::");
		String sa20=scn.nextLine();
		String sa21=reverseWords(sa20);
		System.out.println("original String::"+sa20);
		System.out.println("reverse String::"+sa21);
		
		System.out.println(sa20.length());
		}
		
		/*static String reverseWords(String s) {
			
			String[] words=s.split(" ");
			String str="";
			for(int i=words.length-1;i>=0;i--) {
				str=str.concat(words[i]+ " ");
				str.trim();
			}
			return str;
			
		}*/
	/*static String reversewords(String s) {
		String[] words=s.split(" ");
		StringBuilder sb=new StringBuilder();
		for(int i=words.length-1;i>=0;i--) {
			sb.append(words[i]);
			sb.append(" ");
		}
		return sb.toString().trim();*/
		String s31="AaBbCcDd";
		System.out.println(s31.toUpperCase());
		
		}

}
