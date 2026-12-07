import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;

public class Vrijeme {

    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.now();
        System.out.println("Dan: " + dt.getDayOfMonth());
        System.out.println("Mjesec: " +dt.getMonth());
        System.out.println("Sat: " + dt.getHour());
        System.out.println("Trenutno vrijeme: " + dt );
        System.out.println("Trenutno dan u kalendarskoj godini: " + dt.getDayOfYear() + "-i");
    }

}
