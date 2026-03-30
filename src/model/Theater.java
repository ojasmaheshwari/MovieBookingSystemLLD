package model;

import java.util.ArrayList;
import java.util.List;

public class Theater {
    private final String id;
    private final String name;
    private final List<Seat> seats;

    public Theater(String id, String name) {
        this.id = id;
        this.name = name;
        this.seats = new ArrayList<>();
    }

    public void addSeat(Seat seat) {
        seats.add(seat);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<Seat> getSeats() { return new ArrayList<>(seats); }
    public int getCapacity() { return seats.size(); }

    @Override
    public String toString() {
        return name + " (capacity: " + getCapacity() + ")";
    }
}
