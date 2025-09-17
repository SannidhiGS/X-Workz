// File: UberImpl.java
package com.xworkz.taxi.impl;

import com.xworkz.taxi.TaxiService;

public class UberImpl implements TaxiService {

    @Override
    public void bookRide() {
        System.out.println("Booking a ride using Uber...");
    }

    @Override
    public void cancelRide() {
        System.out.println("Cancelling the Uber ride...");
    }

    @Override
    public void rateDriver() {
        System.out.println("Rating the Uber driver...");
    }
}
