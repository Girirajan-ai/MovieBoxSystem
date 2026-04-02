package com.moviebox;

public class BookingManager {

    public void confirmBooking(Booking booking) {

        System.out.println("\n===== BOOKING CONFIRMED =====");
        booking.printDetails();
        System.out.println("=============================");
    }
}