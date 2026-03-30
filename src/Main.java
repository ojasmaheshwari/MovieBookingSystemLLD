import enums.SeatType;
import model.*;
import service.*;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MovieService movieService = new MovieService();
        TheaterService theaterService = new TheaterService();
        ShowService showService = new ShowService();
        BookingService bookingService = new BookingService();

        Movie movie1 = new Movie("M1", "Inception", 148, "English");
        Movie movie2 = new Movie("M2", "RRR", 187, "Telugu");
        movieService.addMovie(movie1);
        movieService.addMovie(movie2);

        Theater theater1 = new Theater("T1", "PVR Cinemas");
        theater1.addSeat(new Seat("S1", 1, 1, SeatType.REGULAR, 200));
        theater1.addSeat(new Seat("S2", 1, 2, SeatType.REGULAR, 200));
        theater1.addSeat(new Seat("S3", 1, 3, SeatType.PREMIUM, 350));
        theater1.addSeat(new Seat("S4", 2, 1, SeatType.PREMIUM, 350));
        theater1.addSeat(new Seat("S5", 2, 2, SeatType.VIP, 500));
        theaterService.addTheater(theater1);

        Theater theater2 = new Theater("T2", "INOX");
        theater2.addSeat(new Seat("S1", 1, 1, SeatType.REGULAR, 180));
        theater2.addSeat(new Seat("S2", 1, 2, SeatType.REGULAR, 180));
        theater2.addSeat(new Seat("S3", 1, 3, SeatType.PREMIUM, 300));
        theaterService.addTheater(theater2);

        Show show1 = new Show("SH1", movie1, theater1, LocalDateTime.of(2026, 3, 30, 10, 0));
        Show show2 = new Show("SH2", movie1, theater1, LocalDateTime.of(2026, 3, 30, 14, 0));
        Show show3 = new Show("SH3", movie2, theater2, LocalDateTime.of(2026, 3, 30, 18, 0));
        showService.addShow(show1);
        showService.addShow(show2);
        showService.addShow(show3);

        System.out.println("=== Movies ===");
        movieService.getAllMovies().forEach(System.out::println);

        System.out.println("\n=== Theaters ===");
        theaterService.getAllTheaters().forEach(System.out::println);

        System.out.println("\n=== Shows ===");
        showService.getAllShows().forEach(System.out::println);

        System.out.println("\n=== Shows for Inception ===");
        showService.getShowsForMovie(movie1).forEach(System.out::println);

        System.out.println("\n=== Available Seats for Show 1 ===");
        List<Seat> allSeats = theater1.getSeats();
        allSeats.stream()
                .filter(s -> show1.isSeatAvailable(s.getId()))
                .forEach(s -> System.out.println("  " + s));

        System.out.println("\n=== Booking 2 seats for Show 1 ===");
        List<Seat> seatsToBook = Arrays.asList(allSeats.get(0), allSeats.get(2));
        Booking booking1 = bookingService.createBooking(show1, seatsToBook);
        System.out.println(booking1);

        System.out.println("\n=== Available Seats for Show 1 (after booking) ===");
        allSeats.stream()
                .filter(s -> show1.isSeatAvailable(s.getId()))
                .forEach(s -> System.out.println("  " + s));

        System.out.println("\n=== Trying to double-book same seat ===");
        try {
            bookingService.createBooking(show1, Arrays.asList(allSeats.get(0)));
        } catch (RuntimeException e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        System.out.println("\n=== Cancelling booking ===");
        bookingService.cancelBooking(booking1.getId());
        System.out.println("Booking after cancel: " + bookingService.getBooking(booking1.getId()));

        System.out.println("\n=== Available Seats for Show 1 (after cancellation) ===");
        allSeats.stream()
                .filter(s -> show1.isSeatAvailable(s.getId()))
                .forEach(s -> System.out.println("  " + s));

        System.out.println("\n=== Booking VIP seat for Show 2 ===");
        Booking booking2 = bookingService.createBooking(show2, Arrays.asList(allSeats.get(4)));
        System.out.println(booking2);

        System.out.println("\n=== All Bookings ===");
        bookingService.getAllBookings().forEach(System.out::println);
    }
}
