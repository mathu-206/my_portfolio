package dateandtime;
import java.time.*;
import java.time.format.*;
public class format_date {

	public static void main(String[] args) {
		LocalDate date = LocalDate.now(); //localdate=date only 
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MMM/yyyy");
		System.out.println(date.format(f));
		
		

	}

}
