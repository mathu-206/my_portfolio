package digitsextractionprogram;
import java.util.*;
public class odd_even {
  public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter n:");
	  int n=sc.nextInt();
	  System.out.println("odd:");
	  for(int i=1; i<=n; i++) {
		  if (i%2!=0) {
			  System.out.println(i+" ");
		  }
	  }
	   System.out.println();
	   System.out.println("Even");
	   for(int i=1; i<=n; i++) {
			  if (i%2==0) {
				  System.out.println(i+" ");
			  }
	  }
  }
}
