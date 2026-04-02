package com.moviebox;

public class Seat {

    private boolean booked = false;

    public boolean isBooked() {
        return booked;
    }

    public void book() {
        booked = true;
    }
}