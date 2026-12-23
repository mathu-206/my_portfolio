package dateandtime;

import java.util.*;
import java.time.*;
import java.time.format.*;

public class format_date_and_time {

    public static void main(String[] args) {

        LocalDateTime dt = LocalDateTime.now();

        DateTimeFormatter f =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println(dt.format(f));
    }
}