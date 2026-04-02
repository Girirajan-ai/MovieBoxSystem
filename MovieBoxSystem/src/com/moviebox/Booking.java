package com.moviebox;

public class Booking {

    private User user;
    private Movie movie;
    private int amount;

    public Booking(User user, Movie movie, int amount) {
        this.user = user;
        this.movie = movie;
        this.amount = amount;
    }

    public void printDetails() {
        System.out.println("User: " + user.getName());
        System.out.println("Movie: " + movie.getName());
        System.out.println("Amount: ₹" + amount);
    }
}