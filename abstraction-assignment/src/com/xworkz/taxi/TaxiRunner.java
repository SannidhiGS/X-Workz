// File: TaxiRunner.java
package com.xworkz.taxi;

import com.xworkz.taxi.impl.UberImpl;

public class TaxiRunner {
    public static void main(String[] args) {
        TaxiService service = new UberImpl();
        service.bookRide();
        service.cancelRide();
        service.rateDriver();
    }
}
