package com.xworkz.nulle;

public class NullRunner {
    public static void main(String[] args) {
       String movie = "koj";

        try {
            System.out.println(movie.indexOf('j'));
            if (movie != null) {
                System.out.println("Movie object is null");
            }
        } catch (NullPointerException e) {
            e.printStackTrace();
            System.out.println("Null Pointer Exception");
        }
    }
}
