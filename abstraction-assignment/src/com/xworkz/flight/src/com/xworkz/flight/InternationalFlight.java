package com.xworkz.flight;

public class InternationalFlight implements FlightBooking {

    @Override
    public void bookFlight() {
        System.out.println("International Flight: Booking an international flight ticket.");
    }

    @Override
    public void cancelFlight() {
        System.out.println("International Flight: Cancelling the international flight ticket.");
    }

    @Override
    public void checkStatus() {
        System.out.println("International Flight: Checking status of the international flight.");
    }
}

