package com.xworkz.theatre;

import com.xworkz.theatre.movie.Movie;

public class Theatre {
    Movie[] movies = new Movie[10];
    int index;

    public boolean addMovie(Movie movie) {
        boolean isValid = false;
        if (movie != null && index < movies.length) {
            movies[index++] = movie;
            isValid = true;
        } else {
            System.out.println("Movie is not valid or theatre is full");
        }
        return isValid;
    }

    public void getAllMovieDetails() {
        for (Movie movie : movies) {
            if (movie != null) {
                System.out.println("Movie Name: " + movie.getMovieName());
            }
        }
    }
}
