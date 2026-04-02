package com.moviebox;

import java.util.ArrayList;

public class MovieFlow {

    private User user;

    public MovieFlow(User user) {
        this.user = user;
    }

    public void start() {

        System.out.println("1. Tamil");
        System.out.println("2. Hindi");
        System.out.println("3. English");

        int choice = InputHelper.getInt();

        Language lang = Language.values()[choice - 1];

        MovieManager manager = new MovieManager();
        ArrayList<Movie> movies = manager.getMovies(lang);

        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i+1) + ". " + movies.get(i).getName());
        }

        int mChoice = InputHelper.getInt();
        Movie selected = movies.get(mChoice - 1);

        int amount = selected.getSeatManager().bookSeats(selected.getPrice());

        PaymentService pay = new PaymentService();

        if (pay.makePayment()) {

            Booking booking = new Booking(user, selected, amount);
            BookingManager bm = new BookingManager();
            bm.confirmBooking(booking);
        }
    }
}