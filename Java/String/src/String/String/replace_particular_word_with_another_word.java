package String;
import java.util.*;

public class replace_particular_word_with_another_word {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String oldword=sc.nextLine();
		String newword=sc.nextLine();
		
		s=s.replace(oldword,newword);
		System.out.println(s);
	
	}

}
