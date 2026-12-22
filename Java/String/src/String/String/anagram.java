package String;
import java.util.*;


public class anagram {

	public static void main(String[] args) {
		String s1="Listen";
		String s2="Silent";
		char a[]=s1.toCharArray();
		char b[]=s1.toCharArray();
		Arrays.sort(a);//eilnst
		Arrays.sort(b);//eilnst
		Arrays.equals(a, b);
		if(Arrays.equals(a, b)) {
			System.out.println("Anagram");
		}else {
			System.out.println("Not Anagram");
		}
	}

}
