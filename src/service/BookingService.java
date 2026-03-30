package service;

import enums.BookingStatus;
import model.Booking;
import model.Seat;
import model.Show;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class BookingService {
    private final Map<String, Booking> bookings = new HashMap<>();

    public Booking createBooking(Show show, List<Seat> seats) {
        for (Seat seat : seats) {
            if (!show.isSeatAvailable(seat.getId())) {
                throw new RuntimeException("Seat " + seat + " is already booked");
            }
        }

        for (Seat seat : seats) {
            if (!show.bookSeat(seat.getId())) {
                seats.stream()
                        .filter(s -> show.getBookedSeatIds().contains(s.getId()))
                        .forEach(s -> show.releaseSeat(s.getId()));
                throw new RuntimeException("Failed to book seat " + seat);
            }
        }

        String bookingId = "BK-" + UUID.randomUUID().toString().substring(0, 8);
        Booking booking = new Booking(bookingId, show, seats);
        bookings.put(bookingId, booking);
        return booking;
    }

    public void cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            throw new RuntimeException("Booking not found: " + bookingId);
        }
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking already cancelled");
        }
        booking.setStatus(BookingStatus.CANCELLED);
        for (Seat seat : booking.getSeats()) {
            booking.getShow().releaseSeat(seat.getId());
        }
    }

    public Booking getBooking(String bookingId) {
        return bookings.get(bookingId);
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings.values());
    }
}
