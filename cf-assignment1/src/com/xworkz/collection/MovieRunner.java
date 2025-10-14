package com.xworkz.collection;

import java.util.ArrayList;
import java.util.List;

public class MovieRunner {
    public static void main(String[] args) {


        Movie movie1 = new Movie(1, "KGF Chapter 1");
        Movie movie2 = new Movie(2, "KGF Chapter 2");
        Movie movie3 = new Movie(3, "Ugramm");
        Movie movie4 = new Movie(4, "Raajakumara");
        Movie movie5 = new Movie(5, "Pailwaan");
        Movie movie6 = new Movie(6, "Sarkari Hi. Pra. Shaale, Kasaragodu, Koduge: Ramanna Rai");
        Movie movie7 = new Movie(7, "Bell Bottom");
        Movie movie8 = new Movie(8, "Avane Srimannarayana");
        Movie movie9 = new Movie(9, "Yuvarathnaa");
        Movie movie10 = new Movie(10, "RangiTaranga");
        Movie movie11 = new Movie(11, "Mungaru Male");
        Movie movie12 = new Movie(12, "Kirik Party");
        Movie movie13 = new Movie(13, "Chowka");
        Movie movie14 = new Movie(14, "Roberrt");
        Movie movie15 = new Movie(15, "Operation Diamond Racket");
        Movie movie16 = new Movie(16, "Googly");
        Movie movie17 = new Movie(17, "Bajrangi");
        Movie movie18 = new Movie(18, "Dia");
        Movie movie19 = new Movie(19, "Rajkumari");
        Movie movie20 = new Movie(20, "Vikrant Rona");


        // Adding movies to the list (like 'mall')
        List<Movie> cinema = new ArrayList<>();
        cinema.add(movie1);
        cinema.add(movie2);
        cinema.add(movie3);
        cinema.add(movie4);
        cinema.add(movie5);
        cinema.add(movie6);
        cinema.add(movie7);
        cinema.add(movie8);
        cinema.add(movie9);
        cinema.add(movie10);
        cinema.add(movie11);
        cinema.add(movie12);
        cinema.add(movie13);
        cinema.add(movie14);
        cinema.add(movie15);
        cinema.add(movie16);
        cinema.add(movie17);
        cinema.add(movie18);
        cinema.add(movie19);
        cinema.add(movie20);


        for (Movie movie : cinema) {
            System.out.println(movie);
        }
    }
}
