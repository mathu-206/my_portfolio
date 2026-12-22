package String;
import java.util.regex.*;

public class regular_expression {

	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("[\\w]+"); 
		Matcher m=p.matcher(s); // compare 
		if(m.find()) {
			System.out.println("Number Found:" +m.group());
		}
		

	}

}
