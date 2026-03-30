package model;

import enums.ShowStatus;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class Show {
    private final String id;
    private final Movie movie;
    private final Theater theater;
    private final LocalDateTime startTime;
    private final Set<String> bookedSeatIds;
    private ShowStatus status;

    public Show(String id, Movie movie, Theater theater, LocalDateTime startTime) {
        this.id = id;
        this.movie = movie;
        this.theater = theater;
        this.startTime = startTime;
        this.bookedSeatIds = new HashSet<>();
        this.status = ShowStatus.AVAILABLE;
    }

    public synchronized boolean isSeatAvailable(String seatId) {
        return !bookedSeatIds.contains(seatId);
    }

    public synchronized boolean bookSeat(String seatId) {
        if (bookedSeatIds.contains(seatId)) return false;
        bookedSeatIds.add(seatId);
        if (bookedSeatIds.size() == theater.getCapacity()) {
            status = ShowStatus.HOUSEFULL;
        }
        return true;
    }

    public synchronized void releaseSeat(String seatId) {
        bookedSeatIds.remove(seatId);
        if (status == ShowStatus.HOUSEFULL) {
            status = ShowStatus.AVAILABLE;
        }
    }

    public String getId() { return id; }
    public Movie getMovie() { return movie; }
    public Theater getTheater() { return theater; }
    public LocalDateTime getStartTime() { return startTime; }
    public ShowStatus getStatus() { return status; }
    public Set<String> getBookedSeatIds() { return new HashSet<>(bookedSeatIds); }

    public void setStatus(ShowStatus status) { this.status = status; }

    @Override
    public String toString() {
        return movie.getTitle() + " at " + theater.getName() + " on " + startTime + " [" + status + "]";
    }
}
