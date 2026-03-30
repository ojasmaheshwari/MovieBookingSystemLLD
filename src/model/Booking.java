package model;

import enums.BookingStatus;
import java.util.List;

public class Booking {
    private final String id;
    private final Show show;
    private final List<Seat> seats;
    private final double totalAmount;
    private BookingStatus status;

    public Booking(String id, Show show, List<Seat> seats) {
        this.id = id;
        this.show = show;
        this.seats = seats;
        this.totalAmount = seats.stream().mapToDouble(Seat::getPrice).sum();
        this.status = BookingStatus.CONFIRMED;
    }

    public String getId() { return id; }
    public Show getShow() { return show; }
    public List<Seat> getSeats() { return seats; }
    public double getTotalAmount() { return totalAmount; }
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Booking[" + id + "] " + show.getMovie().getTitle() + " | Seats: " + seats + " | Rs." + totalAmount + " | " + status;
    }
}
