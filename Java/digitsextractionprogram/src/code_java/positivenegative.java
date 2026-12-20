package code_java;
import java.util.*;
public class positivenegative {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int m=sc.nextInt();
		if(m>0) {
			System.out.println("Positive");
		}
		else if(m<0) {
			System.out.println("Negative");
		}
		else {
			System.out.println("Zero");
		}
	}

}
