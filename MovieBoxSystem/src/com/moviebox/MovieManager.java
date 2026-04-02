package com.moviebox;

import java.util.ArrayList;

public class MovieManager {

    public ArrayList<Movie> getMovies(Language lang) {

        ArrayList<Movie> movies = new ArrayList<>();

        if (lang == Language.TAMIL) {
            movies.add(new Movie("Leo", 200));
            movies.add(new Movie("Vikram", 180));
        }
        else if (lang == Language.HINDI) {
            movies.add(new Movie("Jawan", 220));
            movies.add(new Movie("Pathaan", 210));
        }
        else {
            movies.add(new Movie("Avatar", 250));
            movies.add(new Movie("Avengers", 230));
        }

        return movies;
    }
}