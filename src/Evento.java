
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Evento {

    private String title;
    private LocalDate date;
    private int totNumber;
    private int reservedNumbers;

    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Evento(LocalDate date, String title, int totNumber) {
        this.date = date;
        this.title = title;
        this.totNumber = totNumber;
        this.reservedNumbers = 0;

        if (date.isBefore(LocalDate.now())) {
            throw new RuntimeException("The date must be after today");
        }

        if (totNumber < 0) {
            throw new RuntimeException("The total number must be positive");
        }

    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getTotNumber() {
        return totNumber;
    }

    public int getReservedNumber() {
        return reservedNumbers;
    }

    public void addReservation() {
        reservedNumbers++;
        if (date.isBefore(LocalDate.now())) {
            throw new RuntimeException("The date must be after today");
        }

        if (totNumber < reservedNumbers) {
            throw new TooManyReservations("There are no available seats");
        }
    }

    public void removeReservation() {
        if (reservedNumbers > 0) {
            reservedNumbers--;
        } else {
            throw new RuntimeException("There are no reservation to cancel");
        }

        if (date.isBefore(LocalDate.now())) {
            throw new RuntimeException("The date must be after today");
        }
    }

    @Override
    public String toString() {
        return formatter.format(date) + " - " + this.title;
    }

}
