package String;


import java.util.regex.*;
import java.util.*;

public class validate_emailaddress {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		 System.out.println("Enter email address");
		 String email=sc.nextLine();
		 if(email.matches("[a-zA-Z0-9.%+-]+@[a-zA-Z0-9,-]+\\.[a-zA-Z]{2,}")) {
			 System.out.println("Valid email");
        }else {
        	System.out.println("Invalid");
      
        }
	}
}
