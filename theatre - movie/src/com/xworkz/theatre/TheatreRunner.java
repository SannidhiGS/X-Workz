package com.xworkz.theatre;
import java.util.Scanner;
import com.xworkz.mo.Movie;



public class TheatreRunner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of movie details you want to enter");
        int size = sc.nextInt();

        Theatre theatre = new Theatre(size);

        System.out.println("The available movie slots are " + theatre.movies.length);

        for(int i = 0; i < size; i++){
            Movie movie = new Movie();

            System.out.println("Enter the movie ID");
            movie.setMovieId(sc.nextInt());

            System.out.println("Enter the movie name");
            movie.setMovieName(sc.next());

            System.out.println("Enter the movie genre");
            movie.setGenre(sc.next());

            System.out.println("Enter the movie language");
            movie.setLanguage(sc.next());

            System.out.println("Enter the movie duration (in minutes)");
            movie.setDuration(sc.nextInt());

            System.out.println("Enter the movie rating");
            movie.setRating(sc.nextInt());

            theatre.addMovie(movie);
        }

        theatre.getAllMovieDetails();

        theatre.updateMovieNameById(1, "Inception");
        theatre.updateGenreById(1, "Sci-Fi");
        theatre.updateLanguageById(1, "English");
        theatre.updateDurationById(1, 148);
        theatre.updateRatingById(1, 9);

        theatre.getAllMovieDetails();

        System.out.println("Enter the id to fetch the name:");
        String movieName = theatre.getMovieNameById(sc.nextInt());
        System.out.println(movieName);

        System.out.println("Enter the id to fetch the genre:");
        String genre = theatre.getGenreById(sc.nextInt());
        System.out.println(genre);

        System.out.println("Enter the id to fetch the language:");
        String language = theatre.getLanguageById(sc.nextInt());
        System.out.println(language);

        System.out.println("Enter the id to fetch the duration:");
        int duration = theatre.getDurationById(sc.nextInt());
        System.out.println(duration);

        System.out.println("Enter the id to fetch the rating:");
        int rating = theatre.getRatingById(sc.nextInt());
        System.out.println(rating);
    }
}





//Movie movie1 = new Movie();
//        movie1.setMovieName("KGF");
//
//        Movie movie2 = new Movie();
//        movie2.setMovieName("Kantara");
//
//        Movie movie3 = new Movie();
//        movie3.setMovieName("Lucia");
//
//        Movie movie4 = new Movie();
//        movie4.setMovieName("Raajakumara");
//
//        Movie movie5 = new Movie();
//        movie5.setMovieName("Bell Bottom");
//
//        Movie movie6 = new Movie();
//        movie6.setMovieName("Ugramm");
//
//        Movie movie7 = new Movie();
//        movie7.setMovieName("Mungaru Male");
//
//        Movie movie8 = new Movie();
//        movie8.setMovieName("Kirrik Party");
//
//        Movie movie9 = new Movie();
//        movie9.setMovieName("Googly");
//
//        Movie movie10 = new Movie();
//        movie10.setMovieName("Tagaru");
//
//        Theatre theatre = new Theatre();
//
//        theatre.addMovie(movie1);
//        theatre.addMovie(movie2);
//        theatre.addMovie(movie3);
//        theatre.addMovie(movie4);
//        theatre.addMovie(movie5);
//        theatre.addMovie(movie6);
//        theatre.addMovie(movie7);
//        theatre.addMovie(movie8);
//        theatre.addMovie(movie9);
//        theatre.addMovie(movie10);