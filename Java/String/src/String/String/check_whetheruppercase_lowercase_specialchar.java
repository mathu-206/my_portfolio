
package String;
import java.util.*;

public class check_whetheruppercase_lowercase_specialchar {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Password");
        String password = sc.nextLine();

        if(password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%&*!]).{8,}")) {

            System.out.println("Valid password");

        } else {

            System.out.println("Invalid password");
        }
    }
}
