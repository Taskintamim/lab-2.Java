class MovieTicket {
    String movieName;
    double price;
    int seatNumber;
    boolean isBooked;
    MovieTicket(String m, double p, int s) {
        movieName = m;
        price = p;
        seatNumber = s;
        isBooked = false;
    }
    void bookTicket() {
        if (!isBooked) {
            isBooked = true;
            System.out.println("Ticket booked for " + movieName + " (Seat " + seatNumber + ")");
        } else {
            System.out.println("Seat already booked!");
        }
    }
    void cancelTicket() {
        isBooked = false;
        System.out.println("Ticket cancelled for seat " + seatNumber);
    }
}
public class LabExercise16 {
    public static void main(String[] args) {
        MovieTicket t = new MovieTicket("The Lion King", 450, 12);
        t.bookTicket();
        t.cancelTicket();
    }
}