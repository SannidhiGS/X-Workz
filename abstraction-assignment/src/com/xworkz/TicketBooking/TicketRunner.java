package com.xworkz.travel;

import com.xworkz.travel.impl.IRCTCBookingImpl;

public class TicketRunner {
    public static void main(String[] args) {
        TicketBooking booking = new IRCTCBookingImpl();
        booking.searchTrains();
        booking.bookTicket();
        booking.cancelTicket();
    }
}
