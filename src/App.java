
import java.time.LocalDate;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insert event date (yyyy-MM-dd)");
        String date = scanner.next();
        System.out.println("Insert event title");
        String title = scanner.next();
        System.out.println("Insert event total seats");
        int tot = scanner.nextInt();

        Evento abracadabra = new Evento(LocalDate.parse(date), title, tot);
        abracadabra.addReservation();
        abracadabra.removeReservation();

        System.out.println(abracadabra.getReservedNumber());
    }
}
