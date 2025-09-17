// File: BookMyShowImpl.java
package com.xworkz.movie.impl;

import com.xworkz.movie.MovieTicketService;

public class BookMyShowImpl implements MovieTicketService {

    @Override
    public void searchMovie() {
        System.out.println("Searching movies on BookMyShow...");
    }

    @Override
    public void bookTicket() {
        System.out.println("Booking movie ticket on BookMyShow...");
    }

    @Override
    public void cancelTicket() {
        System.out.println("Cancelling movie ticket on BookMyShow...");
    }
}
