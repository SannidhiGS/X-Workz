package com.xworkz.travel.impl;

import com.xworkz.travel.TicketBooking;

public class IRCTCBookingImpl implements TicketBooking {

    @Override
    public void searchTrains() {
        System.out.println("Searching trains on IRCTC...");
    }

    @Override
    public void bookTicket() {
        System.out.println("Booking ticket on IRCTC...");
    }

    @Override
    public void cancelTicket() {
        System.out.println("Cancelling ticket on IRCTC...");
    }
}
