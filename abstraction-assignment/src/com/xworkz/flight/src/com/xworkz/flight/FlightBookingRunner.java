package com.xworkz.flight;

public class FlightBookingRunner {
    public static void main(String[] args) {

        FlightBooking domestic = new DomesticFlight();
        FlightBooking international = new InternationalFlight();

        System.out.println("=== Domestic Flight Booking ===");
        domestic.bookFlight();
        domestic.cancelFlight();
        domestic.checkStatus();

        System.out.println("\n=== International Flight Booking ===");
        international.bookFlight();
        international.cancelFlight();
        international.checkStatus();
    }
}

