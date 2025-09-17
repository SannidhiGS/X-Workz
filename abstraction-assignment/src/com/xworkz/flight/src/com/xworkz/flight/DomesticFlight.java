package com.xworkz.flight;

public class DomesticFlight implements FlightBooking {

    @Override
    public void bookFlight() {
        System.out.println("Domestic Flight: Booking a domestic flight ticket.");
    }

    @Override
    public void cancelFlight() {
        System.out.println("Domestic Flight: Cancelling the domestic flight ticket.");
    }

    @Override
    public void checkStatus() {
        System.out.println("Domestic Flight: Checking status of the domestic flight.");
    }
}
