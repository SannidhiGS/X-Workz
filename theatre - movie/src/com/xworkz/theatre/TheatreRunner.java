package com.xworkz.theatre;

import com.xworkz.theatre.movie.Movie;

public class TheatreRunner {
    public static void main(String[] args) {

        Movie movie1 = new Movie();
        movie1.setMovieName("KGF");

        Movie movie2 = new Movie();
        movie2.setMovieName("Kantara");

        Movie movie3 = new Movie();
        movie3.setMovieName("Lucia");

        Movie movie4 = new Movie();
        movie4.setMovieName("Raajakumara");

        Movie movie5 = new Movie();
        movie5.setMovieName("Bell Bottom");

        Movie movie6 = new Movie();
        movie6.setMovieName("Ugramm");

        Movie movie7 = new Movie();
        movie7.setMovieName("Mungaru Male");

        Movie movie8 = new Movie();
        movie8.setMovieName("Kirrik Party");

        Movie movie9 = new Movie();
        movie9.setMovieName("Googly");

        Movie movie10 = new Movie();
        movie10.setMovieName("Tagaru");

        Theatre theatre = new Theatre();

        theatre.addMovie(movie1);
        theatre.addMovie(movie2);
        theatre.addMovie(movie3);
        theatre.addMovie(movie4);
        theatre.addMovie(movie5);
        theatre.addMovie(movie6);
        theatre.addMovie(movie7);
        theatre.addMovie(movie8);
        theatre.addMovie(movie9);
        theatre.addMovie(movie10);

        theatre.getAllMovieDetails();
    }
}
