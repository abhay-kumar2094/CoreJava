package StringHandling;

import java.util.Arrays;
import java.util.HashMap;

public class String_Operation {
	
	public static void word_swap(String str) {
		System.out.println("Original String:-"+str);
		String rev=" ".trim();
		String[] input=str.split(" ");
		char[] ch;
		for(int i=0;i<input.length;i++) {
			if(input[i].equalsIgnoreCase("java")) {
			ch=input[i].toCharArray();
			for(int j=ch.length-1;j>=0;j--) {
				rev+=ch[j];
			}
		}else {
			rev+=input[i];
		}
			rev+=" ";
		}
		System.out.println("After Modification:-"+rev);
	}
	
	//Swap First and Last Characters of Each Word
	public static void swap_first_last_char_from_word(String str) {
		String rev=" ".trim();
		System.out.println("Original String:-"+str);
		String[] input=str.split(" ");
		char[] chr;
		char ch;
		for(int i=0;i<input.length;i++) {
			chr=input[i].toCharArray();
			ch=chr[0];
			for(int j=0;j<chr.length;j++) {
				if(chr!=null) {
					chr[0]=chr[chr.length-1];
					chr[chr.length-1]=ch;
				}
					rev+=chr[j];
			}
			rev+=" ";
		}
		System.out.println("Modified String:-"+rev);
	}
	
	//Replace Vowels with *
	public static void replace_vowels_by(String str) {
			System.out.println("Original String:-"+str);
		String rev=" ".trim();
		String[] input=str.split(" ") ;
			char[] ch;
			for(int i=0;i<input.length;i++) {
				ch=input[i].toCharArray();
				for(int j=0;j<ch.length;j++) {
					if(ch[j]=='a' || ch[j]== 'e' || ch[j]=='i' ||ch[j]== 'o' ||ch[j]=='u') {
						ch[j]='*';
					}
					rev+=ch[j];
				}
				rev+=" ";
			}
			System.out.println("Modified String:-"+rev);
		
	}
	
	//Count Occurrences of a Specific Word
	public static void word_length(String str) {
		System.out.println("Original String:-"+str);
		String[] input=str.split(" ");
		String leng=" ";
		for(String num:input) {
			if(num.length()>leng.length())
				leng=num;
		}
		System.out.println("Longest Word:-"+leng);
	}
	
	//Check if Two Strings are Rotations of Each Other
	public static void rotation(String str1,String str2) {
		if((str1+str2).contains(str2)) {
			System.out.println(str2+" is rotation of "+str1);
		}else {
			System.out.println(str2+" is not rotation of "+str1);
		}
	}
	//remove operation
	public static void remove(int index,char[] ch) {
		for(int i=index;i<ch.length-1;i++) {
			ch[index]=ch[index+1];
			index++;
		}
		ch[index]=' ';
	}
	//Remove All Duplicate Characters From a String
	public static void remove_duplicate(String str) {
		String mod=" ".trim();
		char[] ch=str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			for(int j=i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
				remove(i,ch);
				}
			}
			mod+=ch[i];
		}
		System.out.println("After Modification:-"+mod);
	}
	//Count Frequency of Each Character
	public static void frequency(String str) {
		HashMap<Character,Integer> map=new HashMap<Character,Integer>();
		char[] ch=str.toCharArray();
		int count;
		for(int i=0;i<ch.length;i++) {
			count=0;
			for(int j=0;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					count++;
				}
			}
			map.put(ch[i], count);
			System.out.println(ch[i]+" is available "+count+" times");
		}
		System.out.println(map);
	}
	//Check if a String Contains Only Digits
	public static void digit(String str) {
		String digit=" ".trim();
		String characters=" ".trim();
		String specialcase=" ".trim();
		char[] ch=str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(Character.isDigit(ch[i])) {
				digit+=ch[i];
			}else if(Character.isAlphabetic(ch[i])){
			characters+=ch[i];
			}else {
				specialcase+=ch[i];
			}
		}
		System.out.println("Digit:-"+digit);
		System.out.println("Characters:-"+characters);
		System.out.println("Special Case:-"+specialcase);
	}
	//Capitalize First Letter of Each Word (Title Case)
	public static void capitalize(String str) {
		StringBuilder sb=new StringBuilder();
		String[] input=str.split(" ");
		String[] ch;
		for(int i=0;i<input.length;i++) {
			ch=input[i].split("");
			for(int j=0;j<ch.length;j++) {
				if(ch[0]!=null) {
				ch[0]=ch[0].toUpperCase();
			}else {
				ch[j]+=ch[j];
			}
				sb=sb.append(ch[j]);
			}
			sb=sb.append(" ");
		}
		System.out.println(sb);
	}
	//Find the First Non-Repeated Character
	public static void non(String str) {
		System.out.println(str);
		char[] ch=str.toCharArray();
		int count;
		for(int i=0;i<ch.length;i++) {
			count=0;
			for(int j=0;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					count++;
				}
			}
			if(count==1) {
				System.out.println("First Non-Repeated Character From String "+str+" is:-"+ch[i]);
				break;
			}
		}
	}
	//Print All Permutations of a String
	//Check if String Contains Only Alphabets
	//Replace All Spaces With Hyphens
	public static void hyphens(String str) {
		String hyp=" ".trim();
		char[] ch=str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]==' ') {
				ch[i]='-';
			}
			hyp+=ch[i];
		}
		System.out.println(hyp);
	}
	//Remove All Whitespaces From a String
	//Check If One String is Subsequence of Another
	public static boolean sub(String str1,String str2) {
		String num=str1+str2;
		for(int i=0;i<num.length();i++) {
			if(num.contains(str2)) {
			System.out.println(str2+" is sub-string of "+num);
			return true;
		}
		}
		return false;
}
	//Swap Two Strings Without Using a Temporary Variable
	
	public static void right_left(String str) {
		System.out.println(str);
		String[] input=str.split(" ");
		String rev1=" ";
		String rev2=" ";
		for(int i=0;i<input.length;i++) {
			if(input[i].equalsIgnoreCase("java")) {
				rev1=input[i];
			}else if(input[i].equalsIgnoreCase("kiran")) {
				rev2=input[i];
			}
		}
			for(int j=0;j<input.length;j++) {
				if(input[j].equalsIgnoreCase("java")) {
					input[j]=rev2;
				} else if(input[j].equalsIgnoreCase("kiran")) {
					input[j]=rev1;
				}
			}
		
		System.out.println(Arrays.toString(input));
	}
	public static void ang(String str1,String str2) {
			
			char[] ch1=(str1.toLowerCase()).toCharArray();
			char[] ch2=(str2.toLowerCase()).toCharArray();
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			for(int i=0;i<ch1.length;i++) {
				for(int j=i;j<=i;j++) {
					if(ch1.length!=ch2.length) {
						System.out.println(str1+" is not anagram of "+str2);
					}
					else if(ch1[i]==ch2[j]) {
						System.out.println(str1+" is Anagaram Of "+str2);
					}else {
						System.out.println(str1+" is not lanagaram of "+str2);
					}
				}
				break;
			}
	}
}
