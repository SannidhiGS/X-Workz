package com.xworkz.clean.impl;

import com.xworkz.clean.HomeClean;

public class PreetiHomeCleanImpl implements HomeClean {
    @Override
    public void bookCleaning() {
        System.out.println("Book the cleaning");
    }

    @Override
    public void cancelBooking() {
        System.out.println("Cancel the booking");
    }

    @Override
    public void rateService() {
        System.out.println("Rate our service");
    }
}
