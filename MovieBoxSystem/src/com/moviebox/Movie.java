package com.moviebox;

public class Movie {
    private String name;
    private int price;
    private SeatManager seatManager;

    public Movie(String name, int price) {
        this.name = name;
        this.price = price;
        this.seatManager = new SeatManager();
    }

    public String getName() { return name; }
    public int getPrice() { return price; }
    public SeatManager getSeatManager() { return seatManager; }
}