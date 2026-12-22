package String;
import java.util.regex.*;

public class check_stringcontain_onlynumbers {

	public static void main(String[] args) {
		String s="12345";
		if(s.matches("[0-9]+")) {
			System.out.println("Only Numbers");
		}else {
			System.out.println("Contain Other character");
		}
		

	}

}

