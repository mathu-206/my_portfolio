package String;
import java.util.regex.*;

public class check_stringcontain_onlycharacter {

	public static void main(String[] args) {
		String s="12345";
		if(s.matches("[a-z,A-Z]+")) {
			System.out.println("Only Character");
		}else {
			System.out.println("Contain Other character");
		}
		

	}

}




