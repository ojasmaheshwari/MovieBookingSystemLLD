package model;

import enums.SeatType;

public class Seat {
    private final String id;
    private final int row;
    private final int number;
    private final SeatType type;
    private final double price;

    public Seat(String id, int row, int number, SeatType type, double price) {
        this.id = id;
        this.row = row;
        this.number = number;
        this.type = type;
        this.price = price;
    }

    public String getId() { return id; }
    public int getRow() { return row; }
    public int getNumber() { return number; }
    public SeatType getType() { return type; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "R" + row + "-S" + number + "(" + type + ")";
    }
}
